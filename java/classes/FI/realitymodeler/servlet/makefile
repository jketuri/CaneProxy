
# makefile for NT

!IFDEF M64
BIN=$(JAVAHOME)\bin64
MEM64=-m64
!ELSE
BIN=$(JAVAHOME)\bin
MEM64=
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
CLL=cl /D_CRT_SECURE_NO_WARNINGS /DWIN32 /Fo$@ /EHsc /Gs /Gy /I"$(JDKHOME)\include" /I"$(JDKHOME)\include\win32" /Ox /WX $(DEBUG_C) /c

all:                                    $(BIN)\install.exe $(BIN)\FI_realitymodeler_servlet.dll

$(BIN)\install.exe:                     $(OBJ)\install.obj
    link /nodefaultlib /out:$@ $** msvcrt.lib advapi32.lib kernel32.lib user32.lib

$(BIN)\FI_realitymodeler_servlet.dll:   $(OBJ)\WordController.obj
    link /dll /nodefaultlib /out:$@ $** msvcrt.lib advapi32.lib kernel32.lib ole32.lib oleaut32.lib uuid.lib
    dir $@

$(OBJ)\WordController.obj:              WordController.cpp WordController.java
    $(JAVAC) WordController.java
    $(JAVAH) -jni FI.realitymodeler.servlet.WordController
    $(CLL) WordController.cpp

{}.cpp{$(OBJ)}.obj:
    $(CLL) $<
