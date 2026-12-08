public class Song {
    private String title;
    private String artist;
    private int durationSeconds;
    private boolean isExplicit;
    private int playCount;

    public Song(String title, String artist, int durationSeconds, boolean isExplicit) {
        // FIX: Reject null or blank titles to avoid printing "null" or empty values @author Evan Lu, @reviewer Veer Sharma
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
        // FIX: Reject null or blank artist names to avoid printing "null" or empty values @author Evan Lu, @reviewer Alex Saroukhanoff
        if (artist == null || artist.isBlank()) {
            throw new IllegalArgumentException("Artist cannot be null or blank");
        }
        // FIX: Reject negative durations that cause invalid minute/second math @author Alex Saroukhanoff, @reviewer Veer Sharma
        if (durationSeconds < 0) {
            throw new IllegalArgumentException("Duration cannot be negative");
        }

        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
        this.isExplicit = isExplicit;
        this.playCount = 0;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public int getDurationSeconds() { return durationSeconds; }
    public boolean isExplicit() { return isExplicit; }
    public int getPlayCount() { return playCount; }

    public void incrementPlays() {
        playCount++;
    }

    /**
     * Returns formatted duration as "M:SS" (e.g., 185 seconds -> "3:05").
     */
    public String getFormattedDuration() {
        int mins = durationSeconds / 60;
        int secs = durationSeconds % 60;
        // FIX: Format as "M:SS" with a colon and leading zero instead of "mins + secs + """ @author Veer Sharma, @reviewer Alex Saroukhanoff
        return String.format("%d:%02d", mins, secs);
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + artist + " (" + getFormattedDuration() + ") - Plays: " + playCount;
    }
}