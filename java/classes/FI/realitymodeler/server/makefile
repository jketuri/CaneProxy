
# makefile for NT

!IFDEF M64
BIN=$(JAVAHOME)\bin64
!ELSE
BIN=$(JAVAHOME)\bin
!ENDIF
!IFDEF D
!IFDEF M64
DEBUG=$(JAVAHOME)\debug64
OBJ=$(JAVAHOME)\debug64
!ELSE
DEBUG=$(JAVAHOME)\debug
OBJ=$(JAVAHOME)\debug
!ENDIF
DEBUG_C=/Zi
!ELSE
DEBUG=
DEBUG_C=
!IFDEF M64
OBJ=$(JAVAHOME)\obj64
!ELSE
OBJ=$(JAVAHOME)\obj
!ENDIF
!ENDIF

JAVAC="$(JDKHOME)\bin\javac" -deprecation
JAVAH="$(JDKHOME)\bin\javah"
CLL=cl /D_CRT_SECURE_NO_WARNINGS /DWIN32 /Fo$@ /EHsc /Gs /Gy /I"$(JDKHOME)\include" /I"$(JDKHOME)\include\win32" /MD /Ox /WX $(DEBUG_C) /c

all:                                    $(BIN)\W3Service.exe $(BIN)\FI_realitymodeler_native.dll

$(BIN)\W3Service.exe:                   $(OBJ)\W3Service.obj
    link $(DEBUG) /nodefaultlib /out:$@ $** msvcrt.lib advapi32.lib kernel32.lib
    dir $@

$(BIN)\FI_realitymodeler_native.dll:    $(OBJ)\W3Server.obj $(OBJ)\Native.obj
    link /dll /nodefaultlib /out:$@ $** msvcrt.lib advapi32.lib kernel32.lib netapi32.lib
    dir $@

$(OBJ)\W3Server.obj:                    W3Server.cpp W3Server.java
    $(JAVAC) W3Server.java
    $(JAVAH) -jni FI.realitymodeler.server.W3Server
    $(CLL) W3Server.cpp

$(OBJ)\Native.obj:                      Native.cpp Native.h Native.java
    $(JAVAC) Native.java
    $(JAVAH) -jni FI.realitymodeler.server.Native
    $(CLL) Native.cpp

{}.cpp{$(OBJ)}.obj:
    $(CLL) $<
