public class GardenTask extends Task{
    private String gardenLocation;

    public GardenTask(String title, String description, String dueDate, String gardenLocation) {
        super(title, description, dueDate);
        this.gardenLocation = gardenLocation;
    }

    public String getGardenLocation() {
        return gardenLocation;
    }

    @Override
    public String toString(){
        return super.toString() + " : " + gardenLocation;
    }
}
