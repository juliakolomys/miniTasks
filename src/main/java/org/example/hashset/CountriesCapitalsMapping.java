package org.example.hashset;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class CountriesCapitalsMapping {

    public static void main(String[] args) {
//TODO
// Create a HashMap to store the mappings of country names to their capitals.

        HashMap<String, String> countryCapitals = new HashMap<>();

        countryCapitals.put("Ukraine", "Kyiv");
        countryCapitals.put("France", "Paris");
        countryCapitals.put("Japan", "Tokyo");
        countryCapitals.put("Germany", "Berlin");
        countryCapitals.put("Spain", "Madrid");

       // System.out.println(countryCapitals);

        ArrayList<String> countries = new ArrayList<>();
        countries.add("Ukraine");
        countries.add("France");
        countries.add("Japan");
        countries.add("Germany");
        countries.add("Spain");

        for(String country : countries){
            System.out.println("The capital of " + country + " is " + countryCapitals.get(country));
        }

    }
}
