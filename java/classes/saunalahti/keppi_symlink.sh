ln -ns $HOME/webapps/i $HOME/KeppiProxy/webapps/i
rm -rf $HOME/KeppiProxy/webapps/ROOT
ln -fns $HOME/wwwroot $HOME/KeppiProxy/webapps/ROOT
ln -ns $HOME/webapps/jason-0.5 $HOME/KeppiProxy/webapps/jason-0.5
ln -ns $HOME/webapps/leadsManager $HOME/KeppiProxy/webapps/leadsManager
ln -ns $HOME/webapps/settings $HOME/KeppiProxy/webapps/settings
ln -ns $HOME/webapps/sso $HOME/KeppiProxy/webapps/sso
ln -ns $HOME/webapps/wagner $HOME/KeppiProxy/webapps/wagner
ln -ns $HOME/wwwroot/cgi-bin $HOME/KeppiProxy/cgi-bin
