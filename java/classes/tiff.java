
import FI.realitymodeler.image.*;
import java.net.*;

public class tiff extends ContentHandler
{

public Object getContent(URLConnection u)
{
	try
	{
		return new TiffImage(null, 0, 0);
	}
	catch (Exception ex)
	{
		return null;
	}
}

}
