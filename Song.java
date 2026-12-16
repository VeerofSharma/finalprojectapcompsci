public class Song {
    private String title;
    private String artist;
    private int durationSeconds;
    private boolean isExplicit;
    private int playCount;

    public Song(String title, String artist, int durationSeconds, boolean isExplicit) {
        if (title == null) {
            throw new IllegalArgumentException("Title cannot be null");
        } //Bug Fix: Added null check for title to pass test 6    @author Veer Sharma, @reviewer Evan Lu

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