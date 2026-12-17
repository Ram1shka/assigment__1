public class Playlist {
    private String name;
    private String creator;
    private int songCount;

    public Playlist(String name, String creator, int songCount) {
        this.name = name;
        this.creator = creator;
        this.songCount = songCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public int getSongCount() {
        return songCount;
    }

    public void setSongCount(int songCount) {
        this.songCount = songCount;
    }

    public void addSong() {
        songCount++;
        System.out.println("Added a song to \"" + name + "\". Total songs: " + songCount);
    }

    public void displayInfo() {
        System.out.println("Playlist: \"" + name + "\" | Creator: " + creator + " | Songs: " + songCount);
    }
}