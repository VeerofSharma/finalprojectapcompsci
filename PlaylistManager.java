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
        for (int i = 0; i < songs.length; i++) {
            String currentTitle = songs[i].getTitle();
            currentTitle.toLowerCase();
            targetTitle.toLowerCase();
            if (currentTitle == targetTitle) {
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
        for (int i = 0; i < songCount; i++) {
            if (!songs[i].isExplicit() || songs[i].getDurationSeconds() <= maxSeconds) {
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
        for (int i = 1; i <= songCount; i++) {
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
            initials += t.substring(0, 1).toUpperCase();
        }
        return initials;
    }

    /**
     * Checks if the playlist contains duplicate song titles (case-insensitive).
     */
    public boolean hasDuplicateTitles() {
        for (int i = 0; i < songCount; i++) {
            for (int j = 0; j < songCount; j++) {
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
     * Removes the first song with a matching title (ignoring upper/lowercase),
     * shifts later songs left to close the gap, clears the last spot, and updates songCount.
     */
    public boolean removeSong(String title) { //@author Alex Saroukhanoff, @reviewer Veer Sharma
        // Stop early if there's no valid title or the playlist is empty 
        if (title == null || title.isBlank() || songCount == 0) {
            return false;
        }

        // Look through only the filled spots in the array (0 up to songCount - 1)
        for (int i = 0; i < songCount; i++) {
            // Check if this song matches the title (ignoring upper/lowercase)
            if (songs[i].getTitle().equalsIgnoreCase(title.trim())) {

                // Shift every song after index i one spot to the left
                for (int j = i; j < songCount - 1; j++) {
                    songs[j] = songs[j + 1];
                }

                // Clear the leftover duplicate at the end and lower songCount
                songs[songCount - 1] = null;
                songCount--;

                // Done! Return true after removing the first match
                return true;
            }
        }

        // No matching song was found
        return false;
    }

    /**
     * Returns a new Song array sized to fit only the songs by the given artist
     * (ignoring upper/lowercase).
     */
    public Song[] getArtistSpotlight(String artist) { //@author Veer Sharma, @reviewer Evan Lu
        // Return an empty array if no artist name was given
        if (artist == null || artist.isBlank()) {
            return new Song[0];
        }

        // Step 1: Count how many songs match so we know the exact array size needed
        int count = 0;
        for (int i = 0; i < songCount; i++) {
            if (songs[i].getArtist().equalsIgnoreCase(artist.trim())) {
                count++;
            }
        }

        // Step 2: Create the exact-sized array and fill it with matching songs
        Song[] matches = new Song[count];
        int index = 0;
        for (int i = 0; i < songCount; i++) {
            if (songs[i].getArtist().equalsIgnoreCase(artist.trim())) {
                matches[index] = songs[i];
                index++;
            }
        }

        return matches;
    }
}