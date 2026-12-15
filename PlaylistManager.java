public class PlaylistManager {
    private String playlistName;
    private Song[] songs;
    private int songCount;

    public PlaylistManager(String playlistName, int capacity) {
        this.playlistName = playlistName;
        this.songs = new Song[capacity];
        this.songCount = 0;
    }

    public int getSongCount() {
        return songCount;
    }

    /**
     * Adds a song if there is capacity remaining.
     */
    public boolean addSong(Song s) {
        if (s == null || songCount >= songs.length) {
            return false;
        }
        songs[songCount] = s;
        songCount++;
        return true;
    }

    /**
     * Plays a song matching the given title (case-insensitive) and increments its play count.
     * Returns true if found and played, false otherwise.
     */
    public boolean playSong(String targetTitle) {
        for (int i = 0; i < songCount; i++) {
            String currentTitle = songs[i].getTitle();
            if (currentTitle.equalsIgnoreCase(targetTitle)) { //BUG FIX: Changed '==' to '.equalsIgnoreCase()' @author Evan Lu, @reviewer Veer Sharma
                songs[i].incrementPlays();
                return true;
            }
        }
        return false;
    }

    /**
     * Counts how many songs are clean (NOT explicit) AND shorter than or equal to maxSeconds.
     */
    public int countCleanShortSongs(int maxSeconds) {
        int count = 0;
        for (int i = 0; i < songCount; i++) { //BUG FIX: Changed '||' to '&&' so it does AND instead of OR @author Evan Lu, @reviewer Veer Sharma
            if (!songs[i].isExplicit() && songs[i].getDurationSeconds() <= maxSeconds) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the Song with the highest play count. Returns null if playlist is empty.
     */
    public Song getMostPlayedSong() {
        if (songCount == 0) {
            return null;
        }
        Song topSong = songs[0];
        for (int i = 1; i < songCount; i++) { //BUG FIX: changed '<=' to '<' so it stays in bounds. @author Evan Lu, @reviewer Alex Saroukhanoff
            if (songs[i].getPlayCount() > topSong.getPlayCount()) {
                topSong = songs[i];
            }
        }
        return topSong;
    }

    /**
     * Generates a single String containing the initials of every song title in the playlist.
     * Example: "Blinding Lights" and "Levitating" -> "BL"
     */
    public String getTitleInitials() {
        String initials = "";
        for (int i = 0; i < songCount; i++) {
            String t = songs[i].getTitle().trim();
            // BUG FIX: Only take substring(0, 1) if t is not empty so blank titles don't crash @author Alex Saroukhanoff, @reviewer Evan Lu
            if (t.length() > 0) {
                initials += t.substring(0, 1).toUpperCase();
            }
        }
        return initials;
    }

    /**
     * Checks if the playlist contains duplicate song titles (case-insensitive).
     */
    public boolean hasDuplicateTitles() {
        for (int i = 0; i < songCount; i++) {
            //bugfix: Changed 'j = i' to 'j = i + 1' so it doesn't compare the same song to itself @author alex Saroukhanoff, @reviewer Veer Sharma
            for (int j = i+1; j < songCount; j++) {
                if (songs[i].getTitle().equalsIgnoreCase(songs[j].getTitle())) {
                    return true;
                }
            }
        }
        return false;
    }

    // =========================================================================
    // TODO: STUDENT EXTENSION METHODS (Write from scratch below)
    // =========================================================================

    /**
     * Removes the first song matching title (case-insensitive), shifts remaining
     * elements left, sets the vacated trailing slot to null, and updates songCount.
     */
    public boolean removeSong(String title) { //@author Alex Saroukhanoff, @reviewer Veer Sharma 
        // Loop through the songs currently in the playlist
        for (int i = 0; i < songCount; i++) {
            // Check if the current song's title matches (ignoring case)
            if (songs[i].getTitle().equalsIgnoreCase(title)) {
                
                // Shift every song after index i one spot to the left
                for (int j = i; j < songCount - 1; j++) {
                    songs[j] = songs[j + 1];
                }

                // Set the old last slot to null and decrease songCount
                songs[songCount - 1] = null;
                songCount--;

                return true; // Stop after removing the first match
            }
        }

        return false; // Song was not found
    }

//@author Veer Sharma, @reviewer Alex Saroukhanoff
    public Song[] getArtistSpotlight(String artist) {
        // First loop: count how many songs match the artist
        int count = 0;
        for (int i = 0; i < songCount; i++) {
            if (songs[i].getArtist().equalsIgnoreCase(artist)) {
                count++;
            }
        }
        Song[] result = new Song[count];

        // Second loop: copy each matching song into the new array
        int indx = 0;
        for (int i = 0; i < songCount; i++) {
            if (songs[i].getArtist().equalsIgnoreCase(artist)) {
                result[indx] = songs[i];
                indx++;
            }
        }

        return result;
    }
}