/**
 * Represents one video game from the Kaggle dataset.
 * Holds 6 pieces of info: title, publisher, genre, release year,
 * global sales (in millions), and critic score.
 *
 * @author Ashwin Ganapathi
 * @reviewer Anirud Adhikesaven
 */
public class Game {
    // All fields are private (encapsulation): other classes can't change them
    // directly. They can only read them through the getter methods below.
    private String title;
    private String publisher;
    private String genre;
    private int releaseYear;
    private double globalSales;
    private double criticScore;

    /**
     * Creates a new Game and fills in all 6 fields.
     * "this.title" means this object's field, and "title" means the value passed in.
     *
     * @author Ashwin Ganapathi
     * @reviewer Anirud Adhikesaven
     */
    public Game(String title, String publisher, String genre, int releaseYear, double globalSales, double criticScore) {
        this.title = title;
        this.publisher = publisher;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.globalSales = globalSales;
        this.criticScore = criticScore;
    }

    /**
     * Returns the game's title.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the company that published the game.
     *
     * @author Ashwin Ganapathi
     * @reviewer Anirud Adhikesaven
     */
    public String getPublisher() {
        return publisher;
    }

    /**
     * Returns the game's genre (for example, "Action RPG").
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Returns the year the game came out.
     *
     * @author Ashwin Ganapathi
     * @reviewer Anirud Adhikesaven
     */
    public int getReleaseYear() {
        return releaseYear;
    }

    /**
     * Returns how many copies sold worldwide, in millions.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    public double getGlobalSales() {
        return globalSales;
    }

    /**
     * Returns the critic score (out of 100).
     *
     * @author Ashwin Ganapathi
     * @reviewer Anirud Adhikesaven
     */
    public double getCriticScore() {
        return criticScore;
    }

    /**
     * Returns the game as one neat line of text.
     * Format: "Title (Year) | Publisher | Genre | Sales: $XX.XXM | Score: XX.X"
     * String.format("%.2f", ...) rounds to 2 decimals, and "%.1f" rounds to 1 decimal.
     * Java calls this automatically when you print a Game object.
     *
     * @author Anirud Adhikesaven
     * @reviewer Ashwin Ganapathi
     */
    public String toString() {
        return title + " (" + releaseYear + ") | " + publisher + " | " + genre
            + " | Sales: $" + String.format("%.2f", globalSales)
            + "M | Score: " + String.format("%.1f", criticScore);
    }
}
