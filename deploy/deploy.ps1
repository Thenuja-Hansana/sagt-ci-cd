# deploy.ps1 - deploy a .war to Tomcat and check it works.
# These are the same steps you did by hand, plus a backup of the old version.
#
# Usage:
#   powershell -ExecutionPolicy Bypass -File deploy\deploy.ps1 -WarFile <path-to-.war>

param(
    [Parameter(Mandatory = $true)]
    [string]$WarFile                        # which .war to deploy
)

$ErrorActionPreference = "Stop"             # stop at the first error, don't carry on

$Tomcat      = "C:\Program Files\Apache Software Foundation\Tomcat 9.0"
$AppName     = "container-check"
$WarInTomcat = "$Tomcat\webapps\$AppName.war"
$AppFolder   = "$Tomcat\webapps\$AppName"   # the folder Tomcat unpacks the .war into
$HealthUrl   = "http://localhost:8080/$AppName/health"
$BackupRoot  = "C:\tomcat-backups\$AppName"

# Helper: does /health answer right now? Returns true or false.
function Test-Health {
    try {
        $r = Invoke-WebRequest -UseBasicParsing $HealthUrl -TimeoutSec 5
        return $r.StatusCode -eq 200
    } catch {
        return $false
    }
}

# Helper: wait (up to 30 seconds) until the app stops answering
function Wait-AppDown {
    for ($i = 0; $i -lt 15 -and (Test-Health); $i++) { Start-Sleep -Seconds 2 }
}

# Step 0: check the new .war exists BEFORE touching Tomcat.
# If it is missing, stop here - the running app is left untouched.
if (-not (Test-Path $WarFile)) {
    Write-Host "ERROR: $WarFile not found. Nothing was changed."
    exit 1
}

# Step 1: back up the current version, then take it out of Tomcat.
$BackupDir = Join-Path $BackupRoot (Get-Date -Format "yyyy-MM-dd_HH-mm-ss")
if (Test-Path $WarInTomcat) {
    Write-Host "1. Backing up the old .war to $BackupDir ..."
    New-Item -ItemType Directory -Path $BackupDir -Force | Out-Null
    Move-Item $WarInTomcat "$BackupDir\$AppName.war"
    Wait-AppDown
} elseif (Test-Path $AppFolder) {
    # No .war, but the app is running from its unpacked folder - back up the folder instead
    Write-Host "1. No .war found - backing up the unpacked folder to $BackupDir ..."
    New-Item -ItemType Directory -Path $BackupDir -Force | Out-Null
    Copy-Item $AppFolder "$BackupDir\$AppName" -Recurse
} else {
    Write-Host "1. Nothing deployed yet - nothing to back up."
}

# The old app can keep running from its unpacked folder - make sure that is gone too.
Start-Sleep -Seconds 3                      # give Tomcat a moment to tidy up by itself
if (Test-Path $AppFolder) {
    Write-Host "   Removing the old unpacked folder..."
    Remove-Item $AppFolder -Recurse -Force -ErrorAction SilentlyContinue
    if (Test-Path $AppFolder) {
        Write-Host "ERROR: could not remove $AppFolder"
        exit 1
    }
    Wait-AppDown
}

# Step 2: put the new .war in place.
# Copy it to Tomcat's temp folder first, then MOVE it into webapps in one step,
# so Tomcat never sees a half-copied file.
Write-Host "2. Deploying $WarFile ..."
Copy-Item $WarFile "$Tomcat\temp\$AppName.war" -Force
Move-Item "$Tomcat\temp\$AppName.war" $WarInTomcat -Force

# Step 3: check it works - try /health every 2 seconds, for up to 60 seconds
Write-Host "3. Checking $HealthUrl ..."
for ($i = 0; $i -lt 30; $i++) {
    Start-Sleep -Seconds 2
    if (Test-Health) {
        Write-Host "SUCCESS: the app is up."
        exit 0
    }
}
Write-Host "FAILED: the app did not answer within 60 seconds."
exit 1
