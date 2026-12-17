/*class Plane{
    void fly(){
        System.out.println("plane ia flying");
    }
}
class CargoPlane extends Plane{
void fly(){
    System.out.println("cargoplane is flying at low heigth");
}
}
class PassengerPlane extends Plane{
    void fly(){
        System.out.println("PassengerPlane is flying at medium heigth");
    }
}
class FighterPlane extends Plane{
    void fly(){
        System.out.print("Passengerplane is flying at great hieght");
    }
}


public class poly{
    public static void main(String[]args){
        CargoPlane cp=new CargoPlane();
        PassengerPlane pp=new PassengerPlane();
        FighterPlane fp=new FighterPlane();

        //cp.fly(); it is not polymorphinm 
        //pp.fly();
        //fp.fly();

        // it is achieved by loose coupling

        Plane ref;
        ref=cp;
        ref.fly();

        ref=pp;
        ref.fly();

        ref=fp;
        ref.fly();
    }
}*/



// by using specialized method 


/*class Plane{
    void fly(){
        System.out.println("plane ia flying");
    }
}
class CargoPlane extends Plane{
void fly(){
    System.out.println("cargoplane is flying at low heigth");
}
void CarryCargo(){
    System.out.println("carrycargo is flying low");
}
}
class PassengerPlane extends Plane{
    void fly(){
        System.out.println("PassengerPlane is flying at medium heigth");
    }
    void CarryPassenger(){
        System.out.println("Carrypassenger is flying at medium heigth");
    }
}
class FighterPlane extends Plane{
    void fly(){
        System.out.println("Passengerplane is flying at great hieght");
    }
    void CarryFighter(){
        System.out.println("carryfighter is flying at greatheigth");
    }
}


public class poly{
    public static void main(String[]args){
        CargoPlane cp=new CargoPlane();
        PassengerPlane pp=new PassengerPlane();
        FighterPlane fp=new FighterPlane();*/
/* 
        //cp.fly(); it is not polymorphinm 
        //pp.fly();
        //fp.fly();

        // it is achieved by loose coupling
                         //error
         // specialized method is undefined for the type plane
    Plane ref;
        ref=cp;
        ref.fly();
        ref.CarryCargo();

        ref=pp;
        ref.fly();
        ref.CarryPassenger();

        ref=fp;
        ref.fly();
        ref.CarryFighter();
        
*/
/* 
        //it only can achieved by down casting
         Plane ref;
          ref=cp;
        ref.fly();
        ((CargoPlane)ref).CarryCargo();

        ref=pp;
        ref.fly();
        ((PassengerPlane)ref).CarryPassenger();
 
        ref=fp;
        ref.fly();
        ((FighterPlane)ref).CarryFighter();
    }
}
*/




 // example of advantage of polymorphism  for code reduction and code usability
  //refer the advantage 
/*class Plane{
    void fly(){
        System.out.println("plane ia flying");
    }
    void land(){
          System.out.println("plane ia landing");
    }
    void takeoff(){
          System.out.println("plane ia takeoffing");
    }
}
class CargoPlane extends Plane{
void fly(){
    System.out.println("cargoplane is flying at low heigth");
}
void CarryCargo(){
    System.out.println("carrycargo is flying low");
}
}
class PassengerPlane extends Plane{
    void fly(){
        System.out.println("PassengerPlane is flying at medium heigth");
    }
    void CarryPassenger(){
        System.out.println("Carrypassenger is flying at medium heigth");
    }
}
class FighterPlane extends Plane{
    void fly(){
        System.out.println("Passengerplane is flying at great hieght");
    }
    void CarryFighter(){
        System.out.println("carryfighter is flying at greatheigth");
    }
}

class Airpot{
    void permit(Plane ref){
        ref.takeoff();
        ref.fly();
        ref.land();
    }
}
      
public class poly{
    public static void main(String[]args){
        CargoPlane cp=new CargoPlane();
        PassengerPlane pp=new PassengerPlane();
        FighterPlane fp=new FighterPlane();

        Airpot a=new Airpot();
        a.permit(cp);
        a.permit(pp);
        a.permit(fp);
    }
}*/