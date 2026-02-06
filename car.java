class car
{
 class Engine
{
public void showEngineType()
{
 System.out.println("car: BMW");
 System.out.println("Engine type: Petrol");
}
}
 public static void main(String [] args)
{
 car c=new car();
 car.Engine e = c.new Engine();
 e.showEngineType();
}
}