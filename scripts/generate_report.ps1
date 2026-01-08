Write-Host "Generating Serenity report copy..."
$reportSource = "target\site\serenity"
$reportDestination = "reports\serenity-latest"

if (!(Test-Path $reportSource)) {
    Write-Error "Report not found. Run tests first (mvn clean verify)."
    exit 1
}

if (Test-Path $reportDestination) {
    Remove-Item -Recurse -Force $reportDestination
}

New-Item -ItemType Directory -Force -Path $reportDestination | Out-Null
Copy-Item -Recurse -Force (Join-Path $reportSource '*') $reportDestination

Write-Host "Report copied to $reportDestination"
