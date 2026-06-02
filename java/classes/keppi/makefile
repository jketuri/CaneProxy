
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

all:                    $(BIN)\keppi_setup.exe

$(BIN)\keppi_setup.exe: $(OBJ)\keppi_setup.obj
    link $(DEBUG) /nodefaultlib /out:$@ $** msvcrt.lib advapi32.lib kernel32.lib user32.lib
    dir $@

{}.cpp{$(OBJ)}.obj:
    $(CLL) $<
