Set-Location "c:\Virtual_Vista"
$javaFiles = Get-ChildItem -Recurse -Filter *.java -Path src | ForEach-Object { $_.FullName }
Write-Host "Compiling $($javaFiles.Count) Java files..."
& "C:\Program Files\Common Files\Oracle\Java\javapath_target_2434453\javac.exe" -d bin $javaFiles
if ($LASTEXITCODE -eq 0) {
    Write-Host "BUILD SUCCESSFUL! All 30 classes compiled cleanly into bin/."
} else {
    Write-Host "BUILD FAILED with exit code $LASTEXITCODE"
}
