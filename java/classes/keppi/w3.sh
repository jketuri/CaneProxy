#!/bin/bash
initialFactory="com.evermind.server.ApplicationClientInitialContextFactory"
if test "$1" != ""
then
providerUrl="opmn:ormi://172.18.100.52:6004:oc4j_hpinteger/axis"
securityCredentials=welcome
else
providerUrl="ormi://localhost:23791/axis"
securityCredentials=admin
fi
/usr/java/jdk1.5.0_07/bin/java -DinitialFactory="$initialFactory" -DproviderUrl="$providerUrl" -DsecurityPrincipal=admin -DsecurityCredentials="$securityCredentials" -Djava.compiler=NONE FI.realitymodeler.server.W3Server -v
