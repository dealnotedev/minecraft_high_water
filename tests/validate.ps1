param(
    [Parameter(Mandatory = $true)][string]$JavaHome,
    [Parameter(Mandatory = $true)][string]$ServerJar
)

$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$repo = Split-Path -Parent $PSScriptRoot
$runtime = Join-Path $repo '.validation/runtime-26.4'
$java = Join-Path (Resolve-Path $JavaHome).Path 'bin/java.exe'
$javac = Join-Path (Resolve-Path $JavaHome).Path 'bin/javac.exe'
$jarPath = (Resolve-Path $ServerJar).Path
$expectedHash = '61082a6d523bb729ae1e775a0c3c74bdee576c27'
if ((Get-FileHash $jarPath -Algorithm SHA1).Hash -ne $expectedHash) {
    throw 'Use the unmodified official Minecraft Java Edition 26.4 server JAR.'
}

[IO.Directory]::CreateDirectory($runtime) | Out-Null
$archive = [IO.Compression.ZipFile]::OpenRead($jarPath)
try {
    foreach ($entry in $archive.Entries | Where-Object { $_.FullName -match '^META-INF/(libraries|versions)/.+\.jar$' }) {
        $target = [IO.Path]::GetFullPath((Join-Path $runtime $entry.FullName))
        if (-not $target.StartsWith($runtime + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase)) {
            throw 'Invalid archive entry path.'
        }
        [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($target)) | Out-Null
        [IO.Compression.ZipFileExtensions]::ExtractToFile($entry, $target, $true)
    }
} finally {
    $archive.Dispose()
}

& (Join-Path $repo 'scripts/build.ps1')
$classpath = (@($runtime) + @(Get-ChildItem $runtime -Recurse -Filter '*.jar' | ForEach-Object FullName)) -join [IO.Path]::PathSeparator
Push-Location $runtime
try {
    & $javac -cp $classpath -d $runtime (Join-Path $PSScriptRoot 'ValidatePack.java')
    if ($LASTEXITCODE -ne 0) { throw 'Validation harness compilation failed; use JDK 25.' }
    foreach ($pack in 'HighWater-v1.2.0-mc26.4.zip', 'HighWater-v1.2.0-mc26.4-uk.zip') {
        & $java '-Xmx2G' '--enable-native-access=ALL-UNNAMED' -cp $classpath ValidatePack (Join-Path $repo 'dist') $pack
        if ($LASTEXITCODE -ne 0) { throw "Validation failed: $pack" }
    }
} finally {
    Pop-Location
}
