public class GameAnalyzer {
    private Game[] games;

    /**
     * Builds the analyzer by turning the separate data lists in KaggleGameData
     * into one array of Game objects.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    /*
     * Notes: Constructor
     * What it does: Turns 6 separate lists into 20 Game objects stored in one array.
     * How it works:
     *   1. Make an empty array with room for 20 games (TITLES.length = 20).
     *   2. For each spot i, take item i from every list and build one Game.
     *      Spot i is the same game in every list. Example: i = 4 is GTA V,
     *      Rockstar Games, Action-Adventure, 2013, $195.00M, score 97.0.
     * Why "parallel arrays" are a problem: if one list got out of order, every
     *   game after that would get the wrong info. One object per game fixes that.
     * What if questions:
     *   - No "games = new Game[...]"? games stays null, and the first method that
     *     uses it crashes with a NullPointerException.
     *   - Loop used i <= games.length? i would reach 20, but the last spot is 19,
     *     so it crashes with an ArrayIndexOutOfBoundsException.
     *   - Arguments in the wrong order? It still compiles if the types match
     *     (for example, title and publisher are both Strings), but the data is wrong.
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
    /*
     * Notes: getSecondHighestSales
     * What it does: Finds the 2nd best-selling game in ONE loop, without sorting.
     * How it works: Keep two "arrows": highest (#1) and secondHighest (#2).
     *   For each game g:
     *   - Bigger than #1? Old #1 moves down to #2, and g becomes #1.
     *   - Else, bigger than #2? g becomes #2.
     * Trace with our data:
     *   Wii Sports ($82.90M)   -> #1 = Wii,        #2 = null
     *   Mario Bros ($40.24M)   -> #1 = Wii,        #2 = Mario Bros
     *   GTA V ($195.00M)       -> #1 = GTA,        #2 = Wii
     *   Minecraft ($300.00M)   -> #1 = Minecraft,  #2 = GTA
     *   Every other game is under $195M, so nothing changes. Returns GTA V.
     * What if questions:
     *   - Delete "secondHighest = highest;"? When GTA becomes #1, Wii is lost.
     *     #2 stays Mario Bros until RDR2 ($61.00M) beats it, so the method
     *     would return Red Dead Redemption 2 (wrong).
     *   - Two games tie for #1? The 2nd one is not ">" #1, so the else-if
     *     makes it #2. Second highest would have the same sales as #1.
     *   - Only 1 game? #2 never gets set, so it returns null.
     *   - Why "else if" and not just "if"? Without else, a new #1 could also
     *     get set as #2 right after, making #1 and #2 the same game.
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
    /*
     * Notes: countByGenreKeyword
     * What it does: Counts games whose genre CONTAINS the keyword, ignoring caps.
     * How it works:
     *   1. Lowercase the keyword once, before the loop (saves work).
     *   2. For each game, lowercase its genre and use indexOf() to search.
     *   3. indexOf() gives the spot where the text starts, or -1 if not found.
     *      So "!= -1" means "found it."
     * The 5 matches for "rpg": Witcher 3, Skyrim, Elden Ring, Cyberpunk
     *   ("Action RPG") and Pokemon ("RPG").
     * Why the && order matters: Java checks left to right and stops early
     *   (short-circuit). If games[i] is null, it stops before calling
     *   getGenre(), so there is no crash.
     * What if questions:
     *   - Only lowercase the genre, not the keyword? countByGenreKeyword("RPG")
     *     would return 0, because "RPG" is not inside "action rpg".
     *   - Use .equals() instead of indexOf()? Only an exact match counts, so
     *     "Action RPG" would be missed and the answer would be 1.
     *   - Keyword "" (empty)? Every genre "contains" an empty string, so it
     *     returns 20.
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
    /*
     * Notes: getAverageScoreByDecade
     * What it does: Averages the critic scores of games from one decade.
     * How it works: Add up the scores and count the games where
     *   decadeStart <= year < decadeStart + 10, then divide total by count.
     * For 2010: 11 games, total = 1029, 1029 / 11 = 93.545...
     * What if questions:
     *   - Keep "<=" (the bug)? Animal Crossing (90) and Cyberpunk (76) from 2020
     *     get added: 1195 / 13 = 91.92 instead of 93.55.
     *   - Keep "int totalScore"? Our scores are all whole numbers (like 97.0),
     *     so the tests still pass. But a score like 92.5 would be added as 92.
     *   - Remove the "count == 0" check? 0.0 / 0 gives NaN (Not a Number).
     *   - What if total and count were BOTH ints and count was 0? Int division
     *     by 0 does NOT give NaN. It crashes with an ArithmeticException.
     *   - Why "return 0.0" early? It's a guard clause: handle the bad case first,
     *     so the division line can never run with count = 0.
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


    /**
     * Returns an array of only the games that meet BOTH goals:
     * sales at least minSales AND score at least minCriticScore.
     * The array is the exact right size, with no empty spots.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    /*
     * Notes: filterBlockbusters
     * What it does: Returns only the games that pass BOTH goals, in an array
     *   with no empty spots.
     * How it works (two-pass pattern):
     *   Pass 1: count how many games pass.
     *   Make an array that is exactly that size.
     *   Pass 2: go through again and copy the passing games in.
     * Why two passes? Java arrays can't grow or shrink after they're made, and
     *   we can't use ArrayList. So we need the size before we make the array.
     * Why two counters (i and j)?
     *   i = where we are in games (0 to 19).
     *   j = the next open spot in result (0 to count - 1).
     * Trace with (50.0, 95.0):
     *   Pass 1: only GTA V ($195M, 97) and RDR2 ($61M, 97) pass, so count = 2.
     *   Pass 2: i = 4 (GTA)  -> result[0] = GTA,  j = 1
     *           i = 7 (RDR2) -> result[1] = RDR2, j = 2
     *   Close but no: Witcher 3 ($50M exactly, but score 92), Skyrim ($60M, 94).
     * What if questions:
     *   - Use result[i] instead of result[j]? GTA is at i = 4, but result only
     *     has spots 0 and 1, so it crashes (ArrayIndexOutOfBoundsException).
     *   - Use > instead of >=? Then a game with exactly $50M would not pass.
     *     (Witcher 3 still fails here anyway, because of its score.)
     *   - Use || instead of &&? Any game that passes just ONE goal gets in.
     *   - No games pass? count = 0, so it returns an empty array (length 0).
     *     That's safe: the print loop in the runner just runs 0 times.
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
    /*
     * Notes: isBlockbuster (helper)
     * What it does: Returns true only if the game exists AND passes both goals.
     * Why a helper? Both passes in filterBlockbusters MUST use the same check.
     *   If pass 1 and pass 2 ever disagreed, the count would be wrong and the
     *   array would have empty spots or crash. One shared method prevents that.
     * Why private? Only GameAnalyzer needs it. Other classes don't (encapsulation).
     * Why "g != null" comes first: short-circuit. If g is null, Java stops
     *   right there and never calls g.getGlobalSales(), so there's no crash.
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
    /*
     * Notes: findMostConsistentPublisher
     * What it does: Finds the publisher with the best AVERAGE critic score.
     * How it works (nested loops, since we can't use a HashMap):
     *   Outer loop (i): pick a game and grab its publisher.
     *   Inner loop (k): go through ALL games, adding up the scores of every
     *     game by that publisher.
     *   Average = total / count. If it beats the best so far, save it.
     * Key averages in our data:
     *   Rockstar Games: (97 + 97) / 2 = 97.0   <- winner
     *   Bandai Namco: 96.0 (1 game)   Valve: 95.0 (1 game)
     *   Nintendo: 795 / 9 = 88.3      CD Projekt: (92 + 76) / 2 = 84.0
     * Why .equals() and not ==? == checks if two Strings are the SAME object
     *   in memory. .equals() checks if they have the same letters. We want letters.
     * Why start bestAverage at -1.0? Every real score is higher, so the first
     *   publisher always takes the lead.
     * Why no divide by zero? count is always at least 1, because the inner loop
     *   always finds games[i] itself.
     * What if questions:
     *   - Use >= instead of >? On a tie, the LAST publisher would win instead
     *     of the first.
     *   - Isn't it slow? Nintendo gets checked 9 times (once per Nintendo game).
     *     That's about 20 x 20 = 400 steps. It's wasteful but still correct,
     *     and it's fine for a dataset this small.
     *   - Why "average" and not total? A publisher with lots of games (Nintendo)
     *     would win on total even with lower scores. Average is fair.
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
    /*
     * Notes: findBestSellingGenre (Team Choice)
     * What it does: Finds the genre with the most total sales.
     * How it works: Same idea as findMostConsistentPublisher, but it ADDS sales
     *   instead of AVERAGING scores. For each game's genre, call the helper
     *   getTotalSalesForGenre() to get that genre's total, and keep the biggest.
     * Result: Action-Adventure = GTA V 195.00 + BotW 31.85 + RDR2 61.00
     *   + God of War 23.00 = $310.85M. This barely beats Sandbox (Minecraft,
     *   $300.00M), even though Minecraft is the best-selling single game.
     * Why we picked it: It shows the nested-loop pattern again, and the answer
     *   is interesting. One huge game (Minecraft) loses to a group of hits.
     * Why exact match (.equals) and not indexOf? So "Action RPG" and "RPG" count
     *   as different genres. With indexOf, "RPG" would also include all the
     *   Action RPG games.
     * Why bestTotal starts at -1.0: so the first genre always takes the lead.
     * What if: Use averages instead of totals? Then a genre with one big game
     *   (Sandbox, $300M) would win, which answers a different question.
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
    /*
     * Notes: getTotalSalesForGenre (Team Choice helper)
     * What it does: Adds up the sales of every game in one genre.
     * Why a separate method?
     *   1. It keeps findBestSellingGenre short and easy to read.
     *   2. AnalyticsRunner also calls it, to print the $310.85M next to the genre.
     * Why public? AnalyticsRunner (a different class) needs to call it.
     *   (Compare: isBlockbuster is private because only this class uses it.)
     * Examples: "Action RPG" -> 50 + 60 + 25 + 25 = $160.00M
     *           "Sandbox" -> $300.00M (just Minecraft)
     *           A genre that doesn't exist -> $0.00M (loop finds nothing)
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
