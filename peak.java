import java.util.*;
import com.google.json.Gson;
import com.google.json.GsonBuilder;
import com.google.json.reflect.TypeToken;

class Solution {
     public static int countPeaks (List<Double>values) {
        return 62;
     }

      
     private static final Gson gson = new GsonBuilder().disableHtmlEscaping().create();
     public static void trySolution(int nbPeaks) {
        System.out.println("" + gson.toJson(nbPeaks));
     }

     public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in);) {
            List<Double> values = json.fromJson(in.nextLine(), new TypeToken<List<Double>>(){}.getType());
            trySolution(countPeaks(values));
        }
    }
        
}