$ErrorActionPreference = 'Stop'
Push-Location (Join-Path $PSScriptRoot '..')
$classes = Join-Path ([IO.Path]::GetTempPath()) ("flipfull-" + [guid]::NewGuid().ToString())
try {
    New-Item -ItemType Directory -Path $classes | Out-Null
    $jdk = if ($env:JAVA_HOME) { Join-Path $env:JAVA_HOME 'bin' } else { $null }
    $javac = if ($jdk) { Join-Path $jdk 'javac.exe' } else { 'javac' }
    $java = if ($jdk) { Join-Path $jdk 'java.exe' } else { 'java' }
    $src = 'app/src/main/java/dev/flipfull/app'
    & $javac --release 17 -encoding UTF-8 -d $classes "$src/CoverState.java" "$src/VerifiedBuild.java" "$src/WindowReply.java" "$src/CoverEventPolicy.java" 'tests/PolicyTest.java'
    if ($LASTEXITCODE -ne 0) { throw 'Host compilation failed' }
    & $java -cp $classes dev.flipfull.app.PolicyTest
    if ($LASTEXITCODE -ne 0) { throw 'Host tests failed' }
} finally {
    Remove-Item -LiteralPath $classes -Recurse -Force -ErrorAction SilentlyContinue
    Pop-Location
}
