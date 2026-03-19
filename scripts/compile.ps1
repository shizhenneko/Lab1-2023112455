$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $PSScriptRoot
$outMain = Join-Path $root "out\main"
$outTest = Join-Path $root "out\test"

New-Item -ItemType Directory -Force $outMain, $outTest | Out-Null

$mainSources = Get-ChildItem -Path (Join-Path $root "src\main\java") -Recurse -Filter *.java | ForEach-Object { $_.FullName }
if ($mainSources.Count -gt 0) {
    javac -encoding UTF-8 -d $outMain $mainSources
}

$testSources = Get-ChildItem -Path (Join-Path $root "src\test\java") -Recurse -Filter *.java | ForEach-Object { $_.FullName }
if ($testSources.Count -gt 0) {
    javac -encoding UTF-8 -cp $outMain -d $outTest $testSources
}

