import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JOptionPane;

public class password {

    public static void main(String[] args) {
        //Declaring the password vaules
        String lower= "abcdefghijklmnopqrstuvwxyz";
        String Upper= "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits="0123456789";
        String symbols="!@#$%^&*()-_+=<>";
    
        //Converting the string to list
        List<Character>passlist= new ArrayList<>();
        for(char c:lower.toString().toCharArray()){
            passlist.add(c); 
        }
        for(char c:Upper.toString().toCharArray()){
            passlist.add(c); 
        }
        for(char c:digits.toString().toCharArray()){
            passlist.add(c); 
        }for(char c:symbols.toString().toCharArray()){
            passlist.add(c); 
        }
        // Shuffling the list
        Collections.shuffle(passlist);

        // Converting List to String
        StringBuilder finalpass=new StringBuilder();
        for(char c: passlist){
            finalpass.append(c);
        }

       // allowing the user to enter the lentgh of the password
       // and to make sure the password is more than 8
        int length=0;
       while ( length <8||length>16){
        String lengthString;
        lengthString = JOptionPane.showInputDialog(null,
        "How long do you want your password to be;"+
        "\n (it must be between 8 and 16 characters)");
        length=Integer.parseInt(lengthString);
    }
      
        // randomly generating the index of password from shuffled password 
        SecureRandom random= new SecureRandom();
        int num=random.nextInt(finalpass.length()-length);

        //generating the final password
        String password= finalpass.substring(num,num+length);
        JOptionPane.showMessageDialog(null,"The generated password is : "+ password);

    }

}