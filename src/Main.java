public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Steppe Echo", "indie", 2021);
        Artist invalidArtist = new Artist("  ", null, 1800);

        System.out.println("=== ARTISTS ===");
        System.out.println("Valid 1: " + artist1);
        System.out.println("Valid 2: " + artist2);
        System.out.println("Invalid: " + invalidArtist);
        System.out.println();


        Song s1 = new Song("Sayat", artist1, 185);
        Song s2 = new Song("Midnight Drive", artist1, 210);
        Song s3 = new Song("Golden Horizon", artist2, 240);
        Song s4 = new Song("City Lights", artist2, 175);
        Song invalidSong = new Song("", null, 5000);

        System.out.println("=== INVALID SONG ===");
        System.out.println(invalidSong);
        System.out.println();

        Playlist chill = new Playlist("Chill Vibes", 5);
        chill.add(s1);
        chill.add(s2);
        chill.add(s3);

        Playlist workout = new Playlist("Workout Mix", 5);
        workout.add(s1);
        workout.add(s4);

        chill.playAll();
        chill.playAll();
        chill.playAll();
        s1.like();
        s1.like();
        s2.like();
        workout.playAll();

        System.out.println("=== PLAYLIST REPORTS ===");
        chill.printReport();
        System.out.println();
        workout.printReport();
        System.out.println();

        System.out.println("=== SHARED SONG PROOF ===");
        System.out.println("s1 plays in Chill Vibes: " + chill.get(0).getPlays());
        System.out.println("s1 plays in Workout Mix: " + workout.get(0).getPlays());
        System.out.println("Same object (==)? " + (chill.get(0) == workout.get(0)));
        System.out.println();

        System.out.println("=== OPERATIONS ===");
        System.out.println("Move index 2 up in Chill Vibes: " + chill.moveUp(2));
        System.out.println("Most played in Chill Vibes: " + chill.mostPlayed());
        Song removed = chill.remove(1);
        System.out.println("Removed from index 1: " + removed.getTitle());
        chill.printReport();
        System.out.println();

        System.out.println("=== DEFENSIVE COPY PROOF ===");
        Song[] externalCopy = chill.getSongs();
        externalCopy[0] = null;
        System.out.println("externalCopy[0] is now: " + externalCopy[0]);
        System.out.println("chill.get(0) is still: " + chill.get(0).getTitle());
    }
}