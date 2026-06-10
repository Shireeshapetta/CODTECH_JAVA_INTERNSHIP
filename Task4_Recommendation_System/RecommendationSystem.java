import java.util.*;

public class RecommendationSystem {

    public static void main(String[] args) {

        Map<String, List<String>> userPreferences = new HashMap<>();

        userPreferences.put("Alice",
                Arrays.asList("Laptop", "Smartphone", "Headphones"));

        userPreferences.put("Bob",
                Arrays.asList("Laptop", "Smartphone"));

        userPreferences.put("Charlie",
                Arrays.asList("Laptop", "Camera"));

        String targetUser = "Bob";

        System.out.println("Recommendations for " + targetUser + ":");

        Set<String> recommendations =
                getRecommendations(targetUser, userPreferences);

        for (String item : recommendations) {
            System.out.println("- " + item);
        }
    }

    public static Set<String> getRecommendations(
            String targetUser,
            Map<String, List<String>> userPreferences) {

        Set<String> recommendedItems = new HashSet<>();

        List<String> targetItems = userPreferences.get(targetUser);

        for (Map.Entry<String, List<String>> entry :
                userPreferences.entrySet()) {

            if (!entry.getKey().equals(targetUser)) {

                List<String> otherItems = entry.getValue();

                for (String item : otherItems) {

                    if (!targetItems.contains(item)) {
                        recommendedItems.add(item);
                    }
                }
            }
        }

        return recommendedItems;
    }
}