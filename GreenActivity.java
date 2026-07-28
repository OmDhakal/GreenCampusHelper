public class GreenActivity {
    private static int nextID = 1;
    private int activityID;
    private int activityType;
    private String date;
    private int points;

    public GreenActivity(int activityType) {
        this.activityID = nextID++;
        this.activityType = activityType;
        this.date = java.time.LocalDate.now().toString();
        this.points = calculatePoints();
    }
    private int calculatePoints() {
        switch (activityType) {
            case 1: return 3;
            case 2: return 4;
            case 3: return 5;
            default:
                System.out.println("Invalid activity type.");
                return 0;
        }
    }

    public String getActivityTypeName() {
        switch (activityType) {
            case 1: return "Walking/Cycling";
            case 2: return "Saving Electricity";
            case 3: return "Reusable Materials";
            default: return "Unknown ActivityType";
        }
    }
    public int getActivityID()   { return activityID; }
    public int getActivityType() { return activityType; }
    public String getDate()      { return date; }
    public int getPoints()       { return points; }

    public void setActivityID(int activityID)     { this.activityID = activityID; }
    public void setActivityType(int activityType) { this.activityType = activityType; }
    public void setDate(String date)              { this.date = date; }
    public void setPoints(int points)             { this.points = points; }

    @Override
    public String toString() {
        return String.format("ActivityID: %d | Type: %s | Date: %s | Points: %d",
                activityID, getActivityTypeName(), date, points);
    }
}
