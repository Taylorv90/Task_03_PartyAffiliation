import java.util.Scanner;

public class Task_03_PartyAffiliation {


    public static void main(String[] args)
    {
        String party = "";
        Scanner in = new Scanner(System.in);

        System.out.println("Choose your party affiliation: (D) Democrat, (R) Republican , or (I) Independent: ");
        party = in.nextLine().toUpperCase(); // D R I or something else

        if(party.equals("D"))
        {
            System.out.println("You chose a Democrat Donkey.");
        }
        else if (party.equals("R"))
        {
            System.out.println("You chose a Republican Elephant.");
        }
        else if (party.equals("I"))
        {
            System.out.println("You chose an Independent Person.");
        }
        else
        {
            System.out.println("You did not choose a valid option.");
        }
    }













}