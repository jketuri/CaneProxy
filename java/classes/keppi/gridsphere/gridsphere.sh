if test "$1" != ""
then
PROGRAM_DIR=$1
else
PROGRAM_DIR=$HOME/KeppiProxy
fi
export CATALINA_HOME=$PROGRAM_DIR
mkdir -p $PROGRAM_DIR/conf/Catalina/localhost
find webapps/gridsphere/jsp -name "*.jsp" -exec ./gridsphere1.sh {} \;
yes | ant install
