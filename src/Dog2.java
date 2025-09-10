/**
 * Represents a basic dog.
 */
public class Dog2 {
    private String speech = "Woof!";
    private String name = "Bark Choy";

    /**
     * Prints the dog's speech value.
     */
    public void speak() {
        System.out.println(speech);
    }

    /**
     * Dog retrieves specified object.
     * @param thing the object to be retrieved
     * @return the object that was retrieved
     */
    public Object fetch(Object thing) {
        return thing;
    }
}
