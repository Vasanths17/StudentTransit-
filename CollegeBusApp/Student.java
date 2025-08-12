// Student.java
// ...implement student model here...
public class Student {
    private int studentId;       // 0 if not assigned yet
    private String name;
    private String boardingPoint;
    private String routeNumber;
    private String busTiming;

    public Student() {}

    public Student(String name, String boardingPoint, String routeNumber, String busTiming) {
        this.name = name;
        this.boardingPoint = boardingPoint;
        this.routeNumber = routeNumber;
        this.busTiming = busTiming;
    }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public String getBoardingPoint() { return boardingPoint; }
    public String getRouteNumber() { return routeNumber; }
    public String getBusTiming() { return busTiming; }

    public void setName(String name) { this.name = name; }
    public void setBoardingPoint(String boardingPoint) { this.boardingPoint = boardingPoint; }
    public void setRouteNumber(String routeNumber) { this.routeNumber = routeNumber; }
    public void setBusTiming(String busTiming) { this.busTiming = busTiming; }
}
