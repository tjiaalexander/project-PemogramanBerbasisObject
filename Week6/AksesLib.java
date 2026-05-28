//@alexander - a112416046
//AksesLib.java
package Week6;
import id.ac.dinus.lib.*;
import id.ac.dinus.test.*;

public class AksesLib{
    public static void main(String[] args) {
        MyLib m = new MyLib();
        m.cetak();

        YourLib y = new YourLib();
        y.cetak2(); 

        HisLib h = new HisLib();
        h.cetak3();
    }
}