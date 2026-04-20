
package turing_machine;

import java.util.*;

public class Turing_Machine {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List <String> states = new ArrayList<>();       //Array list of states
        List <Character> alphabets = new ArrayList<>();     //Array list of alphabets
        List <Character> tape = new ArrayList<>();      //Array list for tape
        String transitions[][];     //Array of transitions
        //Decalre variables
        String string, start, accept, currentState;        
        int headPos;
        boolean accepted;
        
        //Input number of states
        System.out.println("Please enter number of states.");
        int numStates = scan.nextInt();
        scan.nextLine();    //Consume newline
        
        //Input each state & add it to array list
        for(int i=0; i<numStates; i++){
            System.out.print("Enter state number " + (i+1) +":");
            String state = scan.nextLine();
            states.add(state);
        }
        
        //Input number of alphabets
        System.out.println("\nPlease enter number of alphabets.");
        int numAlphabets = scan.nextInt();
        scan.nextLine();    //Consume newline
        
        //Input each alphabet & add it to array list
        for(int i=0; i<numAlphabets; i++){
            System.out.print("Enter alphabet number " + (i+1) +":");
            char alphabet = scan.nextLine().charAt(0);
            alphabets.add(alphabet);
        }
        
        //Input number of transitions
        System.out.println("\nPlease enter number of transitions.");
        int numTransitions = scan.nextInt();
        scan.nextLine();    //Consume newline
        transitions = new String[numTransitions][5];
        
        //Input each transition & add it to array list
        System.out.println("Enter transitions as follows: state,alphabet,updated state,updated alphabet,direction");
        for(int i=0; i<transitions.length; i++){
            System.out.print("Transition number " + (i+1) +":");
            String in[] = scan.nextLine().split(",");
            for(int j=0; j<in.length; j++){
                transitions[i][j] = in[j].trim();
            }
        }
        
        //Input string
        System.out.println("\nPlease enter string.");
        string = scan.nextLine();
        
        //Input start state
        System.out.println("\nPlease enter start state.");
        start = scan.nextLine();
        
        //Input accept state
        System.out.println("\nPlease enter accept state.");
        accept = scan.nextLine();
        
        //Initialize machine
        //Convert string into tape
        for(int i=0; i<string.length(); i++){
            char c = string.charAt(i);
            tape.add(c);
        }
        currentState = start;       
        headPos = 0;
        accepted = false;
        
        System.out.println("\nRunning Turing machine...");
        
        //Machine execution
        while(true){
            char alphabet;
            if(headPos < tape.size())
                alphabet = tape.get(headPos);
            else
                alphabet = ' ';
            
            boolean found = false;
            
            for(int i=0; i<transitions.length; i++){
                //Perform transition
                if(transitions[i][0].equals(currentState) && transitions[i][1].equals(String.valueOf(alphabet))){
                //Print transition
                    System.out.println("Current state: " + currentState + "| Current alphabet: " + alphabet + "| Updated alphabet: " + transitions[i][3] + "| Direction: " + transitions[i][4].toUpperCase() + "| Updated state: " + transitions[i][2]);

                    //Update state
                    currentState = transitions[i][2];

                    //Update tape
                    if(headPos < tape.size())
                        tape.set(headPos, transitions[i][3].charAt(0));     //Update alphabet at head position
                    else if(!transitions[i][3].equals(' '))
                        tape.add(transitions[i][3].charAt(0));      //Add new alphabet to tape

                    //Move head based on direction
                    if(transitions[i][4].equalsIgnoreCase("R")){        //Move to the right
                        headPos++;     //Increment head position
                        if(headPos >= tape.size())
                            tape.add(' ');      //Add blank space 
                    }
                    else if(transitions[i][4].equalsIgnoreCase("L")){       //Move to the left
                        headPos--;     //Decrement head position
                        if(headPos < 0){    //Add blank space at beggining
                            tape.add(0, ' ');
                            headPos = 0;
                        }
                    }

                    found = true;
                    break;
                }                
            }
            
            //Break if no transition found
            if(!found){
                System.out.println("No transition found for " + currentState + " and " + alphabet);
                break;
            }
            
            //Check if accept state is reached
            if(currentState.equals(accept)){
                accepted = true;
                break;
            }    
        }
        
        //Print final state and decision
        if(accepted)
            System.out.println("\nDecision: accepted");
        else
            System.out.println("\nDecision: rejected");
    }        
}
