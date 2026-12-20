public class GameAnalyzer {
    private Game[] games;

    /**
     * Builds the analyzer by turning the separate data lists in KaggleGameData
     * into one array of Game objects.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    public GameAnalyzer() {
        // Make the array the same size as the number of games in the data.
        games = new Game[KaggleGameData.TITLES.length];

        // Spot i in every list is the same game (TITLES[0] goes with SALES[0], etc.).
        // So for each i, we grab all 6 pieces of info and pack them into one Game.
        for (int i = 0; i < games.length; i++) {
            games[i] = new Game(
                KaggleGameData.TITLES[i],
                KaggleGameData.PUBLISHERS[i],
                KaggleGameData.GENRES[i],
                KaggleGameData.RELEASE_YEARS[i],
                KaggleGameData.GLOBAL_SALES_MILLIONS[i],
                KaggleGameData.CRITIC_SCORES[i]
            );
        }
    }

    /**
     * Returns the game with the SECOND highest sales.
     * Returns null if there are fewer than 2 games.
     *
     * @author Ashwin Ganapathi
     * @reviewer Anirud Adhikesaven
     */
    /*
     * BUG FIX #1
     * Symptom: The method did not return GTA V. When it found a new top seller,
     *   the old top seller just disappeared instead of moving down to 2nd place.
     * Root Cause: highest and secondHighest are references, which work like
     *   arrows pointing to Game objects. When the code pointed highest at the
     *   new game, nothing saved where it used to point. So the old #1 game was lost.
     * Fix: Before moving highest to the new game, copy it into secondHighest first
     *   (secondHighest = highest; then highest = g;). Like moving the gold medal
     *   winner to silver before giving gold to the new winner.
     *   Edge cases: empty spots (null) are skipped, and if there are fewer than
     *   2 games, it returns null instead of crashing.
     */
    public Game getSecondHighestSales() {
        Game highest = null;
        Game secondHighest = null;

        for (int i = 0; i < games.length; i++) {
            Game g = games[i];
            if (g != null) {
                // New #1? Old #1 drops to #2, and g becomes #1.
                if (highest == null || g.getGlobalSales() > highest.getGlobalSales()) {
                    secondHighest = highest;
                    highest = g;
                }
                // Not #1, but beats the current #2? Then g becomes #2.
                else if (secondHighest == null || g.getGlobalSales() > secondHighest.getGlobalSales()) {
                    secondHighest = g;
                }
            }
        }
        return secondHighest;
    }

    /**
     * Counts how many games have the keyword in their genre, ignoring capital letters.
     * Example: "rpg" should match "RPG" and "Action RPG".
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    /*
     * BUG FIX #2
     * Symptom: countByGenreKeyword("rpg") gave 0 instead of 5.
     * Root Cause: indexOf() cares about capital letters. To Java, lowercase 'r'
     *   and uppercase 'R' are totally different characters, so "rpg" was never
     *   found inside "RPG". Also, if a spot in the array was empty (null),
     *   calling a method on it would crash the program (NullPointerException).
     * Fix: Turn both the genre and the keyword into lowercase before searching,
     *   so "RPG" becomes "rpg" and they match. We also skip empty spots, and
     *   return 0 if the keyword itself is null, so it never crashes.
     */
    public int countByGenreKeyword(String keyword) {
        if (keyword == null) {
            return 0;
        }
        String target = keyword.toLowerCase();

        int count = 0;
        for (int i = 0; i < games.length; i++) {
            // Skip empty spots, then check if the lowercase genre contains the keyword.
            if (games[i] != null && games[i].getGenre() != null
                    && games[i].getGenre().toLowerCase().indexOf(target) != -1) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the average critic score for one decade.
     * Example: 2010 means the years 2010 through 2019.
     * Returns 0.0 if no games came out that decade.
     *
     * @author Ashwin Ganapathi
     * @reviewer Anirud Adhikesaven
     */
    /*
     * BUG FIX #3 (this one had 3 problems)
     * Symptom: The 2010s average was wrong because it included 2020 games
     *   (Animal Crossing and Cyberpunk). And the empty 1970s printed "NaN"
     *   instead of 0.0.
     * Root Cause:
     *   (a) Wrong cutoff: "year <= decadeStart + 10" lets in 2020, but 2020 is
     *       the start of the NEXT decade. A decade is only 2010 to 2019.
     *   (b) Wrong type: totalScore was an int (whole numbers only). When you
     *       add a double with +=, Java quietly chops off the decimal.
     *       Example: 92.5 would be added as just 92.
     *   (c) Dividing by zero: if no games match, count is 0. With doubles,
     *       0.0 / 0 doesn't crash. It gives NaN, which means "Not a Number."
     * Fix: Use < instead of <= so 2020 is left out. Make totalScore a double so
     *   decimals are kept. Return 0.0 early if count is 0, so we never divide by zero.
     */
    public double getAverageScoreByDecade(int decadeStart) {
        double totalScore = 0.0;
        int count = 0;

        for (int i = 0; i < games.length; i++) {
            if (games[i] != null) {
                int year = games[i].getReleaseYear();
                // Only count years from decadeStart up to (but not including) decadeStart + 10.
                if (year >= decadeStart && year < decadeStart + 10) {
                    totalScore += games[i].getCriticScore();
                    count++;
                }
            }
        }

        // No games that decade? Return 0.0 instead of dividing by zero.
        if (count == 0) {
            return 0.0;
        }
        return totalScore / count;
    }

    // =========================================================================
    // STUDENT ANALYTICAL METHODS (written from scratch)
    // =========================================================================

    /**
     * Returns an array of only the games that meet BOTH goals:
     * sales at least minSales AND score at least minCriticScore.
     * The array is the exact right size, with no empty spots.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    public Game[] filterBlockbusters(double minSales, double minCriticScore) {
        // Step 1: Count how many games pass. We need this number first,
        // because Java arrays can't change size after you make them.
        int count = 0;
        for (int i = 0; i < games.length; i++) {
            if (isBlockbuster(games[i], minSales, minCriticScore)) {
                count++;
            }
        }

        // Step 2: Make an array that is exactly that big.
        Game[] result = new Game[count];

        // Step 3: Go through again and copy the winners in.
        // i walks through ALL games. j only moves when we add a winner,
        // so winners get packed in with no gaps and we never go past the end.
        int j = 0;
        for (int i = 0; i < games.length; i++) {
            if (isBlockbuster(games[i], minSales, minCriticScore)) {
                result[j] = games[i];
                j++;
            }
        }
        return result;
    }

    /**
     * Helper method: returns true if the game exists and meets both goals.
     * Both loops in filterBlockbusters use this, so they always agree.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    private boolean isBlockbuster(Game g, double minSales, double minCriticScore) {
        return g != null && g.getGlobalSales() >= minSales && g.getCriticScore() >= minCriticScore;
    }

    /**
     * Returns the publisher with the highest AVERAGE critic score.
     * Uses only arrays and loops (no ArrayList or HashMap).
     * If two publishers tie, the one that shows up first wins.
     * Returns "" if there are no games.
     *
     * @author Ashwin Ganapathi
     * @reviewer Anirud Adhikesaven
     */
    public String findMostConsistentPublisher() {
        String bestPublisher = "";
        double bestAverage = -1.0; // Starts below any real score, so the first publisher always beats it.

        // Outer loop: pick one game, and look at its publisher.
        for (int i = 0; i < games.length; i++) {
            if (games[i] == null || games[i].getPublisher() == null) {
                continue; // skip empty spots
            }
            String publisher = games[i].getPublisher();

            // Inner loop: go through ALL games and add up the scores
            // of every game made by that same publisher.
            double total = 0.0;
            int count = 0;
            for (int k = 0; k < games.length; k++) {
                // Use .equals() to compare Strings, not ==.
                if (games[k] != null && publisher.equals(games[k].getPublisher())) {
                    total += games[k].getCriticScore();
                    count++;
                }
            }

            // count is always at least 1 (the game we started with), so no divide by zero.
            double average = total / count;

            // Is this the best average so far? Save it.
            if (average > bestAverage) {
                bestAverage = average;
                bestPublisher = publisher;
            }
        }
        return bestPublisher;
    }

    /**
     * TEAM CHOICE: Returns the genre that sold the most copies in total.
     * Genres must match exactly, so "Action RPG" and "RPG" are counted separately.
     * Uses only arrays and loops (no ArrayList or HashMap).
     * Returns "" if there are no games.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    public String findBestSellingGenre() {
        String bestGenre = "";
        double bestTotal = -1.0; // Starts below any real total, so the first genre always beats it.

        // Look at each game's genre, add up that genre's total sales,
        // and keep track of the biggest total we've seen.
        for (int i = 0; i < games.length; i++) {
            if (games[i] == null || games[i].getGenre() == null) {
                continue; // skip empty spots
            }
            String genre = games[i].getGenre();

            double total = getTotalSalesForGenre(genre);
            if (total > bestTotal) {
                bestTotal = total;
                bestGenre = genre;
            }
        }
        return bestGenre;
    }

    /**
     * TEAM CHOICE helper: adds up the sales (in millions) of every game
     * in one genre.
     *
     * @author Ashwin Ganapathi
     * @reviewer Anirud Adhikesaven
     */
    public double getTotalSalesForGenre(String genre) {
        double total = 0.0;
        for (int k = 0; k < games.length; k++) {
            if (games[k] != null && genre != null && genre.equals(games[k].getGenre())) {
                total += games[k].getGlobalSales();
            }
        }
        return total;
    }
}
