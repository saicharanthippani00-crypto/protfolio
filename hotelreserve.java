import java.util.*;
public class hotelreserve{
static ArrayList<roomt2>rooms = new ArrayList<>();
public static void Addrooms(){
    rooms.add(new roomt2(101, "standard"));
    rooms.add(new roomt2(102, "Deluxe"));
    rooms.add(new roomt2(103, "standard"));
    rooms.add(new roomt2(104,"deluxe"));
    rooms.add(new roomt2(105, "standard"));
}
public static void displayrooms(){
    for(roomt2 room:rooms){
    room.displayRoom();
    }
}
public static void Bookroom(int roomNumber){
    for(roomt2 room:rooms){
    if(room.roomNumber == roomNumber){
        if(!room.isBooked){
            room.isBooked = true;
            System.out.println("ROOM BOOKED SUCESSFULLY");
            payment();
        }
        else{
            System.out.println("room already booked");
        }
    }
    return;
    }
    System.out.println("ROOM NOT FOUND");
}
public static void cancelBooking(int roomNumber){
    for(roomt2 room:rooms){
        if(room.roomNumber == roomNumber){
            if(room.isBooked){
                room.isBooked = false;
                System.out.println("BOOKING CANCELLED");
            }
            else{
                System.out.println("ROOM IS NOT BOOKED");
            }
        }
        return;
    }
    System.out.println("ROOM NOT FOUND");
}
public static void payment(){
    System.out.println("PAYMENT DONE SUCESS FULLY");
}
 public static void main(Stirng[] args){
    Scanner sc = new Scanner(System.in);
    Addrooms();
    while(true){
        System.out.println("\n---------------------HOTEL RESERVATION-------------------");
        System.out.println("1)VIEW ROOMS");
        System.out.println("2)BOOK ROOM");
        System.out.println("3)CANCEL ROOMS");
        System.out.println("4)EXIT");
        System.out.println("ENTER THE CHOICE");
        int choice = sc.nextInt();
        switch(choice){
            case 1:
            displayrooms();
            break;
            case 2:
            System.out.println("ENTER THE ROOM NUMBER");
            int roomNum = sc.nextInt();
            Bookroom(roomNum);
            break;
            case 3:
            System.out.println("CANCEL ROOMS");
            int cancelNo = sc.nextInt();
            cancelBooking(cancelNo);
            break;
            case 4:
            System.out.println("THANK U");
            System.out.println("EXIT");
            System.exit(0);
            default:
            System.out.println("invalid - choice");
        }

    }
}
}