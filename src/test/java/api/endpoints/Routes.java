package api.endpoints;

public class Routes {
	
// Base URL of the PET Store.
public static String baseURL = "https://petstore.swagger.io/v2";

// HTTPs Methods of USER Module URLs.
public static String postURL = baseURL+"/user";
public static String getURL = baseURL+"/user/{username}"; 
public static String updateURL = baseURL+"/user/{username}";
public static String deleteURL = baseURL+"/user/{username}"; 




//PET Module URLs
public static String postPetURL = baseURL + "/pet";

public static String getPetURL = baseURL + "/pet/{petId}";

public static String updatePetURL = baseURL + "/pet";

public static String deletePetURL = baseURL + "/pet/{petId}";

public static String findPetByStatusURL = baseURL + "/pet/findByStatus";

public static String uploadPetImageURL = baseURL + "/pet/{petId}/uploadImage";

public static String updatePetWithFormURL = baseURL + "/pet/{petId}";



}
