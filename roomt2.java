import java.util.*;
public class roomt2{
    int roomNumber;
    String caste;
    Boolean isBooked;
    public roomt2(int roomNumber,String caste){
        this.roomNumber = roomNumber;
        this.caste = caste;
        this.isBooked = false;
    }
public void displayRoom(){
System.out.println("Room-No"+roomNumber);
System.out.println("caste"+caste);
System.out.println("avalibale"+isBooked);
}
}