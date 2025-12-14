package aaa;

import java.util.*;

public class Nfa {

    public static boolean acceptsAB(String input) {

        Map nfa = new HashMap();

        
        Map trans0 = new HashMap();
        trans0.put('a', new int[]{0, 1});
        trans0.put('b', new int[]{0});
        nfa.put(0, trans0);

        
        Map trans1 = new HashMap();
        trans1.put('a', new int[]{1});
        trans1.put('b', new int[]{2});
        nfa.put(1, trans1);

        
        Map trans2 = new HashMap();
        trans2.put('a', new int[]{2});
        trans2.put('b', new int[]{2});
        nfa.put(2, trans2);

        int startState = 0;
        int acceptState = 2;

        LinkedList queue = new LinkedList();
        queue.add(new int[]{startState, 0});

        while (queue.size() > 0) {
            int[] current = (int[]) queue.removeFirst();
            int state = current[0];
            int index = current[1];

            if (index == input.length() && state == acceptState) {
                return true;
            }

            if (index < input.length()) {
                char symbol = input.charAt(index);

                Map transitions = (Map) nfa.get(state);
                if (transitions.containsKey(symbol)) {
                    int[] nextStates = (int[]) transitions.get(symbol);
                    for (int i = 0; i < nextStates.length; i++) {
                        queue.add(new int[]{nextStates[i], index + 1});
                    }
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        System.out.println("Input: aab");
        System.out.println(acceptsAB("aab") ? "Accepted" : "Rejected");

        System.out.println("\nInput: bbaa");
        System.out.println(acceptsAB("bbaa") ? "Accepted" : "Rejected");
    }
}
