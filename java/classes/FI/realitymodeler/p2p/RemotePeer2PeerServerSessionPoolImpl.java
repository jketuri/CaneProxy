
package FI.realitymodeler.p2p;

import java.rmi.*;
import java.rmi.server.*;
import javax.jms.*;

public class RemotePeer2PeerServerSessionPoolImpl extends UnicastRemoteObject implements RemotePeer2PeerServerSessionPool {
    static final long serialVersionUID = 0L;

    public RemotePeer2PeerServerSessionPoolImpl() throws RemoteException {
    }

    public RemotePeer2PeerServerSession getServerSession() throws JMSException {
        return null;
    }

}
