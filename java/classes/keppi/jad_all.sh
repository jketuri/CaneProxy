find . -name "*.class" -print -exec `dirname $0`/jad_one.sh {} \;
