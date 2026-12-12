import java.io.*;
public class swica3
{

public static void main(String args[ ])throws IOException
{
char ch;

System.out.print("TO DISPLAY VIBGYOR:");
 ch=(char)System.in.read();
  
      switch(ch)
      {
    
        
        case 'A':System.out.println("VIOLET");
         break;
        case 'B':System.out.println("INDIGO");
         break;
        case 'C':System.out.println("BLUE");
         break;
        case 'D':System.out.println("GREEN");
         break;
        case 'E':System.out.println("YELLOW");
         break;
        case 'F':System.out.println("ORANGE");
         break;
        case 'G':System.out.println("RED");
         break;
        

       default:System.out.println("enter in b/w A-G");
     }
 
}
}