import java.util.*;

class Weather {
    String city;
    double temperature;
    int humidity;
    double wind;
    String condition;

    Weather(String city, double temperature, int humidity, double wind, String condition) {
        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
        this.wind = wind;
        this.condition = condition;
    }

    void display() {
        System.out.println("City: " + city);
        System.out.println("Temperature: " + temperature + " °C");
        System.out.println("Humidity: " + humidity + " %");
        System.out.println("Wind Speed: " + wind + " km/h");
        System.out.println("Condition: " + condition);
        System.out.println("-----------------------------");
    }
}

public class WeatherDashboardDSA{

    static ArrayList<Weather> weatherList = new ArrayList<>();

    public static void main(String[] args) {

        // Sample weather data (like API data)
       // India Cities
weatherList.add(new Weather("Hyderabad", 32, 65, 12, "Sunny"));
weatherList.add(new Weather("Delhi", 28, 60, 8, "Cloudy"));
weatherList.add(new Weather("Mumbai", 30, 75, 15, "Rainy"));
weatherList.add(new Weather("Chennai", 34, 70, 10, "Hot"));
weatherList.add(new Weather("Bangalore", 26, 55, 7, "Pleasant"));
weatherList.add(new Weather("Kolkata", 31, 72, 9, "Humid"));
weatherList.add(new Weather("Pune", 29, 60, 11, "Clear"));
weatherList.add(new Weather("Ahmedabad", 35, 40, 14, "Hot"));
weatherList.add(new Weather("Jaipur", 33, 45, 13, "Dry"));
weatherList.add(new Weather("Lucknow", 30, 58, 10, "Cloudy"));
weatherList.add(new Weather("Visakhapatnam", 31, 68, 12, "Windy"));
weatherList.add(new Weather("Coimbatore", 27, 64, 8, "Pleasant"));
weatherList.add(new Weather("Kochi", 29, 80, 15, "Rainy"));
weatherList.add(new Weather("Bhopal", 30, 55, 10, "Clear"));
weatherList.add(new Weather("Chandigarh", 27, 50, 7, "Cool"));

// World Cities
weatherList.add(new Weather("New York", 20, 50, 12, "Cloudy"));
weatherList.add(new Weather("London", 18, 70, 10, "Rainy"));
weatherList.add(new Weather("Paris", 21, 60, 8, "Clear"));
weatherList.add(new Weather("Tokyo", 24, 65, 11, "Humid"));
weatherList.add(new Weather("Beijing", 23, 55, 9, "Sunny"));
weatherList.add(new Weather("Dubai", 40, 30, 14, "Hot"));
weatherList.add(new Weather("Singapore", 30, 85, 6, "Rainy"));
weatherList.add(new Weather("Sydney", 22, 58, 13, "Windy"));
weatherList.add(new Weather("Toronto", 17, 62, 10, "Cloudy"));
weatherList.add(new Weather("Berlin", 19, 55, 9, "Cool"));
weatherList.add(new Weather("Moscow", 10, 65, 8, "Snowy"));
weatherList.add(new Weather("Cape Town", 23, 60, 11, "Clear"));
weatherList.add(new Weather("Rio de Janeiro", 28, 78, 12, "Humid"));
weatherList.add(new Weather("Bangkok", 33, 80, 7, "Hot"));
weatherList.add(new Weather("Seoul", 21, 58, 9, "Cloudy"));
// More Indian Cities
weatherList.add(new Weather("Amritsar", 29, 52, 9, "Clear"));
weatherList.add(new Weather("Patna", 31, 66, 10, "Humid"));
weatherList.add(new Weather("Ranchi", 28, 64, 8, "Cloudy"));
weatherList.add(new Weather("Raipur", 32, 58, 11, "Sunny"));
weatherList.add(new Weather("Nagpur", 34, 48, 12, "Hot"));
weatherList.add(new Weather("Indore", 30, 54, 9, "Clear"));
weatherList.add(new Weather("Udaipur", 31, 50, 10, "Dry"));
weatherList.add(new Weather("Surat", 33, 70, 13, "Humid"));
weatherList.add(new Weather("Vadodara", 32, 65, 12, "Sunny"));
weatherList.add(new Weather("Mysuru", 27, 60, 7, "Pleasant"));
weatherList.add(new Weather("Madurai", 33, 68, 9, "Hot"));
weatherList.add(new Weather("Tirupati", 31, 63, 10, "Warm"));
weatherList.add(new Weather("Warangal", 32, 60, 11, "Sunny"));
weatherList.add(new Weather("Vijayawada", 34, 72, 12, "Humid"));
weatherList.add(new Weather("Guwahati", 29, 75, 8, "Rainy"));


// More World Cities
weatherList.add(new Weather("Los Angeles", 25, 55, 10, "Sunny"));
weatherList.add(new Weather("Chicago", 18, 60, 14, "Windy"));
weatherList.add(new Weather("San Francisco", 19, 70, 12, "Foggy"));
weatherList.add(new Weather("Madrid", 27, 45, 8, "Clear"));
weatherList.add(new Weather("Rome", 26, 50, 9, "Sunny"));
weatherList.add(new Weather("Athens", 28, 48, 11, "Warm"));
weatherList.add(new Weather("Istanbul", 24, 65, 10, "Cloudy"));
weatherList.add(new Weather("Tehran", 30, 40, 9, "Dry"));
weatherList.add(new Weather("Karachi", 33, 68, 13, "Humid"));
weatherList.add(new Weather("Kuala Lumpur", 31, 82, 7, "Rainy"));
weatherList.add(new Weather("Jakarta", 32, 85, 6, "Rainy"));
weatherList.add(new Weather("Manila", 30, 83, 8, "Stormy"));
weatherList.add(new Weather("Hanoi", 29, 78, 9, "Cloudy"));
weatherList.add(new Weather("Auckland", 20, 65, 11, "Windy"));
weatherList.add(new Weather("Wellington", 18, 70, 14, "Windy"));
// More Indian Cities
weatherList.add(new Weather("Agra", 33, 52, 9, "Sunny"));
weatherList.add(new Weather("Kanpur", 32, 55, 10, "Warm"));
weatherList.add(new Weather("Varanasi", 31, 60, 8, "Humid"));
weatherList.add(new Weather("Allahabad", 30, 58, 9, "Clear"));
weatherList.add(new Weather("Dehradun", 26, 65, 7, "Cloudy"));
weatherList.add(new Weather("Shimla", 18, 70, 6, "Cool"));
weatherList.add(new Weather("Srinagar", 16, 72, 5, "Cold"));
weatherList.add(new Weather("Jammu", 28, 60, 8, "Warm"));
weatherList.add(new Weather("Jodhpur", 36, 35, 12, "Hot"));
weatherList.add(new Weather("Aligarh", 32, 54, 9, "Sunny"));
weatherList.add(new Weather("Meerut", 31, 56, 8, "Clear"));
weatherList.add(new Weather("Bareilly", 30, 57, 8, "Warm"));
weatherList.add(new Weather("Moradabad", 31, 59, 7, "Humid"));
weatherList.add(new Weather("Salem", 32, 66, 9, "Hot"));
weatherList.add(new Weather("Erode", 31, 64, 8, "Warm"));
weatherList.add(new Weather("Trichy", 33, 70, 9, "Sunny"));
weatherList.add(new Weather("Thoothukudi", 34, 72, 11, "Humid"));
weatherList.add(new Weather("Nellore", 32, 68, 10, "Warm"));
weatherList.add(new Weather("Rajahmundry", 33, 70, 9, "Humid"));
weatherList.add(new Weather("Kakinada", 32, 71, 10, "Windy"));


// More World Cities
weatherList.add(new Weather("Washington", 22, 58, 10, "Cloudy"));
weatherList.add(new Weather("Boston", 19, 63, 12, "Cool"));
weatherList.add(new Weather("Seattle", 17, 72, 9, "Rainy"));
weatherList.add(new Weather("Miami", 29, 80, 11, "Humid"));
weatherList.add(new Weather("Mexico City", 24, 55, 8, "Pleasant"));
weatherList.add(new Weather("Lima", 21, 70, 7, "Cloudy"));
weatherList.add(new Weather("Buenos Aires", 23, 60, 9, "Windy"));
weatherList.add(new Weather("Santiago", 22, 58, 10, "Clear"));
weatherList.add(new Weather("Lisbon", 25, 52, 9, "Sunny"));
weatherList.add(new Weather("Vienna", 20, 57, 8, "Cool"));
weatherList.add(new Weather("Prague", 19, 59, 7, "Cloudy"));
weatherList.add(new Weather("Budapest", 21, 56, 8, "Clear"));
weatherList.add(new Weather("Warsaw", 18, 60, 9, "Cool"));
weatherList.add(new Weather("Zurich", 17, 65, 7, "Cold"));
weatherList.add(new Weather("Stockholm", 15, 70, 8, "Cold"));
weatherList.add(new Weather("Oslo", 14, 72, 7, "Snowy"));
weatherList.add(new Weather("Helsinki", 13, 75, 6, "Snowy"));
weatherList.add(new Weather("Copenhagen", 16, 68, 9, "Windy"));
weatherList.add(new Weather("Doha", 38, 35, 12, "Hot"));
weatherList.add(new Weather("Riyadh", 40, 30, 14, "Very Hot"));
// More Indian Cities
weatherList.add(new Weather("Guntur", 33, 69, 10, "Humid"));
weatherList.add(new Weather("Kurnool", 34, 60, 11, "Hot"));
weatherList.add(new Weather("Kadapa", 33, 58, 9, "Sunny"));
weatherList.add(new Weather("Anantapur", 35, 50, 12, "Dry"));
weatherList.add(new Weather("Nizamabad", 32, 62, 10, "Warm"));
weatherList.add(new Weather("Karimnagar", 31, 64, 9, "Cloudy"));
weatherList.add(new Weather("Khammam", 32, 67, 10, "Humid"));
weatherList.add(new Weather("Mahbubnagar", 33, 60, 11, "Sunny"));
weatherList.add(new Weather("Nalgonda", 32, 61, 10, "Warm"));
weatherList.add(new Weather("Adilabad", 30, 65, 8, "Cloudy"));
weatherList.add(new Weather("Bidar", 29, 63, 7, "Pleasant"));
weatherList.add(new Weather("Belgaum", 27, 68, 9, "Rainy"));
weatherList.add(new Weather("Hubli", 28, 66, 8, "Cloudy"));
weatherList.add(new Weather("Davangere", 29, 64, 7, "Pleasant"));
weatherList.add(new Weather("Udupi", 30, 75, 10, "Rainy"));
weatherList.add(new Weather("Mangalore", 31, 80, 11, "Rainy"));
weatherList.add(new Weather("Panaji", 29, 78, 9, "Humid"));
weatherList.add(new Weather("Shillong", 24, 85, 6, "Rainy"));
weatherList.add(new Weather("Imphal", 26, 82, 7, "Rainy"));
weatherList.add(new Weather("Aizawl", 25, 80, 6, "Cloudy"));


// More World Cities
weatherList.add(new Weather("Las Vegas", 37, 25, 13, "Hot"));
weatherList.add(new Weather("San Diego", 24, 58, 10, "Sunny"));
weatherList.add(new Weather("Houston", 30, 72, 12, "Humid"));
weatherList.add(new Weather("Dallas", 31, 60, 11, "Warm"));
weatherList.add(new Weather("Atlanta", 27, 65, 9, "Cloudy"));
weatherList.add(new Weather("Montreal", 16, 64, 10, "Cool"));
weatherList.add(new Weather("Vancouver", 17, 70, 9, "Rainy"));
weatherList.add(new Weather("Reykjavik", 10, 80, 14, "Cold"));
weatherList.add(new Weather("Dublin", 15, 75, 11, "Rainy"));
weatherList.add(new Weather("Brussels", 18, 65, 9, "Cloudy"));
weatherList.add(new Weather("Amsterdam", 19, 68, 10, "Windy"));
weatherList.add(new Weather("Munich", 20, 60, 8, "Cool"));
weatherList.add(new Weather("Hamburg", 17, 70, 11, "Windy"));
weatherList.add(new Weather("Milan", 24, 55, 9, "Sunny"));
weatherList.add(new Weather("Barcelona", 26, 58, 10, "Sunny"));
weatherList.add(new Weather("Athens", 29, 50, 11, "Hot"));
weatherList.add(new Weather("Cairo", 39, 20, 12, "Very Hot"));
weatherList.add(new Weather("Nairobi", 23, 60, 8, "Pleasant"));
weatherList.add(new Weather("Johannesburg", 22, 55, 9, "Clear"));
weatherList.add(new Weather("Casablanca", 24, 65, 8, "Windy"));
Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n===== SMART WEATHER DASHBOARD =====");
            System.out.println("1. Show All Cities");
            System.out.println("2. Search City Weather");
            System.out.println("3. Show 7 Day Forecast");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    showAllCities();
                    break;

                case 2:
                    System.out.print("Enter city name: ");
                    String city = sc.nextLine();
                    searchCity(city);
                    break;

                case 3:
                    forecast();
                    break;

                case 4:
                    System.out.println("Exiting Dashboard...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // Display all cities
    static void showAllCities(){
        for(Weather w : weatherList){
            w.display();
        }
    }

    // Linear Search (DSA concept)
    static void searchCity(String city){
        boolean found = false;

        for(Weather w : weatherList){
            if(w.city.equalsIgnoreCase(city)){
                System.out.println("\nWeather Found:");
                w.display();
                found = true;
                break;
            }
        }

        if(!found){
            System.out.println("City not found!");
        }
    }

    // 7 day forecast using array
    static void forecast(){

        int[] minTemp = {24,25,23,22,24,25,23};
        int[] maxTemp = {32,33,31,30,32,34,31};

        System.out.println("\n7 Day Forecast:");

        for(int i=0;i<7;i++){
            System.out.println("Day "+(i+1)+" : "+minTemp[i]+"°C - "+maxTemp[i]+"°C");
        }
    }
}