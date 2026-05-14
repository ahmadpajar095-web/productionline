package productionline;

/**
 * Step 13 - MultimediaControl Driver
 * Demonstrates that any class implementing MultimediaControl can be
 * instantiated and use its methods, regardless of whether it is an
 * audio player or movie player.
 */
public class MultimediaControlDriver {
    public static void main(String[] args) {
        MultimediaControl[] devices = {
            new AudioPlayer("iPod Nano", "MP3 | AAC"),
            new MoviePlayer("LG Portable Player",
                new Screen("1920x1080", 60, 5), MonitorType.LED)
        };

        for (MultimediaControl device : devices) {
            System.out.println("--- Testing: " + device.getClass().getSimpleName() + " ---");
            device.play();
            device.stop();
            device.previous();
            device.next();
            System.out.println();
        }
    }
}
