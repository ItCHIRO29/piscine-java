import java.util.*;

public class WeddingComplex {

    public static Map<String, String> createBestCouple(Map<String, List<String>> first, Map<String, List<String>> second) {
        Map<String, String> matches = new HashMap<>();         
        Map<String, String> reverseMatches = new HashMap<>();  

        
        Map<String, Map<String, Integer>> secondRankings = new HashMap<>();
        for (String person : second.keySet()) {
            List<String> preferences = second.get(person);
            Map<String, Integer> ranking = new HashMap<>();
            for (int i = 0; i < preferences.size(); i++) {
                ranking.put(preferences.get(i), i); 
            }
            secondRankings.put(person, ranking);
        }

        
        Map<String, Integer> proposalIndex = new HashMap<>();
        for (String person : first.keySet()) {
            proposalIndex.put(person, 0);
        }

        
        Queue<String> freePeople = new LinkedList<>(first.keySet());

        System.out.println(" - matches : " + freePeople.toString());
        System.out.println(" - rev matches : " + freePeople.toString());
        System.out.println(" - second Rankings : " + secondRankings.toString());
        System.out.println(" - proposal Index : " + proposalIndex.toString());
        System.out.println(" - free people : " + freePeople.toString());

        while (!freePeople.isEmpty()) {
            String proposer = freePeople.poll();
            System.out.println(" - Proposer : " + proposer);
            
            List<String> preferences = first.get(proposer);
            int index = proposalIndex.get(proposer);
            String candidate = preferences.get(index);

            proposalIndex.put(proposer, index + 1); 

            if (!reverseMatches.containsKey(candidate)) {
                
                matches.put(proposer, candidate);
                reverseMatches.put(candidate, proposer);
            } else {
                
                String currentPartner = reverseMatches.get(candidate);
                int currentRank = secondRankings.get(candidate).get(currentPartner);
                int newRank = secondRankings.get(candidate).get(proposer);

                if (newRank < currentRank) {
                    
                    matches.put(proposer, candidate);
                    reverseMatches.put(candidate, proposer);
                    matches.remove(currentPartner);
                    freePeople.add(currentPartner); 
                } else {
                    
                    freePeople.add(proposer);
                }
            }
        }
        System.out.println("--------------------------------");
        System.out.println(" - second Rankings 1: " + secondRankings.toString());
        System.out.println(" - proposal Index 1: " + proposalIndex.toString());
        System.out.println(" - free people 1: " + freePeople.toString());
        System.out.println(" - matches 1: " + freePeople.toString());
        System.out.println(" - rev matches 1: " + freePeople.toString());

        return matches;
    }
    public static void main(String[] args) {
        System.out.println(WeddingComplex.createBestCouple(
                Map.of("Naruto", List.of("Sakura", "Hinata"), "Sasuke", List.of("Sakura", "Hinata")),
                Map.of("Sakura", List.of("Sasuke", "Naruto"), "Hinata", List.of("Naruto", "Sasuke"))
        ));
    }
}