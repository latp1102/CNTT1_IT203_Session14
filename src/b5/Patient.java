package b5;

public class Patient {
    private String name;
    private int severity;
    private int arrivalTime;

    public Patient(String name, int severity, int arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSeverity() {
        return severity;
    }

    public void setSeverity(int severity) {
        this.severity = severity;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        String severityText;
        switch (severity) {
            case 1:
                severityText = "Nguy kịch";
                break;
            case 2:
                severityText = "Nặng";
                break;
            case 3:
                severityText = "Nhẹ";
                break;
            default:
                severityText = "Không xác định";
        }

        int hour = arrivalTime / 100;
        int minute = arrivalTime % 100;

        return name + " (Mức " + severity + " - " + severityText +
                ", đến lúc " + hour + ":" + String.format("%02d", minute) + ")";
    }
}
