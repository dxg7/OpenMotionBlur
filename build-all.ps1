$ErrorActionPreference = "Stop"

$versions = @(
	@{ mc = "1.21.11"; api = "0.141.6+1.21.11"; mappings = "true";  java = "21"; modmenu = "17.0.0" },
	@{ mc = "26.1";    api = "0.145.1+26.1";   mappings = "false"; java = "25"; modmenu = "18.0.0" },
	@{ mc = "26.1.1";  api = "0.145.4+26.1.1"; mappings = "false"; java = "25"; modmenu = "18.0.0" },
	@{ mc = "26.1.2";  api = "0.155.2+26.1.2"; mappings = "false"; java = "25"; modmenu = "18.0.0" },
	@{ mc = "26.2";    api = "0.157.0+26.2";   mappings = "false"; java = "25"; modmenu = "20.0.1" }
)

$root = $PSScriptRoot
$dist = Join-Path $root "dist"
$failures = @()

foreach ($v in $versions) {
	Write-Host ""
	Write-Host "=== Building OpenMotionBlur for Minecraft $($v.mc) ===" -ForegroundColor Cyan
	$props = @(
		"-Pminecraft_version=$($v.mc)",
		"-Pfabric_api_version=$($v.api)",
		"-Pminecraft_mappings=$($v.mappings)",
		"-Pjava_release=$($v.java)",
		"-Pmodmenu_version=$($v.modmenu)"
	) | ForEach-Object { "`"$_`"" }
	Push-Location $root
	try {
		& .\gradlew.bat build -x test --console=plain $props
		if ($LASTEXITCODE -ne 0) { throw "gradlew build failed for $($v.mc) (exit $LASTEXITCODE)" }
	}
	catch {
		$failures += $v.mc
		Write-Host "BUILD FAILED for Minecraft $($v.mc): $($_.Exception.Message)" -ForegroundColor Red
		Pop-Location
		continue
	}
	Pop-Location

	$out = Join-Path $dist $v.mc
	New-Item -ItemType Directory -Path $out -Force | Out-Null
	$names = @("omb-1.0.0-$($v.mc).jar", "omb-1.0.0-$($v.mc)-sources.jar")
	foreach ($n in $names) {
		Copy-Item (Join-Path $root "build\libs\$n") (Join-Path $out $n) -Force
	}
	Write-Host "Copied jars for $($v.mc) to dist\$($v.mc)" -ForegroundColor Green
}

Write-Host ""
Write-Host "=== Summary ===" -ForegroundColor Cyan
if ($failures.Count -eq 0) {
	Write-Host "All 5 versions built successfully." -ForegroundColor Green
}
else {
	Write-Host "Failed versions: $($failures -join ', ')" -ForegroundColor Red
	exit 1
}
