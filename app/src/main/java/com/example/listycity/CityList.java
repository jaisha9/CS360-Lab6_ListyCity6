package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps track of a list of city objects
 */
public class CityList {

    /**
     * List that stores city objects
     */
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks whether a given city belongs in the list.
     * Two cities are considered equal if they are the same object reference.
     * To match by value (city name and province), override {@code equals()} and
     * {@code hashCode()} in the {@link City} class.
     * @param city The city to search for
     * @return {@code true} if the city exists in the list, {@code false} otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a given city from the list if it exists.
     * If the city is not present in the list, an {@link IllegalArgumentException} is thrown.
     * @param city The city to remove
     * @throws IllegalArgumentException if the city does not exist in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities currently in the list.
     * @return The count of cities in the list
     */
    public int countCities() {
        return cities.size();
    }
}