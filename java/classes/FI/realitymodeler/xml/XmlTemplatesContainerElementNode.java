
package FI.realitymodeler.xml;

import org.apache.crimson.parser.*;
import org.apache.crimson.tree.*;
import java.io.*;

public class XmlTemplatesContainerElementNode extends ElementNode
{

public void writeXml(XmlWriteContext context) throws IOException
{
	super.writeChildrenXml(context);
}

}