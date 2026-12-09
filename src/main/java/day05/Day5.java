package day05;

import models.Day;
import util.FileHelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Day5 extends Day {

    private final String INPUT;

    public Day5(boolean practice) {
        super(5, -1, -1, practice);
        INPUT = FileHelper.readIntoString(INPUT_FILE_NAME);
    }

    public int part1() {

        HashMap<Integer, Integer> possibleOutcomes = new HashMap<>();
        List<Button> buttons = Arrays.stream(INPUT.split("!")).map(Button::new).toList();

        // How do I get all permutations of 3 buttons from this list. eh fuck it we'll iterate
        for (int i = 0; i < buttons.size(); i++) {
            Button button1 = buttons.get(i);

            for (int j = 0; j < buttons.size(); j++) {
                Button button2 = buttons.get(j);

                for (Button button3 : buttons) {
                    int val = push3ButtonsOrdered(button1, button2, button3);
                    possibleOutcomes.putIfAbsent(val, -1);
                }
            }
        }

        return possibleOutcomes.keySet().stream().mapToInt(n -> n).sum();
    }

    public int part2() {

        HashMap<Integer, Integer> possibleOutcomes = new HashMap<>();
        List<Button> buttons = Arrays.stream(INPUT.split("!")).map(Button::new).toList();

        // Start at 0
        recurseAndFillInMap(0, buttons, possibleOutcomes);

        // Go every direction with it. 6 buttons, so 6 directions. Hopefully at least 4 different nodes result
        // For each node, go 6 different directions
        // For all those nodes, do it again.
        // Once none of the node's nexts leads to a new node, stop exploring with that node

        // This should give us what we need! Do we need to use a node or can we use a hashmap? i bet a hashmap would let us
        // do what we need without having to create a whole nother class

        // TODO TARA remember to add in the safety feature to the button class

        return possibleOutcomes.keySet().stream().mapToInt(n -> n).sum();
    }

    public void recurseAndFillInMap(int start, List<Button> buttons, HashMap<Integer, Integer> map) {

        // Hopefully passing a map is pass-by-reference and not pass-by-value. Please Java don't let me down!

        // Base case: start is not new, so just cancel out of it
        if (map.containsKey(start)) return;
        else map.put(start, -1);

        // Recursive case:
        for (Button b : buttons) {
            String next = b.act(start + "");

            int nextValue = Integer.parseInt(next);

            if (nextValue > 9999) continue;
            recurseAndFillInMap(nextValue, buttons, map);
        }
    }

    public int push3ButtonsOrdered(Button b1, Button b2, Button b3) {
        return Integer.parseInt(b3.act(b2.act(b1.act("0"))));
    }
}

// It's easiest for me if we just do everything as string manipulation (as opposed to math with Integers)
// until we are forced to mathematize
class Button {

    char number;
    char number2;
    ButtonType buttonType;

    Button(String str) {

        if (str.equals("[bksp]")) {
            buttonType = day05.ButtonType.BACKSPACE;
        } else if (str.equals("[oct]")) {
            buttonType = day05.ButtonType.OCTAL;
        } else if (str.length() == 3) {
            buttonType = day05.ButtonType.APPEND;
            number = str.charAt(1);
        } else if (str.contains("*")) {
            buttonType = day05.ButtonType.MULTIPLY;
            number = str.charAt(2);
        } else if (str.contains("/")) {
            buttonType = day05.ButtonType.DIVIDE;
            number = str.charAt(2);
        } else if (str.contains("->")) {
            buttonType = day05.ButtonType.CHANGE;
            number = str.charAt(1);
            number2 = str.charAt(4);
        } else
            buttonType = day05.ButtonType.UNKNOWN;
    }

    public String act(String strToActOn) {

        switch (buttonType) {
            case BACKSPACE -> {
                return backspace(strToActOn);
            }
            case OCTAL -> {
                return octal(strToActOn);
            }
            case APPEND -> {
                return append(strToActOn);
            }
            case MULTIPLY -> {
                return multiply(strToActOn);
            }
            case DIVIDE -> {
                return divide(strToActOn);
            }
            case CHANGE -> {
                return change(strToActOn);
            }
            default -> {
                return "987654";
            }
        }
    }

    public String backspace(String start) {
        if (start.length() <= 1) return "0";
        return start.substring(0, start.length() - 1);
    }

    public String octal(String start) {
        if (start.isEmpty()) start = "0";
        int startInt = Integer.parseInt(start);
        return Integer.toOctalString(startInt);
    }

    public String append(String start) {
        if (start.equals("0") || start.isEmpty()) return number + "";
        return start + number;
    }

    public String multiply(String start) {
        if (start.isEmpty()) start = "0";
        int startInt = Integer.parseInt(start);
        int numberInt = Integer.parseInt(number + "");
        return "" + (startInt * numberInt);
    }

    public String divide(String start) {
        if (start.isEmpty()) start = "0";
        int startInt = Integer.parseInt(start);
        int numberInt = Integer.parseInt(number + "");
        return "" + (startInt / numberInt);
    }

    public String change(String start) {
        if (start.isEmpty()) start = "0";
        return start.replace(number, number2);
    }
}

enum ButtonType {
    UNKNOWN,
    APPEND,
    BACKSPACE,
    MULTIPLY,
    DIVIDE,
    CHANGE,
    OCTAL
}

//class OutcomeNode {
//
//    int value;
//    List<OutcomeNode> nextNodes = new ArrayList<>();
//
//    OutcomeNode(int value) {
//        this.value = value;
//    }
//}
