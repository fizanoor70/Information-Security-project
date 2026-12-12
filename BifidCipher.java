package CipherProject;

import java.util.Scanner;
import java.awt.Point;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BifidCipher {

   public static void main(String[] aArgs) {
      Scanner sc=new Scanner (System.in);
      System.out.print("Enter your Message: ");
      String message=sc.nextLine().toUpperCase().replace(" ","");
        System.out.print("Enter your Key: ");
           String key=sc.nextLine().toUpperCase().replace(" ","");
           key=key.replace("J","I");
           Bifid bifid=new Bifid(5,key);
           
           String encrypted=bifid.encrypt(message);
             System.out.println("Encrypted text:" +encrypted);
             String decrypted=bifid.decrypt(encrypted);
            System.out.println("Decrypted text:" +decrypted);
            sc.close();

   }  
}
   
final class Bifid {
   
   public Bifid(int aN, String aText) {
      String alphabet = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
StringBuilder keyText = new StringBuilder();
for (char ch : aText.toCharArray()) {
    if (keyText.indexOf(String.valueOf(ch)) == -1) {
        keyText.append(ch);
    }
}
for (char ch : alphabet.toCharArray()) {
    if (keyText.indexOf(String.valueOf(ch)) == -1) {
        keyText.append(ch);
    }}
      grid = new char[aN][aN];         
      int row = 0;
      int col = 0;       
      for ( char ch : keyText.toString().toCharArray() ) {
          grid[row][col] = ch;
          coordinates.put(ch, new Point(row, col) );
          col += 1;
          if ( col == aN ) {
            col = 0;
            row += 1;
           }
       }
      
       if ( aN == 5 ) {
           coordinates.put('J', coordinates.get('I'));
       }
   }  
   
   public String encrypt(String aText) {      
      List<Integer> rowOne = new ArrayList<Integer>();
      List<Integer> rowTwo = new ArrayList<Integer>();
      for ( char ch : aText.toCharArray() ) {
         Point coordinate = coordinates.get(ch);
         rowOne.add(coordinate.x);
         rowTwo.add(coordinate.y);
       }
        
       rowOne.addAll(rowTwo);
       StringBuilder result = new StringBuilder();
       for ( int i = 0; i < rowOne.size() - 1; i += 2 ) {
          result.append(grid[rowOne.get(i)][rowOne.get(i + 1)]);
       }
       return result.toString();
   }
   
   public String decrypt(String aText) {
      List<Integer> row = new ArrayList<Integer>();
      for ( char ch : aText.toCharArray() ) {
         Point coordinate = coordinates.get(ch);
          row.add(coordinate.x);
          row.add(coordinate.y);
      }
      
      final int middle = row.size() / 2;
      List<Integer> rowOne = row.subList(0, middle);
      List<Integer> rowTwo = row.subList(middle, row.size());
      StringBuilder result = new StringBuilder();
      for ( int i = 0; i < middle; i++ ) {
         result.append(grid[rowOne.get(i)][rowTwo.get(i)]);
      }
      return result.toString();
   }
   private char[][] grid;
   private Map<Character, Point> coordinates = new HashMap<Character, Point>();
   
}
