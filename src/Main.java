//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int i = 10;
        System.out.println("using while loop");
        while (i <= 20) {
            System.out.println(i + "");
            i++;
        }
        int j= 10;
        System.out.println("using do while loops");
        do {
            System.out.println(j + "");
        }
        while (j <= 20);
        System.out.println("");

        Reel reel1 = new Reel();
        reel1.user ="User987";
        reel1.lenthInSeconds =20;
        reel1.isPublished =true;

        Reel reel2 =new Reel();
        reel2.user = "User321";
        reel2.lenthInSeconds = 40;
        reel2.isPublished =false;

        System.out.println("Reel1:");
        System.out.println("User:" + reel1.user);
        System.out.println("Lenth:" + reel1.lenthInSeconds + "Seconds");
        System.out.println("Publish;" + reel1.isPublished);


        System.out.println("Reel2:");
        System.out.println("User:" + reel2.user);
        System.out.println("Lenth:" + reel2.lenthInSeconds + "Seconds");
        System.out.println("Publish:" + reel2.isPublished);




    }
}