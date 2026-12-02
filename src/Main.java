import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);



        Add_Location add_location = new Add_Location();
        //Remove_Location remove_location = new Remove_Location();
        //View_Location view_location = new View_Location();
        Add_Property add_property = new Add_Property();

        //Add_Location location = new Add_Location();

        /*
        // Further attempt of the getters and setters.
        String name_of_area;
        int area_place;
        int numOfAreas = scanner.nextInt();

        Area area = new Area(name_of_area = scanner.nextLine(), area_place = scanner.nextInt());
        */


        // Auto input
        //location.addArea("Caphilly");
        //location.addArea("Rhonda");


        // Manual input

        // New version


        System.out.println("Welcome to accommodations.");
        int stop =  scanner.nextInt();


        // Having an input stop the while loop
        // This code was adapted from YouTube channel Bro Code 05/12/2024
        // Accessed 20/10/2026
        // Link: https://www.youtube.com/watch?v=ZjHJrmYknrk&list=PLZPZq0r_RZOOj_NOZYq_R2PECIMglLemc&index=22
        //Added code to make it easier to break loop.
        // while loop is used to allow user to keep looping
        while(stop != 0){
            System.out.println("Select an option:");
            int choice = scanner.nextInt();

            // Creating a switch statement
            // This code was referenced from w3schools (Unsure on date)
            // Accessed 20/10/2026
            // Added code as a reference to learn how to make switch statement.
            // Switch statement used to easily select option.
            switch (choice){
                case 1:
                    // Add an area
                    // Implementing the ability to have a for loop to add more than one input
                    // This code was adapted from YouTube channel Bro Code 05/12/2024
                    // Accessed 21/10/2026
                    // Link: https://www.youtube.com/watch?v=vOmZ4JFhRds&list=PLZPZq0r_RZOOj_NOZYq_R2PECIMglLemc&index=23
                    //Added code to add more than one area.
                    System.out.println("How many areas do you want?");
                    int numOfAreas = scanner.nextInt();
                    String inputArea = "";

                    System.out.println("Enter the areas you want to add: ");
                    for (int i = 0; i <= numOfAreas; i++) {
                        add_location.addArea(inputArea =  scanner.nextLine());
                    }

                    add_location.showAreas();

                    break;

                case 2:
                    // Add property.
                    add_location.showAreas();

                    // Select the area
                    System.out.println("Which area do you want to add properties to.");
                    add_location.displayArea(scanner.nextInt());
                    System.out.println("How many properties do you want for this area");
                    int numOfProperties = scanner.nextInt();
                    String propertyName = "";

                    System.out.println("Enter the properties you want to add: ");
                    for (int i = 0; i <= numOfProperties; i++) {
                        add_property.addProperties(scanner.nextLine());
                    }

                    add_property.showProperties();

                    //add_property.addProperty(propertyName);

                    break;

                case 3:
                    // Access an area (Note: you start with 1)
                    add_location.showAreas();
                    System.out.println("Choose an area to view:");
                    add_location.displayArea(scanner.nextInt());
                    break;


                case 4:
                    //Delete an area (Note you start with 1)
                    System.out.println("Choose an area to delete: ");
                    add_location.removeArea(scanner.nextInt());
                    //remove_location.removeArea(scanner.nextInt());


                    // Views the areas except the one that's been removed
                    add_location.showAreas();

                    break;
            }

            // This is done to all the user to do extra features
            System.out.println("Do you want to continue?");

            scanner.nextLine();
            stop = scanner.nextInt();
        }



        scanner.close();

    }
}
