$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$repo = Split-Path -Parent $PSScriptRoot
$dist = Join-Path $repo 'dist'
[IO.Directory]::CreateDirectory($dist) | Out-Null

foreach ($language in 'en', 'uk') {
    $source = Join-Path $repo $language
    $suffix = if ($language -eq 'uk') { '-uk' } else { '' }
    $destination = Join-Path $dist "HighWater-v1.2.0-mc26.4$suffix.zip"
    $stream = [IO.File]::Open($destination, [IO.FileMode]::Create)
    $archive = [IO.Compression.ZipArchive]::new($stream, [IO.Compression.ZipArchiveMode]::Create)
    try {
        $files = @(Get-Item (Join-Path $source 'pack.mcmeta'), (Join-Path $source 'pack.png'))
        $files += @(Get-ChildItem (Join-Path $source 'data') -Recurse -File)
        foreach ($file in $files | Sort-Object FullName) {
            $relative = $file.FullName.Substring($source.Length + 1).Replace('\', '/')
            [IO.Compression.ZipFileExtensions]::CreateEntryFromFile($archive, $file.FullName, $relative) | Out-Null
        }
        [IO.Compression.ZipFileExtensions]::CreateEntryFromFile($archive, (Join-Path $repo 'LICENSE'), 'LICENSE') | Out-Null
    } finally {
        $archive.Dispose()
        $stream.Dispose()
    }
    Write-Output "Built $destination"
}
