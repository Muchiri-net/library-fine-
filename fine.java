/*
Muchiri Kelvin Nyagia
 J77-10559-2024
 A program to calculate library fine
 */
import java.util.Scanner;
public class fine{
    public static void main(String[] args) {
        String bookID;
        int dueDate,returnDate,daysOverdue,fineRate,fineAmount;

        Scanner scanner = new Scanner(System.in);
        // prompt user for input
        System.out.println("Enter the bookID");
         bookID=scanner.nextLine();

        System.out.println("Enter the dueDate");
        dueDate = scanner.nextInt();

        System.out.println("Enter the returnDate");
         returnDate = scanner.nextInt();

//calculate days overdue
daysOverdue =returnDate-dueDate;
if (daysOverdue<0){
    daysOverdue=0; // if book is returned before due date
}
//fine rate calculation

if (daysOverdue ==0) {
    fineRate=0;
}
else if (daysOverdue<=7){
    fineRate=20;
}
else if (daysOverdue>=8 && daysOverdue<=14){
    fineRate=50;
}
else{
    fineRate=100;

}
fineAmount=fineRate*daysOverdue;

System.out.println("*****LIBRARY FINE DETAILS*****");
System.out.println("BookID:"+bookID);
System.out.println("Due Date:"+dueDate);
System.out.println("ReturnDate:"+returnDate);
System.out.println("Days Overdue:"+daysOverdue);
System.out.println("FineRate:"+fineRate);
System.out.println("FineAmount:"+fineAmount);
scanner.close();
    }
}