import java.util.*;

public class View_Location extends Add_Location{

    private int accessArea;

    public View_Location(int accessArea) {
        this.accessArea = accessArea;
    }

    public void viewLocation(int accessArea) {
        Scanner scanner = new Scanner(System.in);

        accessArea = scanner.nextInt();
        areas.get(accessArea);
    }
}
