public class Game {
    // TODO: Declare private instance variables:        
    // title (String), publisher (String), genre (String),
    // releaseYear (int), globalSales (double), criticScore (double)

    // TODO: Write a parameterized constructor initializing all 6 fields

    // TODO: Write public getter methods for all 6 fields

    // TODO: Write a clean toString() method formatted as:
    // "Title (Year) | Publisher | Genre | Sales: $XX.XXM | Score: XX.X"
    private String title;
    private String publisher;
    private String genre;
    private int releaseYear;
    private double globalSales;
    private double criticScore;

    public Game(String title, String publisher, String genre, int releaseYear, double globalSales, double criticScore) {
        this.title = title;
        this.publisher = publisher;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.globalSales = globalSales;
        this.criticScore = criticScore;
    }

    public String getTitle() {
        return title;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getGenre() {
        return genre;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public double getGlobalSales() {
        return globalSales;
    }

    public double getCriticScore() {
        return criticScore;
    }

    @Override
    public String toString() {
        return title + " (" + releaseYear + ") | " + publisher + " | " + genre + " | Sales: $" + String.format("%.1f", globalSales) + "M | Score: " + String.format("%.1f", criticScore);
    }
}