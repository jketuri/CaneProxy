rm /tmp/out
find . -name "*.jar" -print -exec jar -tvf {} >>/tmp/out \;
