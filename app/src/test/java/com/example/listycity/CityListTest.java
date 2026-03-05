package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    /**
     * Creates a CityList containing one mock city
     */
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    /**
     * Creates a mock City object
     */
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    /**
     * Test adding cities to the CityList
     */
    @Test
    void testAdd() {

        CityList cityList = mockCityList();

        // initially one city exists
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        // now there should be two cities
        assertEquals(2, cityList.getCities().size());

        // check if the new city exists in the list
        assertTrue(cityList.getCities().contains(city));
    }

    /**
     * Test that adding a duplicate city throws an exception
     */
    @Test
    void testAddException() {

        CityList cityList = mockCityList();

        City city = new City("Yellowknife", "Northwest Territories");

        cityList.add(city);

        // check if exception is thrown when adding duplicate
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    /**
     * Test if cities are returned in sorted order
     */
    @Test
    void testGetCities() {

        CityList cityList = mockCityList();

        // first city should be the mock city
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        // add a city that comes alphabetically before Edmonton
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        // after sorting, Charlottetown should come first
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));

        // Edmonton should now be second
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    /**
     * Test that hasCity returns true for a city that exists in the list,
     * and false for a city that does not.
     * Because City overrides equals() and hashCode() based on city name,
     * two City objects with the same name are considered equal even if they
     * are different object instances.
     */
    @Test
    void testHasCity() {

        CityList cityList = mockCityList();

        City addedCity = new City("Vancouver", "British Columbia");
        cityList.add(addedCity);

        // same instance — should be found
        assertTrue(cityList.hasCity(addedCity));

        // different instance but same city name — should also be found
        // because equals() is overridden to compare by city name
        assertTrue(cityList.hasCity(new City("Vancouver", "British Columbia")));

        // city never added — should not be found
        assertFalse(cityList.hasCity(new City("Halifax", "Nova Scotia")));
    }

    /**
     * Test that delete successfully removes a city from the list
     */
    @Test
    void testDelete() {

        CityList cityList = mockCityList();

        City city = new City("Winnipeg", "Manitoba");
        cityList.add(city);

        // confirm city is present before deletion
        assertTrue(cityList.hasCity(city));

        cityList.delete(city);

        // city should no longer be in the list
        assertFalse(cityList.hasCity(city));
    }

    /**
     * Test that delete throws an exception when trying to remove a city not in the list
     */
    @Test
    void testDeleteException() {

        CityList cityList = mockCityList();

        City city = new City("Victoria", "British Columbia");

        // city was never added, so delete should throw
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    /**
     * Test that countCities returns the correct number of cities in the list
     */
    @Test
    void testCountCities() {

        CityList cityList = mockCityList();

        // starts with one city (the mock city)
        assertEquals(1, cityList.countCities());

        City city1 = new City("Calgary", "Alberta");
        City city2 = new City("Ottawa", "Ontario");

        cityList.add(city1);
        assertEquals(2, cityList.countCities());

        cityList.add(city2);
        assertEquals(3, cityList.countCities());

        // after deleting one, count should decrease
        cityList.delete(city1);
        assertEquals(2, cityList.countCities());
    }
}