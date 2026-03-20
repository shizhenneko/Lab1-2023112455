$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $PSScriptRoot
& (Join-Path $PSScriptRoot "compile.ps1")
$classpath = (Join-Path $root "out\main") + ";" + (Join-Path $root "out\test")
java -cp $classpath lab1.tests.TestMain
