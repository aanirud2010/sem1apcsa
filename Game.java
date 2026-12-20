@author anirudadhikesaven(code reviwer)
@author ashwinganapathi(code author)

public class Game {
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

    public String toString() {
        return title + " (" + releaseYear + ") | " + publisher + " | " + genre
            + " | Sales: $" + String.format("%.2f", globalSales)
            + "M | Score: " + String.format("%.1f", criticScore);
    }
}