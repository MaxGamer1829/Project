import java.util.*;

// Use inheritance with the display function in the Add_location window.

public class Add_Property extends Add_Location{


    class Properties{


        private String propertyName;



        /*
        public int getAddProperty() {
            return addProperty;
        }
         */



        public Properties(String propertyName){
            this.propertyName = propertyName;
        }

        public void viewProperties(){
            System.out.println(propertyName);
        }


        /*
    String propertyName;
    int addProperty;
    // This was my attempt to add in the inheritance.
    Property(String areaName, int addArea, int removeArea, int viewArea, String propertyName, int addProperty){
        super(areaName, addArea, removeArea, viewArea);
        this.propertyName =  propertyName;
        this.addProperty = addProperty;
    }


    public ArrayList<Area> areas = new ArrayList<Area>();

    public void addArea(String areaName){
        areas.add(new Area(areaName));
    }*/
    }

    // This ArrayList is for the properties
    public ArrayList<Properties> properties = new ArrayList<Properties>();

    public void addProperties(String propertyName){
        areas.add(new Area(propertyName));
    }

    public void showProperties(){
        for(Properties property : properties){
            property.viewProperties();
        }
    }

/*

Code taken to figure out how to make an array list using composition.
This code was adapted from geeksforgeeks by Sanket Bhalerao 25 May 2026
accessed: 12/11/2026
Link: https://www.geeksforgeeks.org/java/composition-in-java/

[[Code here]]
*/
    /*
    private class Property {
        private String propertyName;

        public Property(String propertyName) {
            this.propertyName = propertyName;
        }

        public void viewProperties() {
            System.out.println(propertyName);
        }
    }

    // This was done using cohesion
    public List<Property> properties =  new ArrayList<Property>();

    public void addProperty(String propertyName){
        Scanner scanner=new Scanner(System.in);
        int numOfProperties;

        System.out.println("Enter number of properties:");
        numOfProperties=scanner.nextInt();

        for(int i=0;i<numOfProperties;i++){
            propertyName=scanner.nextLine();
        }


        //propertyName=scanner.nextLine();
        properties.add(new Property(propertyName));
    }

    public void showProperties(){
        for (Property property : properties){
            property.viewProperties();
        }
    }
    */

/*
    // This here is to allow for a list of properties.
    ArrayList<String> properties = new ArrayList<>();

    public void addProperty(String propertyName){
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many properties are there?");
        int numOfProperties = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numOfProperties; i++) {
            propertyName = scanner.nextLine();
            properties.add(propertyName);
        }

        System.out.println(properties);
    }
    // end of referenced code.
*/
}
