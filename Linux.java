public class Linux{

    public static void main(String[] args) {
        int a = 10l;

        int b = 202;
        System.out.println(a+b);
        System.out.println(a/b);

        String word =Linux.name();
        System.out.println(word);
    }

    public void demo(){
        logger.info("Shahid Sheikh");
    }
    
    public static String name(){
        return "This is a Linux class";
    }
}
