/**
 * Curated subset of Kaggle's Video Game Sales & Critic Scores dataset.
 * Parallel 1D arrays: index i across all arrays corresponds to the same game.
 */
public class KaggleGameData {
    public static final String[] TITLES = {
        "Wii Sports", "Super Mario Bros.", "Mario Kart Wii", "Tetris",
        "Grand Theft Auto V", "Minecraft", "The Legend of Zelda: Breath of the Wild",
        "Red Dead Redemption 2", "Super Smash Bros. Ultimate", "The Witcher 3: Wild Hunt",
        "Skyrim", "Pokemon Red/Blue", "Animal Crossing: New Horizons",
        "Call of Duty: Modern Warfare", "Elden Ring", "God of War (2018)",
        "Halo 3", "Portal 2", "Cyberpunk 2077", "Super Mario Odyssey"
    };

    public static final String[] PUBLISHERS = {
        "Nintendo", "Nintendo", "Nintendo", "Nintendo",
        "Rockstar Games", "Mojang", "Nintendo",
        "Rockstar Games", "Nintendo", "CD Projekt",
        "Bethesda", "Nintendo", "Nintendo",
        "Activision", "Bandai Namco", "Sony Interactive",
        "Microsoft", "Valve", "CD Projekt", "Nintendo"
    };

    public static final String[] GENRES = {
        "Sports", "Platformer", "Racing", "Puzzle",
        "Action-Adventure", "Sandbox", "Action-Adventure",
        "Action-Adventure", "Fighting", "Action RPG",
        "Action RPG", "RPG", "Simulation",
        "Shooter", "Action RPG", "Action-Adventure",
        "Shooter", "Puzzle-Platformer", "Action RPG", "Platformer"
    };

    public static final int[] RELEASE_YEARS = {
        2006, 1985, 2008, 1989,
        2013, 2011, 2017,
        2018, 2018, 2015,
        2011, 1996, 2020,
        2019, 2022, 2018,
        2007, 2011, 2020, 2017
    };

    public static final double[] GLOBAL_SALES_MILLIONS = {
        82.90, 40.24, 35.82, 30.26,
        195.00, 300.00, 31.85,
        61.00, 34.22, 50.00,
        60.00, 31.38, 45.36,
        30.00, 25.00, 23.00,
        14.50, 10.00, 25.00, 27.96
    };

    public static final double[] CRITIC_SCORES = {
        76.0, 84.0, 82.0, 88.0,
        97.0, 93.0, 97.0,
        97.0, 93.0, 92.0,
        94.0, 88.0, 90.0,
        80.0, 96.0, 94.0,
        94.0, 95.0, 76.0, 97.0
    };
}