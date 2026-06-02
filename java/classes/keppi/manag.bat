setlocal
set PATH=.\bin;%PATH%
java %JAVA_OPTS% -classpath .\bin\FI_realitymodeler_server.jar FI.realitymodeler.server.Management %1 %2 %3 %4 %5
endlocal
