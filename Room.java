public class Room {
    int roomno;
    String roomtype;
    double roomarea;
    boolean ACmachine;

    public void setData(int roomno, String roomtype, double roomarea, boolean ACmachine) {
        this.roomno = roomno;
        this.roomtype = roomtype;
        this.roomarea = roomarea;
        this.ACmachine = ACmachine;
    }

    public void displayData() {
        System.out.println("Room Number: " + roomno);
        System.out.println("Room Type: " + roomtype);
        System.out.println("Room Area: " + roomarea);
        System.out.println("AC Machine: " + ACmachine);
    }

    public static void main(String[] args) {
        Room r1 = new Room();
        r1.setData(101, "Deluxe", 350.5, true);
        r1.displayData();
    }
}
