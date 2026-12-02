import java.util.*;

// Learning how to create object oriented programming
// This code was adapted from YouTube channel Bro Code 05/12/2024
// Accessed 27/10/2026
// Link: https://www.youtube.com/watch?v=ZjHJrmYknrk&list=PLZPZq0r_RZOOj_NOZYq_R2PECIMglLemc&index=21
// Code was used as reference for OOP.

public class Remove_Location extends Add_Location {



    private int removeArea;

    public Remove_Location(int removeArea) {
        this.removeArea = removeArea;
    }



    public void removeArea(int removeArea) {
        Scanner scanner = new Scanner(System.in);

        //removeArea = scanner.nextInt();
        areas.remove(removeArea);
    }




/*
    class Area {

        public void addArea(String areaName){
            areas.add(new Add_Location.Area(areaName));
        }
        // end of first part of code continued in the show area function

        public void removeArea(int removeArea){
            areas.remove(removeArea);
        }
    }
*/
    /*
    // Continued attempt for inheritance.
    private int removeArea;

    RemoveArea(String areaName, int addArea, int removeArea){
        super(areaName, addArea);

        this.removeArea = removeArea;
    }

    public int getRemoveArea() {
        return removeArea;
    }
    */


        /*
        private int remove_area;


        public Area(int remove_area) {
            this.remove_area = remove_area;
        }

//        public void viewAreas(){
//            System.out.println(areaName);
//        }

    }
*/




}
