/*Gary Blieden 13 May Recycle Gr 11 - 5
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package recyclegr1152021;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class RecycleGr1152021 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String scNameStr = "";
        double money = 0.0;
        String paperStr = "";
        double paper = 0.0;
        int payB = 0;
        String glassStr = "";
        double glass = 0.0;
        String plasticStr = "";
        double plastic = 0.0;
        String ans = "";
        int lenSc = 0;
        String ccode = "";
        do
        {
        ans = JOptionPane.showInputDialog("MENU"
                + "\n\n1. Read the school's data"
                + "\n2. Calculate the school's Payback"
                + "\n3. Exit the Program");
        switch(ans)
        {
            case "1":scNameStr = JOptionPane.showInputDialog("Enter school name");
                    paperStr = JOptionPane.showInputDialog("Enter paper amount");
                    glassStr = JOptionPane.showInputDialog("Enter glass amount");
                    plasticStr = JOptionPane.showInputDialog("Enter plastic amount");
                    paper = Double.parseDouble(paperStr);
                    glass = Double.parseDouble(glassStr);
                    plastic = Double.parseDouble(plasticStr);
                    lenSc = scNameStr.length();
                    ccode = code (scNameStr, paper, glass, plastic);
                break;
                case"2": payB = payback (paper, glass, plastic);
                if (payB == 3)
                {
                    money = 1000.0;
                }else { if (payB == 2)
                {
                    money = 750.0;
                }else { if (payB == 1)
                {
                    money = 500;
                }else {
                    money = 0;
                }
                    
                }
                    
                }
                        JOptionPane.showMessageDialog(null, ccode + " with "
                                + "a rating of "+ payB + " will get payback R"+ money);
                    break;
                case "3":
                    break;
                default:JOptionPane.showMessageDialog(null,"Ho hum, can't you"
                        + " read, I said a number between 1 and 3");
        }
        }while(!ans.equalsIgnoreCase("3"));
       
    }
   public static String code (String nm, double pap, double gs, double pl)
   {
       double big = 0;
       double diff = 0;
       double small = 0.0;
       int lennm = 0;
       double rdNum = 0;
       char let = ' ';
       int rNumSc = 0;
       lennm= nm.length();
       rNumSc = (int)(Math.random()*(lennm-1)+1 );
       let = nm.charAt(rNumSc);
       if(pap>gs && pap > pl)
       {
           big = pap;
       }else {if (gs > pap && gs > pl)
       {
           big = gs;
       }else {
           big = pl;
           
       }
           
       }
     if(pap<gs && pap < pl)
       {
           small = pap;
       }else {if (gs < pap && gs < pl)
       {
           small = gs;
       }else {
           small = pl;
       }
           
       }
       diff = big - small;
       rdNum = Math.round((Math.random()*diff - small))/ 10.0;
       return "" + let +rdNum;
   }
   public static int payback (double pap, double gs, double pl)
   {
       int pb = 0;
       if ((pap >= 100 || gs >= 100 || pl >= 100)&&(pap < 100 || gs < 100 || pl< 100))
       {
           pb = 1;
       }else { if (pap >= 100 && gs >= 100 && pl >= 100)
       {
           pb = 3;
       }else { if ((pap>=100 && gs >= 100)||(pap >= 100 && pl >= 100)||(gs>=100 && pl >= 100))
       {
           pb = 2;
       }else {
           pb = 0;
       }
           
       }
           
       }
       return pb;
   }
}
