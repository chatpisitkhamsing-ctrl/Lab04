// Chatpisit Khamsing 680610743
public class HealthRecord {
    // Instance variable storing each person's height in centimeters
    private int height;

    // Constants (static final) defining the allowed height range and fallback value
    private static final int MIN_PERMITTED_HEIGHT = 30;   // Minimum valid height (cm)
    private static final int MAX_PERMITTED_HEIGHT = 275;  // Maximum valid height (cm)
    private static final int DEFAULT_HEIGHT = 165;        // Default height used when input is out of range

    // Class-level (static) variables shared across all instances to track statistics
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;                       // Number of HealthRecord objects created
    private static double averageHeight = 0.0;            // Running average height (cm)

    // Constructor: validates height using current counter, then increments counter
    public HealthRecord(int height) {
        this.setHeight(height);
        counter++;
    }

    // Getter returning this object's height
    public int getHeight() {
        return this.height;
    }

    // Setter validating the input height and updating class-wide statistics
    public void setHeight(int height) {
        // Check if height is within the permitted range [30, 275]
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;
        } else {
            // Use the default height if the input is out of bounds
            this.height = DEFAULT_HEIGHT;
        }

        // Update tallest and shortest recorded heights
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // Update running average: y' = (y * n + x) / (n + 1)
        // Note: For the first object in the constructor, counter is 0, so this yields x / 1.
        averageHeight = (averageHeight * counter + this.height) / (counter + 1);
    }

    // Returns the tallest height recorded across all instances
    public static int getTallestHeight() {
        return tallestHeight;
    }

    // Returns the shortest height recorded across all instances
    public static int getShortestHeight() {
        return shortestHeight;
    }

    // Returns the average height recorded across all instances (0.0 if none exist)
    public static double getAverageHeight() {
        return counter == 0 ? 0.0 : averageHeight;
    }

    // Returns the number of HealthRecord objects created
    public static int getCounter() {
        return counter;
    }

    // Returns a formatted string with this object's height details
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Returns a formatted summary of class-wide height statistics
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }

    // Alias matching the task wording if a caller expects displayClassDetails()
    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}