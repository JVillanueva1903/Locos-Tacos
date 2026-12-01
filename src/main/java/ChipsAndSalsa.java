public class ChipsAndSalsa {

    private String salsaType;

    public ChipsAndSalsa() {
        salsaType = "";
    }

    public ChipsAndSalsa(String salsaType) {
        this.salsaType = salsaType;
    }

    public String getSalsaType() {
        return salsaType;
    }

    public void setSalsaType(String salsaType) {
        this.salsaType = salsaType;
    }

    public void chooseMild() {
        salsaType = "Mild";
    }

    public void chooseMedium() {
        salsaType = "Medium";
    }

    public void chooseHot() {
        salsaType = "Hot";
    }

    @Override
    public String toString() {
        return "Chips and Salsa [Salsa Type=" + salsaType + "]";
    }
}