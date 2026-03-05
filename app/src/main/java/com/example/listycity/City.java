package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {

    /**
     * The name of the city
     */
    private String city;

    /**
     * The province where the city is located
     */
    private String province;

    /**
     * Constructor that creates a City object
     * @param city The name of the city
     * @param province The name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the name of the province
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compares two city objects based on the city name
     * @param o the other city object
     * @return negative, zero, or positive depending on alphabetical order
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); //this.city refers to city name
    }

    /**
     * Checks equality between two City objects based on city name.
     * This is consistent with {@link #compareTo(Object)}, which also compares by city name.
     * Overriding equals() ensures that {@code ArrayList.contains()} used in
     * {@code CityList.hasCity()} and {@code CityList.delete()} works correctly
     * when comparing cities by value rather than object reference.
     * @param o the object to compare with
     * @return {@code true} if both cities have the same name, {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City other = (City) o;
        return Objects.equals(this.city, other.getCityName());
    }

    /**
     * Returns a hash code for this City based on city name.
     * Must be overridden together with {@link #equals(Object)} so that
     * objects that are equal have the same hash code, as required by Java's contract.
     * @return hash code derived from the city name
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.city);
    }
}