import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.minecraft.SharedConstants;
import net.minecraft.core.LayeredRegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.RegistryLayer;
import net.minecraft.server.ReloadableServerResources;
import net.minecraft.server.WorldLoader;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.server.packs.resources.CloseableResourceManager;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.commands.Commands;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.DataPackConfig;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.validation.DirectoryValidator;

public class ValidatePack {
    record Loaded(CloseableResourceManager resources, ReloadableServerResources data,
                  LayeredRegistryAccess<RegistryLayer> registries) implements AutoCloseable {
        public void close() { resources.close(); }
    }

    static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) throws Exception {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        Path root = Path.of(args[0]);
        String pack = args[1];
        var repository = ServerPacksSource.createPackRepository(root, new DirectoryValidator(p -> false));
        repository.reload();
        check(repository.isAvailable("file/" + pack), "Pack was not discovered: " + pack);
        check(repository.getPack("file/" + pack).getCompatibility().isCompatible(), "Pack format mismatch");
        var config = new WorldDataConfiguration(
            new DataPackConfig(List.of("vanilla", "file/" + pack),
                repository.getAvailableIds().stream().filter(id -> !id.equals("vanilla") && !id.equals("file/" + pack)).toList()),
            FeatureFlags.DEFAULT_FLAGS);
        var init = new WorldLoader.InitConfig(new WorldLoader.PackConfig(repository, config, false, false),
            Commands.CommandSelection.ALL, PermissionSet.ALL_PERMISSIONS);
        try (var workers = Executors.newFixedThreadPool(4);
             var loaded = WorldLoader.load(init,
                context -> new WorldLoader.DataLoadOutput<>(true, context.datapackDimensions()),
                (resources, data, registries, cookie) -> new Loaded(resources, data, registries),
                workers, Runnable::run).get(120, TimeUnit.SECONDS)) {
            var registries = loaded.registries().compositeAccess();
            var settingsHolder = registries.lookupOrThrow(Registries.NOISE_SETTINGS)
                .getOrThrow(NoiseGeneratorSettings.OVERWORLD);
            var settings = settingsHolder.value();
            check(settings.seaLevel() == 256, "Sea level changed");
            check(settings.aquifers().isEmpty(), "Aquifers must be disabled");
            check(settings.defaultFluid().is(Blocks.WATER), "Default fluid is not water");
            var structures = registries.lookupOrThrow(Registries.STRUCTURE_SET);
            for (String id : List.of("villages", "pillager_outposts", "swamp_huts", "igloos",
                    "desert_pyramids", "jungle_temples", "woodland_mansions", "ruined_portals", "abandoned_camp")) {
                var structure = structures.getOrThrow(ResourceKey.create(Registries.STRUCTURE_SET,
                    Identifier.withDefaultNamespace(id))).value();
                check(structure.structures().isEmpty(), "Surface structures enabled: " + id);
            }
            for (String id : List.of("shipwrecks", "ocean_ruins", "ocean_monuments", "buried_treasures",
                    "trail_ruins", "mineshafts", "strongholds", "ancient_cities", "trial_chambers")) {
                check(!structures.getOrThrow(ResourceKey.create(Registries.STRUCTURE_SET,
                    Identifier.withDefaultNamespace(id))).value().structures().isEmpty(), "Missing structure: " + id);
            }
            long advancements = loaded.data().getAdvancements().getAllAdvancements().stream()
                .filter(a -> a.id().getNamespace().equals("high_water")).count();
            check(advancements == 20, "Expected 20 advancements, got " + advancements);
            for (String function : List.of("setup", "tick")) {
                check(loaded.data().getFunctionLibrary().getFunction(Identifier.parse("high_water:" + function)).isPresent(),
                    "Function failed compilation: " + function);
            }
            var trades = loaded.data().fullRegistries().lookup().lookupOrThrow(Registries.VILLAGER_TRADE);
            check(trades.get(ResourceKey.create(Registries.VILLAGER_TRADE,
                Identifier.parse("gi_trades:emerald_grass_block"))).isPresent(), "Missing custom trade");
            var preset = registries.lookupOrThrow(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST)
                .getOrThrow(ResourceKey.create(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST,
                    Identifier.withDefaultNamespace("overworld")));
            var generator = new NoiseBasedChunkGenerator(MultiNoiseBiomeSource.createFromPreset(preset), settingsHolder);
            int columns = 0;
            for (long seed : new long[] {-322026680007972738L, 0L, 123456789L}) {
                var random = RandomState.create(registries.lookupOrThrow(Registries.NOISE), seed, settings);
                for (int x : new int[] {-10000, -2048, -128, 0, 128, 2048, 10000}) {
                    for (int z : new int[] {-10000, -2048, -128, 0, 128, 2048, 10000}) {
                        var column = generator.getBaseColumn(x, z, LevelHeightAccessor.create(-64, 384), random);
                        check(column.getBlock(255).is(Blocks.WATER), "Missing water at sea surface: " + x + "," + z);
                        for (int y = 256; y < 320; y++) {
                            check(column.getBlock(y).isAir(), "Dry base terrain at " + x + "," + y + "," + z);
                        }
                        columns++;
                    }
                }
            }
            System.out.println("PASS " + pack + ": compatible pack; 20 advancements; 2 functions; trade; 9 disabled structure sets; "
                + columns + " terrain columns across 3 seeds.");
        }
        System.exit(0);
    }
}
