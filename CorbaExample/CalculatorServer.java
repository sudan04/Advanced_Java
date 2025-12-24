public class CalculatorServer {
  public static void main(String[] args) {
    try {
      
      //orb helps client communicate with remote CORBA server
      ORB orb = ORB.init(args, null);

      //get reference to the rootPOA (manages CORBA objects)
      POA rootPOA = POAHelper.narrow(
        orb.resolve_initial_refrences("RootPOA")
      );

      //activate the POA manager so it can process requests
      rootPOA.the_POAManager().activate();


      CalculatorImpl calculatorImpl = new CalculatorImpl();

      org.omg.CORBA.Object ref =  rootPOA.servant_to_reference(calculatorImpl);
      
      Calculator href = CalculatorHelper.narrow(ref);

      NamingContextExt ncRef = NamingContextHelper.arrow(
        orb.resolve_initial_refrences("NameService")
      );

      ncRef.rebind(ncRef.to_name("CalculatorService"), href);

      System.out.println("calculator service ready");

      orb.run();

    
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}