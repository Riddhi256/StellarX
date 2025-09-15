package StellarXProject;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PlanateryPositionAndDistance {

    static class Planet {
        String name;
        double orbitalPeriodDays;
        double orbitalRadiusKm;

        public Planet(String name, double orbitalPeriodDays, double orbitalRadiusKm) {
            this.name = name;
            this.orbitalPeriodDays = orbitalPeriodDays;
            this.orbitalRadiusKm = orbitalRadiusKm;
        }
    }

    static class Coordinates {
        double latitude;
        double longitude;

        public Coordinates(double latitude, double longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
        }
    }

    // Planet data
    private static Map<String, Planet> planets = new HashMap<>();
    static {
        planets.put("Earth", new Planet("Earth", 365.25, 149.6e6));
        planets.put("Mars", new Planet("Mars", 687, 227.9e6));
        planets.put("Venus", new Planet("Venus", 224.7, 108.2e6));
        planets.put("Mercury", new Planet("Mercury", 88, 57.9e6));
        planets.put("Jupiter", new Planet("Jupiter", 4331, 778.5e6));
    }

    // Predefined place coordinates (sample database)
    private static Map<String, Coordinates> places = new HashMap<>();
    static {
        places.put("Pune", new Coordinates(18.5204, 73.8567));
        places.put("Delhi", new Coordinates(28.7041, 77.1025));
        places.put("Mumbai", new Coordinates(19.0760, 72.8777));
        places.put("Bengaluru", new Coordinates(12.9716, 77.5946));
        places.put("Chennai", new Coordinates(13.0827, 80.2707));
    }

    public static double calculatePlanetPosition(Planet planet, LocalDate referenceDate, LocalDate targetDate) {
        long daysElapsed = ChronoUnit.DAYS.between(referenceDate, targetDate);
        double fractionOfOrbit = (daysElapsed % planet.orbitalPeriodDays) / planet.orbitalPeriodDays;
        return fractionOfOrbit * 360.0;
    }

    public static double calculateEarthDistance(Coordinates c1, Coordinates c2) {
        double R = 6371.0; // km
        double lat1 = Math.toRadians(c1.latitude);
        double lon1 = Math.toRadians(c1.longitude);
        double lat2 = Math.toRadians(c2.latitude);
        double lon2 = Math.toRadians(c2.longitude);

        double deltaLat = lat2 - lat1;
        double deltaLon = lon2 - lon1;

        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2) +
                Math.cos(lat1) * Math.cos(lat2) *
                        Math.sin(deltaLon / 2) * Math.sin(deltaLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

    public static double calculatePlanetDistance(Planet p1, Planet p2, double pos1, double pos2) {
        double angularDiff = Math.abs(pos1 - pos2);
        double rad = Math.toRadians(angularDiff);
        return Math.sqrt(Math.pow(p1.orbitalRadiusKm, 2) +
                Math.pow(p2.orbitalRadiusKm, 2) -
                2 * p1.orbitalRadiusKm * p2.orbitalRadiusKm * Math.cos(rad));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate referenceDate = LocalDate.of(2000, 1, 1);

        // Step 1: Planetary positions
        System.out.print("Enter date (yyyy-MM-dd) to check planetary positions: ");
        String dateInput = sc.nextLine();
        LocalDate targetDate = LocalDate.parse(dateInput, formatter);

        System.out.println("\nPlanetary Positions on " + targetDate + ":");
        Map<String, Double> positions = new HashMap<>();
        for (String planetName : planets.keySet()) {
            Planet planet = planets.get(planetName);
            double position = calculatePlanetPosition(planet, referenceDate, targetDate);
            positions.put(planetName, position);
            System.out.printf("%-8s: %.2f°\n", planetName, position);
        }

        // Step 2: Distance between places by name
        System.out.print("\nEnter first place name: ");
        String place1 = sc.nextLine();
        System.out.print("Enter second place name: ");
        String place2 = sc.nextLine();

        if (places.containsKey(place1) && places.containsKey(place2)) {
            double earthDistance = calculateEarthDistance(places.get(place1), places.get(place2));
            System.out.printf("Distance between %s and %s: %.2f km\n", place1, place2, earthDistance);
        } else {
            System.out.println("One or both place names not found in database.");
        }

        // Step 3: Distance between planets
        System.out.print("\nEnter first planet name: ");
        String planet1Name = sc.nextLine();
        System.out.print("Enter second planet name: ");
        String planet2Name = sc.nextLine();

        if (planets.containsKey(planet1Name) && planets.containsKey(planet2Name)) {
            double pos1 = positions.get(planet1Name);
            double pos2 = positions.get(planet2Name);
            double planetDistance = calculatePlanetDistance(planets.get(planet1Name), planets.get(planet2Name), pos1, pos2);
            System.out.printf("Approximate distance between %s and %s on %s: %.2f km\n",
                    planet1Name, planet2Name, targetDate, planetDistance);
        } else {
            System.out.println("Invalid planet name entered.");
        }

        sc.close();
    }
}
