param([string]$Game = '', [string]$TangyuanJar = '')
$ErrorActionPreference = 'Stop'

$Root = Split-Path -Parent $MyInvocation.MyCommand.Path
$localPaths = Join-Path $Root 'local.paths.ps1'
if (Test-Path -LiteralPath $localPaths) {
    . $localPaths
}
if ([string]::IsNullOrWhiteSpace($Game)) { $Game = $env:MC_GAME_DIR }
if ([string]::IsNullOrWhiteSpace($Game)) {
    throw "Missing local Minecraft path. Create a gitignored local.paths.ps1 or pass -Game <mcDir> (or set MC_GAME_DIR)."
}
$Lib = Join-Path $Game 'libraries'

$cp = @(
    "$Lib\net\minecraft\client\1.20.1-20230612.114412\client-1.20.1-20230612.114412-srg.jar",
    "$Lib\net\minecraftforge\forge\1.20.1-47.4.11\forge-1.20.1-47.4.11-client.jar",
    "$Lib\net\minecraftforge\forge\1.20.1-47.4.11\forge-1.20.1-47.4.11-universal.jar",
    "$Lib\org\joml\joml\1.10.5\joml-1.10.5.jar"
) -join ';'

$Build = Join-Path $Root 'build'
$out = Join-Path $Build ([guid]::NewGuid().ToString('N'))
$classes = Join-Path $out 'classes'
$metaInf = Join-Path $classes 'META-INF'
New-Item -ItemType Directory -Path $metaInf -Force | Out-Null

$sources = (Get-ChildItem "$Root\src" -Recurse -Filter *.java).FullName
javac --release 17 -encoding UTF-8 -proc:none -cp $cp -d $classes $sources
if ($LASTEXITCODE) { throw 'TangyuanApi compile failed' }

Copy-Item -LiteralPath (Join-Path $Root 'LICENSE') -Destination (Join-Path $metaInf 'LICENSE') -Force

$jar = Join-Path $Build 'tangyuan-api-1.3.jar'
jar cf $jar -C $classes .
if ($LASTEXITCODE) { throw 'TangyuanApi packaging failed' }

# Verify jar contains META-INF/LICENSE and zero test classes
$entries = jar tf $jar
if ($LASTEXITCODE) { throw 'jar tf failed' }
if (-not ($entries -contains 'META-INF/LICENSE')) {
    throw 'Jar is missing META-INF/LICENSE'
}
$testEntries = @($entries | Where-Object { $_ -match 'Check\.class$' })
if ($testEntries.Count -ne 0) {
    throw "Jar contains unexpected test classes: $($testEntries -join ', ')"
}

# Optional ASM parity & zero-internal-ref verification against a Tangyuan runtime jar
if ([string]::IsNullOrWhiteSpace($TangyuanJar)) {
    $defaultTy = Join-Path $Root '..\Tangyuan\build\tangyuan-0.28.1.jar'
    if (Test-Path -LiteralPath $defaultTy) {
        $TangyuanJar = $defaultTy
    }
}
if (-not [string]::IsNullOrWhiteSpace($TangyuanJar) -and (Test-Path -LiteralPath $TangyuanJar)) {
    $asm = "$Lib\org\ow2\asm\asm\9.8\asm-9.8.jar;$Lib\org\ow2\asm\asm-tree\9.8\asm-tree-9.8.jar"
    javac --release 17 -encoding UTF-8 -proc:none -cp $asm -d $out "$Root\test\ApiStubParityCheck.java"
    if ($LASTEXITCODE) { throw 'ApiStubParityCheck compile failed' }
    java -ea -cp "$out;$asm" ApiStubParityCheck $jar $TangyuanJar
    if ($LASTEXITCODE) { throw 'ApiStubParityCheck failed' }
} else {
    Write-Host "[Build] Skipped ApiStubParityCheck (pass -TangyuanJar <path> to enable)"
}

Write-Host "[Build] TangyuanApi jar OK ($($entries.Count) entries, META-INF/LICENSE present)"
Get-Item $jar | Select-Object FullName, Length
Get-FileHash $jar
