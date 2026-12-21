import org.Session9.Apple;
import org.testng.annotations.Test;

public class MyTestNG1 {
    @Test
    public void test1(){
        Apple apple = new Apple();
        apple.color = "red";
        apple.model = "Apple 17Pro";
        apple.contacts.put ("Mike", "555123456");
        apple.contacts.put ("John", "666666666");


        System.out.println(apple.phoneByName("Mike"));
        System.out.println(apple.nameByPhone("666666666"));
    }
}
