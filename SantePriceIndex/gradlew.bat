@rem Gradle startup script for Windows
@rem When running with Android Studio, this is handled automatically
@if "%DEBUG%"=="" @echo off
setlocal
set GRADLE_OPTS=-Xmx512m
%JAVA_EXE% %GRADLE_OPTS% -classpath "%APP_HOME%\gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*
endlocal
