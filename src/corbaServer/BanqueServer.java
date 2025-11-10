package corbaServer;

import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import javax.naming.*;
import javax.naming.Context;
import service.BanqueImpl;

public class BanqueServer {

    public static void main(String[] args) {
        try {
          
            ORB orb = ORB.init(args, null);

            
            POA rootpoa = (POA) orb.resolve_initial_references("RootPOA");
            rootpoa.the_POAManager().activate();

           
            Context ctx = new InitialContext();

            
            BanqueImpl banqueServant = new BanqueImpl();

            
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueServant);

           
            ctx.rebind("BanqueService", ref);

            System.out.println("Serveur CORBA Banque prêt et en attente...");

       
            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
