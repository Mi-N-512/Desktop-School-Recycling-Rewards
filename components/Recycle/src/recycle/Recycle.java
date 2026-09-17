/* Joshua Daniels 06 May 2021  


 */
package recycle;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Recycle {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String schName = "";
        String ans = "";
        String ans2 = "";
        String codeF = "";
        String answer = "";
        
        double noPaper = 0.0;
        double noGlass = 0.0;
        double noPlas = 0.0;
        double big = 0.0;
        double small = 0.0;
        
        int reward = 0;
        int codeInt = 0;
        int schCount = 0;
        int rewMon = 0;
        
        do{
        
        schName = JOptionPane.showInputDialog("Please enter the school's name:");
        noPaper = Double.parseDouble(JOptionPane.showInputDialog("Please enter the amount of paper collected:"));
        noGlass = Double.parseDouble(JOptionPane.showInputDialog("Please enter the amount of glass collected:"));
        noPlas = Double.parseDouble(JOptionPane.showInputDialog("Please enter the amount of plastic collected:"));
        codeInt = Integer.parseInt(JOptionPane.showInputDialog("Enter a whole number:"));
        answer = JOptionPane.showInputDialog("READ (R)"
                + "\nPAYBACK (P)"
                + "\nEXIT (X)");

                

        schCount ++;
        
            codeF = Code(codeInt, schName, big, small);
            
            if (noPaper > noGlass && noPaper > noPlas) 
            {
                big  = noPaper;
                if (noGlass > noPlas) 
                {
                    small = noPlas;
                }else 
                {
                    small = noGlass;
                }
            }else 
            {
                if (noGlass > noPaper && noGlass > noPlas) 
                {
                    big = noGlass;
                    if (noPaper > noPlas) 
                    {
                        small = noPlas;
                    } else 
                    {
                        small = noPaper;
                    }
                } else 
                {
                    big = noPlas;
                    if (noGlass > noPaper) 
                    {
                        small = noPaper;
                    } else 
                    {
                        small = noGlass;
                    }
                }
            }
        
        reward = Payback(noPaper, noGlass, noPlas); 
        
        if (reward == 3) 
            {
                 rewMon = 1000;
            }else 
            {
                if (reward == 2) 
                {
                    rewMon = 750;
                }else 
                {
                    if (reward == 1) 
                    {
                    rewMon = 500;    
                    }else 
                    {
                     rewMon = 0;   
                    }
                }
            }
            
            
            switch(answer)
                {
                    case "R": 
                    case "r": 
                              System.out.println(schName + "'s code is " + codeF);
                              System.out.println("The amount of schools: " + schCount);
                        break;
                    case "P":
                    case "p": 
                              System.out.println("SCHOOL \t \t RATING "
                                      + "\n" + schName 
                                      +"\t \t " + reward + " = R" + rewMon);
                        break;
                    case "E":
                    case "e": 
                        break;
                    default: JOptionPane.showMessageDialog(null, "Please pick R, P or X");
                }
            
        do{
        ans = JOptionPane.showInputDialog("Is there another school's data to input?(Y/N)");
            if (ans.equalsIgnoreCase("Y")) 
            {
                ans = "Y";
            } else 
            {
                if (ans.equalsIgnoreCase("N"))
                {
                    ans = "N";
                } else 
                {
                    JOptionPane.showMessageDialog(null, "Please enter Y/N");
                }
            }
        }while(ans != "N" && ans != "Y");
        
                
        
        }while(ans.equalsIgnoreCase("Y"));
        
        /*
        codeF = Code(codeInt, schName, big, small);
        System.out.println(schName + "'s code is " + codeF);
        reward = Payback(noPaper, noGlass, noPlas);
        System.out.println(schName + "'s reward for their litter collected is " + reward);
        System.out.println("The amount of schools: " + schCount);
*/
    }
    
    public static String Code(int codeInt2, String schName2, double big2, double small2)
    {
        char sCode = ' ';
        double rNum = 0.0;
        String codeF = "";
        
        sCode = schName2.charAt(codeInt2);
        rNum = (int) (Math.random() * (big2 - small2) + small2);
        
        codeF = sCode + "" + rNum;        
        
        return codeF;
    }
    
    public static int Payback(double noPaper2, double noGlass2, double noPlas2)
    {
        int rew = 0;
        
        
        
        if (noPaper2 >= 100.0 && noGlass2 >= 100.0 && noPlas2 >= 100.0) 
        {
            rew = 3;
        }else 
        {
            if (noPaper2 >= 100.0 && noGlass2 >= 100.0) 
            {
                rew = 2;
            } else 
            {
                if (noPaper2 >= 100.0 && noPlas2 >= 100.0) 
                {
                rew = 2;
                } else 
                {
                    if (noGlass2 >= 100.0 && noPlas2 >= 100.0) 
                    
                    {
                      rew = 2;  
                    }else 
                    {
                        if (noPaper2 >= 100.0) 
                        {
                            rew = 1;
                        }else
                        {
                            if (noGlass2 >= 100.0) 
                            {
                                rew = 1;
                            }else
                            {
                                if (noPlas2 >= 100.0) 
                                {
                                    
                                } else 
                                {
                                    rew = 0;
                                }
                            }
                        }
                               
                    }
                    
                }
            }
        }
        
        
        return rew;
    }
    
    
}
