//680610781 ภาณุพงศ์ จันทร์สิงห์
public class HealthRecord {
    private int height;
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Shared by all objects (not per object).
    // Start at opposite limits so the first valid height replaces both.
    // Before any record is created, they just hold these starting values.
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    private static int counter = 0;      // number of objects created
    private static double averageHeight; // average height of all objects

    // Calls setHeight() so the same validation applies at creation
    public HealthRecord(int height) {
        this.setHeight(height);
        counter++; // count after setHeight, so n there means the previous records
    }

    public int getHeight(){
        return height;
    }

    // Invalid input falls back to the default height.
    // The tallest/shortest stats use the final stored height,
    // so a default value (165) also counts toward the stats.
    public void setHeight(int height) {
        // 0 means this object has no height yet (called from the constructor)
        int oldHeight = this.height;

        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;

        // Use the stored height, so invalid input counts as the default
        if (oldHeight == 0) {
            // New record: y' = (y*n + x)/(n+1), which also works when n = 0
            averageHeight = (averageHeight * counter + this.height) / (counter + 1);
        } else {
            // Existing record changed: replace its old value, n stays the same
            averageHeight = (averageHeight * counter - oldHeight + this.height) / counter;
        }

        if (this.height > tallestHeight){
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight){
            shortestHeight = this.height;
        }
    }

    // Static: belongs to the class, call it as HealthRecord.getTallestHeight()
    public static int getTallestHeight() {
        return tallestHeight;
    }
    public static int getShortestHeight() {
        return shortestHeight;
    }

    // Returns 0.0 if no record has been created
    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Summary of all records created so far (not of a single object)
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + String.format("%.2f", getAverageHeight());
    }

    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}