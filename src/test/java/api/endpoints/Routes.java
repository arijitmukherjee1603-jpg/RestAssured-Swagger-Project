package api.endpoints;

public class Routes {
	
// Base URL of the PET Store.
public static String baseURL = "https://petstore.swagger.io/v2";

// HTTPs Methods of USER Module URLs.
public static String postURL = baseURL+"/user";
public static String getURL = baseURL+"/user/{username}"; 
public static String updateURL = baseURL+"/user/{username}";
public static String deleteURL = baseURL+"/user/{username}"; 

}
