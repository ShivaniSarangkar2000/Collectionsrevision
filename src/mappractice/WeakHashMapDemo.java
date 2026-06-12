package mappractice;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {
    public static void main(String[] args) {
        //WeakHashMap extends AbstractMap and implements Map
        //An entry in a WeakHashMap will automatically be removed
        // when its key is no longer in ordinary use.

        WeakHashMap<String,Image> imageCache =new WeakHashMap<>();

       // String key1 = new String("img1");
       // String key2 = new String("img2");

     //   imageCache.put(new String("img1"),new Image("Image 1"));
      //  imageCache.put(new String("img2"), new Image("Image 2"));
        //Cache after running(some entries may be cleared) :{}

        loadCache(imageCache);
        System.out.println(imageCache);
        //{img1=Image 1, img2=Image 2}

       // key1 = null;
      //  key2 = null;//Cache after running(some entries may be cleared) :{}


        System.gc();
        simulateApplicationRunning();
        System.out.println("Cache after running(some entries may be cleared) :" + imageCache);
    }//Cache after running(some entries may be cleared) :{img1=Image 1, img2=Image 2}

     public static void loadCache(Map<String, Image> imageCache) {
        String k1 = new String("img1");
        String k2 =new String("img2");

        imageCache.put(k1,new Image("Image 1"));
        imageCache.put(k2, new Image("Image 2"));
    }//{img1=Image 1, img2=Image 2}
    //Simulating application running ...
    //Cache after running(some entries may be cleared) :{}

    //after key1 key2 -- empty
    //Cache after running(some entries may be cleared) :{}

    private static void simulateApplicationRunning() {
        System.out.println("Simulating application running ... ");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}

class Image{

    private String name;

    public Image(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}