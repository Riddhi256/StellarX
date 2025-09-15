package StellarXProject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import org.json.JSONArray;
import org.json.JSONObject;

public class NewPlanetaryPositionAndDistance {

    // ------------------- DATA CLASSES -------------------
    static class Planet {
        String name;
        double orbitalPeriodDays;   // Orbital period around Sun
        double orbitalRadiusKm;     // Average distance from Sun
        double startingAngle;       // Position on Jan 1, 2000

        public Planet(String name, double orbitalPeriodDays, double orbitalRadiusKm, double startingAngle) {
            this.name = name;
            this.orbitalPeriodDays = orbitalPeriodDays;
            this.orbitalRadiusKm = orbitalRadiusKm;
            this.startingAngle = startingAngle;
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

    // ------------------- PLANET DATABASE -------------------
    private static Map<String, Planet> planets = new HashMap<>();
    static {
        planets.put("Mercury", new Planet("Mercury", 87.969, 57.9e6, 252.25));
        planets.put("Venus", new Planet("Venus", 224.701, 108.2e6, 181.98));
        planets.put("Earth", new Planet("Earth", 365.256, 149.6e6, 100.46));
        planets.put("Mars", new Planet("Mars", 686.980, 227.9e6, 355.45));
        planets.put("Jupiter", new Planet("Jupiter", 4332.589, 778.5e6, 34.40));
        planets.put("Saturn", new Planet("Saturn", 10759.22, 1.43e9, 50.08));
        planets.put("Uranus", new Planet("Uranus", 30685.4, 2.87e9, 314.20));
        planets.put("Neptune", new Planet("Neptune", 60189.0, 4.50e9, 304.22));
    }

    // ------------------- PLANET CALCULATIONS -------------------
    public static double calculatePlanetPosition(Planet planet, LocalDate referenceDate, LocalDate targetDate) {
        long daysElapsed = ChronoUnit.DAYS.between(referenceDate, targetDate);
        double fractionOfOrbit = (daysElapsed % planet.orbitalPeriodDays) / planet.orbitalPeriodDays;
        double angle = (planet.startingAngle + fractionOfOrbit * 360.0) % 360.0;
        if (angle < 0) angle += 360.0; // handle negative dates
        return angle;
    }

    public static double calculatePlanetDistance(Planet p1, Planet p2, double pos1, double pos2) {
        double angularDiff = Math.abs(pos1 - pos2);
        double rad = Math.toRadians(angularDiff);
        return Math.sqrt(Math.pow(p1.orbitalRadiusKm, 2) +
                Math.pow(p2.orbitalRadiusKm, 2) -
                2 * p1.orbitalRadiusKm * p2.orbitalRadiusKm * Math.cos(rad));
    }

    // ------------------- EARTH DISTANCE -------------------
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

    // ------------------- GEOCODING API -------------------
    public static Coordinates getCoordinatesFromCity(String city) throws Exception {
        String encodedCity = URLEncoder.encode(city, "UTF-8");
        String urlStr = "https://nominatim.openstreetmap.org/search?format=json&q=" + encodedCity;
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = in.readLine()) != null) {
            response.append(line);
        }
        in.close();

        JSONArray arr = new JSONArray(response.toString());
        if (arr.length() > 0) {
            JSONObject obj = arr.getJSONObject(0);
            double lat = Double.parseDouble(obj.getString("lat"));
            double lon = Double.parseDouble(obj.getString("lon"));
            return new Coordinates(lat, lon);
        }
        return null;
    }

    // ------------------- MAIN PROGRAM -------------------
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate referenceDate = LocalDate.of(2000, 1, 1);

        // 1) Planetary positions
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

        // 2) Earth city distance
        System.out.print("\nEnter first city: ");
        String city1 = sc.nextLine();
        System.out.print("Enter second city: ");
        String city2 = sc.nextLine();

        Coordinates coord1 = getCoordinatesFromCity(city1);
        Coordinates coord2 = getCoordinatesFromCity(city2);

        if (coord1 != null && coord2 != null) {
            double earthDistance = calculateEarthDistance(coord1, coord2);
            System.out.printf("Distance between %s and %s: %.2f km\n", city1, city2, earthDistance);
        } else {
            System.out.println("Could not find coordinates for one or both cities.");
        }

        // 3) Planet-to-planet distance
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
