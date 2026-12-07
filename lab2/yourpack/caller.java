package lab2.yourpack;
import  lab2.mypackage.myclass;
public class caller extends myclass {
public static void main(String args[]){
    myclass obj = new myclass();
    myclass obj1 = new caller();
    obj.showdata();
    obj1.showdata();

}

}
