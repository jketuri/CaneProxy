
package FI.realitymodeler.protocol.ldap;

import FI.realitymodeler.*;
import java.net.*;

public class Handler extends FI.realitymodeler.protocol.ftp.Handler
{

public URLConnection openConnection(URL url)
{
	return new W3LdapURLConnection(url);
}

}
