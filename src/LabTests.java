public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);

        check("normal: Artist.isActiveIn returns true for year >= debutYear",
                aru.isActiveIn(2020) && aru.isActiveIn(2018));

        Song song = new Song("Skyline", aru, 185);
        song.play();
        song.play();
        boolean liked = song.like();
        check("normal: Song duration, play, like, and likeRate",
                song.duration().equals("3:05") && liked && song.getLikes() == 1 && song.likeRate() == 0.5);

        Playlist pl = new Playlist("Mix", 5);
        Song sA = new Song("A", aru, 100);
        Song sB = new Song("B", aru, 200);
        pl.add(sA);
        pl.add(sB);
        pl.moveUp(1);
        Song removed = pl.remove(0);
        check("normal: Playlist moveUp and remove shift left without gaps",
                removed == sB && pl.getCount() == 1 && pl.get(0) == sA);

        Artist a1900 = new Artist("Classic", "jazz", 1900);
        Artist a2026 = new Artist("Modern", "electronic", 2026);
        check("boundary: Artist debutYear accepts 1900 and 2026",
                a1900.getDebutYear() == 1900 && a2026.getDebutYear() == 2026);

        Song sMin = new Song("Short", aru, 1);
        Song sMax = new Song("Long", aru, 3600);
        check("boundary: Song seconds accepts 1 and 3600",
                sMin.getSeconds() == 1 && sMin.duration().equals("0:01")
                        && sMax.getSeconds() == 3600 && sMax.duration().equals("60:00"));

        Playlist pLow = new Playlist("Low", 0);
        Playlist pHigh = new Playlist("High", 500);
        check("boundary: Playlist capacity clamps to 1..100",
                pLow.getCapacity() == 1 && pHigh.getCapacity() == 100);

        Playlist tiePl = new Playlist("Tie", 3);
        tiePl.add(sMin);
        tiePl.add(sMax);
        tiePl.playAll();
        check("boundary: mostPlayed returns first song on a tie",
                tiePl.mostPlayed() == sMin);

        Artist badArtist = new Artist("   ", "", 1899);
        check("invalid: Artist replaces blank/out-of-range values with unknowns",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2025));

        Song badSong = new Song(null, null, 0);
        check("invalid: Song replaces null/out-of-range values and formats -: --",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getSeconds() == 0
                        && badSong.duration().equals("-:--"));

        check("invalid: Song like() rejected when likes == plays",
                !badSong.like() && badSong.likeRate() == 0.0);

        boolean dupAdded = pl.add(sA);
        boolean nullAdded = pl.add(null);
        check("invalid: Playlist rejects duplicate (==) and null",
                !dupAdded && !nullAdded && pl.get(99) == null && !pl.moveUp(0));

        Song[] copy = tiePl.getSongs();
        copy[0] = null;
        check("copy: modifying getSongs() array does not change Playlist",
                tiePl.get(0) == sMin && tiePl.getCount() == 2);

        System.out.println("Results: " + passed + " passed, " + failed + " failed.");
    }
}