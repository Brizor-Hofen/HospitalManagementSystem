public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room){
        this.date = "Unknown";
        this.time = "Unknown";
        this.room = "Unknown";
        setDate(date);
        setTime(time);
        setRoom(room);
    }

    public String getDate(){
        return date;
    }
    public String getTime(){
        return time;
    }
    public String getRoom(){
        return room;
    }

    public void setDate(String date){
        if (date != null && !date.isBlank()) {
            this.date = date;
        }
    }
    public void setTime(String time){
        if (time != null && !time.isBlank()){
            this.time = time;
        }
    }
    public void setRoom(String room){
        if (room != null && !room.isBlank()){
            this.room = room;
        }
    }

    public String displayinfo(){
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }

    @Override
    public String toString(){
        return displayinfo();
    }
}
