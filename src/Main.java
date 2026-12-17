public class Main {
    public static void main(String[] args) {
        Song song1 = new Song("Blinding Lights", "The Weeknd", 200);
        Song song2 = new Song("Bohemian Rhapsody", "Queen", 354);

        Artist artist1 = new Artist("The Weeknd", "Synth-pop", 110000000);
        Artist artist2 = new Artist("Queen", "Rock", 52000000);

        Playlist playlist1 = new Playlist("Workout Hits", "Ali", 25);
        Playlist playlist2 = new Playlist("Chill Evening", "Dana", 40);

        System.out.println("=== Music Library Info ===");
        song1.displayInfo();
        song2.displayInfo();
        artist1.displayInfo();
        artist2.displayInfo();
        playlist1.displayInfo();
        playlist2.displayInfo();

        System.out.println("\n=== Actions ===");
        song1.play();
        artist1.releaseSong("After Hours");
        playlist1.addSong();

        song1.setDurationSeconds(205);
        System.out.println("Updated duration of " + song1.getTitle() + ": " + song1.getDurationSeconds() + " sec");

        System.out.println("\n=== Comparisons ===");
        if (song1.getDurationSeconds() > song2.getDurationSeconds()) {
            System.out.println(song1.getTitle() + " is longer than " + song2.getTitle());
        } else if (song1.getDurationSeconds() < song2.getDurationSeconds()) {
            System.out.println(song2.getTitle() + " is longer than " + song1.getTitle());
        } else {
            System.out.println("Both songs have the same duration.");
        }

        if (artist1.getMonthlyListeners() > artist2.getMonthlyListeners()) {
            System.out.println(artist1.getName() + " has more monthly listeners than " + artist2.getName());
        } else {
            System.out.println(artist2.getName() + " has more monthly listeners than " + artist1.getName());
        }

        if (playlist1.getSongCount() > playlist2.getSongCount()) {
            System.out.println(playlist1.getName() + " has more songs than " + playlist2.getName());
        } else {
            System.out.println(playlist2.getName() + " has more songs than " + playlist1.getName());
        }
    }
}