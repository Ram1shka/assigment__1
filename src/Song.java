public class Song {
    private String title;
    private String artistName;
    private int durationSeconds;

    public Song(String title, String artistName, int durationSeconds) {
        this.title = title;
        this.artistName = artistName;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public void play() {
        System.out.println("Now playing: " + title + " by " + artistName);
    }

    public void displayInfo() {
        System.out.println("Song: \"" + title + "\" | Artist: " + artistName + " | Duration: " + durationSeconds + " sec");
    }
}