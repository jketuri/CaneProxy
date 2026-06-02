
# makefile for NT

!IFDEF M64
BIN=$(JAVAHOME)\bin64
OPENSSL_DIR=$(OPENSSL64)
!ELSE
BIN=$(JAVAHOME)\bin
OPENSSL_DIR=$(OPENSSL)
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

RMIC="$(JDKHOME)\bin\rmic"
JAVAC="$(JDKHOME)\bin\javac" -deprecation
JAVAH="$(JDKHOME)\bin\javah"
NBS=$(JAVAHOME)\nbs\SDK\runtime
CLL=cl /D_CRT_SECURE_NO_WARNINGS /DWIN32 /Fo$@ /EHsc /Gs /Gy /I"$(JDKHOME)\include" /I"$(JDKHOME)\include\win32" /I"$(NBS)" /I"$(OPENSSL_DIR)\inc32" /MD /Ox /W3 /WX $(DEBUG_C) /c

all:                                $(BIN)\FI_realitymodeler.dll $(BIN)\FI_realitymodeler_ssl.dll

$(BIN)\FI_realitymodeler.dll:   $(OBJ)\W3File.obj $(OBJ)\MultiSocketImpl.obj $(OBJ)\SocketSet.obj
    link $(DEBUG) /dll /nodefaultlib /out:$@ $** msvcrt.lib kernel32.lib oldnames.lib ws2_32.lib
    dir $@

$(BIN)\FI_realitymodeler_ssl.dll:   $(OBJ)\SecureSocketsLayer.obj
    link $(DEBUG) /dll /nodefaultlib /out:$@ $** msvcrt.lib kernel32.lib $(OPENSSL_DIR)\out32dll\libeay32.lib $(OPENSSL_DIR)\out32dll\ssleay32.lib
    dir $@

$(OBJ)\W3File.obj:                 W3File.cpp W3File.java
    $(JAVAC) W3File.java
    $(JAVAH) -jni FI.realitymodeler.W3File
    $(CLL) W3File.cpp

$(OBJ)\MultiSocketImpl.obj:         MultiSocketImpl.cpp MultiSocketImpl.java
    $(JAVAC) MultiSocketImpl.java
    $(JAVAH) -jni FI.realitymodeler.MultiSocketImpl
    $(CLL) MultiSocketImpl.cpp

$(OBJ)\SocketSet.obj:               SocketSet.cpp SocketSet.java
    $(JAVAC) SocketSet.java
    $(JAVAH) -jni FI.realitymodeler.SocketSet
    $(CLL) SocketSet.cpp

$(OBJ)\SecureSocketsLayer.obj:      SecureSocketsLayer.cpp SecureSocketsLayer.java
    $(JAVAC) SecureSocketsLayer.java
    $(JAVAH) -jni FI.realitymodeler.SecureSocketsLayer
    $(CLL) SecureSocketsLayer.cpp

{}.cpp{$(OBJ)}.obj:
    $(CLL) $<
