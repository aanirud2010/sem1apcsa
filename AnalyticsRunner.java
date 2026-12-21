public class AnalyticsRunner {
    public static void main(String[] args) {
        GameAnalyzer analyzer = new GameAnalyzer();


        System.out.println("=== TEST 1: Second Highest Selling Game ===");
        System.out.println("Expected: Grand Theft Auto V ($195.0M)");
        System.out.println("Actual:   " + analyzer.getSecondHighestSales());


        System.out.println("\n=== TEST 2: Genre Keyword Count ('rpg') ===");
        System.out.println("Expected: 5 | Actual: " + analyzer.countByGenreKeyword("rpg"));


        System.out.println("\n=== TEST 3: Average Critic Score (2010s: 2010-2019) ===");
        // 2010s games: GTA V (97), Minecraft (93), BotW (97), RDR2 (97), Smash (93),
        // Witcher 3 (92), Skyrim (94), CoD MW (80), GoW (94), Portal 2 (95), Odyssey (97) -> avg = 93.545...
        System.out.println("Expected: ~93.55 | Actual: " + analyzer.getAverageScoreByDecade(2010));
        System.out.println("Expected (1970s empty): 0.0 | Actual: " + analyzer.getAverageScoreByDecade(1970));


        System.out.println("\n=== TEST 4: Filter Blockbusters (>= $50M sales & >= 95.0 score) ===");
        Game[] hits = analyzer.filterBlockbusters(50.0, 95.0);
        for (int i = 0; i < hits.length; i++) {
            System.out.println(" - " + hits[i]);
        }


        System.out.println("\n=== TEST 5: Most Consistent Publisher ===");
        System.out.println("Expected: Rockstar Games (97.0 avg) | Actual: " + analyzer.findMostConsistentPublisher());


        System.out.println("\n=== TEST 6 (Team Choice): Best-Selling Genre (Total Sales) ===");
        // Action-Adventure games: GTA V ($195.00M), BotW ($31.85M), RDR2 ($61.00M), GoW ($23.00M)
        // -> total = $310.85M, which beats Sandbox (Minecraft, $300.00M)
        String bestGenre = analyzer.findBestSellingGenre();
        System.out.println("Expected: Action-Adventure ($310.85M) | Actual: " + bestGenre
            + " ($" + String.format("%.2f", analyzer.getTotalSalesForGenre(bestGenre)) + "M)");
    }
}