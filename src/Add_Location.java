import java.util.*;
import java.util.ArrayList;
import java.util.Scanner;
/*
Code taken to figure out how to make an array list using composition.
This code was adapted from geeksforgeeks by Sanket Bhalerao 25 May 2026
accessed: 12/11/2026
Link: https://www.geeksforgeeks.org/java/composition-in-java/

[[Code here]]
*/
public class Add_Location{
    /*
    // This was my attempt at adding getters and setters to the code.
        private String areaName;
    private int addArea;


    Area (String areaName, int addArea){
        this.areaName = areaName;
        this.addArea = addArea;


    }

    public String getAreaName() {
        return areaName;
    }

    public int getAddArea() {
        return addArea;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public void setAddArea(int addArea) {
        this.addArea = addArea;
    }
     */

    class Area {

        private String areaName;


        public Area(String areaName) {
            this.areaName = areaName;
        }

        public void viewAreas(){
            System.out.println(areaName);
        }

    }

    /* // This here is another attempt using getters and setters

    public int getAddArea() {
        return addArea;
    }


    public String getAddArea() {
        return areaName;
    }

    public int getAddArea() {
        return addArea;
    }


    public String getRemoveArea() {
        return removeArea;
    }

    public int getViewArea() {
        return viewArea;
    }
     */


    public List<Area> areas = new ArrayList<Area>();

    public void addArea(String areaName){
        areas.add(new Area(areaName));
    }
    // end of first part of code continued in the show area function

    public void removeArea(int removeArea){
        areas.remove(removeArea);
    }


    public void displayArea(int displayArea){
        areas.get(displayArea).viewAreas();
    }


    // rest of code starts here
    public void showAreas(){
        for (Area area : areas){
            area.viewAreas();
        }
    }
    // end of referenced code.
}
