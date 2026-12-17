                                     // rule 1
/*class Parent{
    public void fun(){
        System.out.print("parent fun()");
    }
}
class child extends Parent{
    void fun(){
        System.out.println("inside child fun()");
    }
}
class Demo{
    public static void main(String[]args){
child c=new child();
c.fun();
    }
}*/


//               rule 2

/*class Parent{
    public void fun(){
        System.out.print("parent fun()");
    }
}
class child extends Parent{
   public int fun(){
        System.out.println("inside child fun()");
    }
}
class Demo{
    public static void main(String[]args){
child c=new child();
c.fun();
    }
}
    */



                    //Rule 3
            /*        class Plane{

                    }
                     class CargoPlane extends Plane{

                    }
                    
                    class Parent{
                        public Plane fun(){
                            System.out.println("parent fun()");
                              Plane p=new Plane();
                              return p;


                        }
                    }
                    class Child extends Parent{
                        public CargoPlane fun(){
                            System.out.println("inside child fun()");
                            CargoPlane cp=new CargoPlane();
                            return cp;
                        }
                    }
                    class Demo{
                        public static void main (String[]args){
                            Child c=new Child();
                            Parent p=new Parent();
                            p.fun();
                            c.fun();
                        }
                    }*/