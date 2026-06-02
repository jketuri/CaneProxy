
package FI.realitymodeler.p2p;

import java.rmi.*;
import java.rmi.server.*;
import javax.jms.*;

public class RemotePeer2PeerSessionPoolImpl extends UnicastRemoteObject implements RemotePeer2PeerSessionPool {
    static final long serialVersionUID = 0L;

    public RemotePeer2PeerSessionPoolImpl() throws RemoteException {
    }

    public RemotePeer2PeerServerSession getServerSession() throws RemoteException, JMSException {
        return null;
    }

}
