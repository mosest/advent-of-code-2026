package day06;

import models.Day;
import util.FileHelper;

import java.util.*;
import java.util.stream.Collectors;

public class Day6 extends Day {

    private final String[] INPUT;

    public Day6(boolean practice) {
        super(6, 1567, 7, practice);
        INPUT = FileHelper.readIntoArray_String(INPUT_FILE_NAME, INPUT_NUM_LINES);
    }

    public int part1() {

        // Key = node, Value = nodes you can get to from it
        // I would have just made it a node-to-count map but I have to worry about distincts (ugh)
        HashMap<Integer, Set<Integer>> map = new HashMap<>();

        // Parse input
        for (String line : INPUT) {

            int a = Integer.parseInt(line.split("-")[0]);
            Set<Integer> bs = Arrays.stream(line.split("-")[1].split(",")).map(Integer::parseInt).collect(Collectors.toSet());

            // First handle a
            if (map.containsKey(a) == false) {
                map.put(a, bs);
            } else {
                map.get(a).addAll(bs);
            }

            // Then handle all the bs
            for (int b : bs) {
                if (map.containsKey(b) == false) {
                    Set<Integer> s = new HashSet<>();
                    s.add(a);
                    map.put(b, s);
                } else {
                    map.get(b).add(a);
                }
            }
        }

        // Now traverse the weird structure we just made.
        // I just need to find one that ... has the most connections? Maybe?

        // So then, we would need a map where key is node, value is COUNT of connections? I guess I could try it...
        // I don't want to build a node map unless i have to. But i also feel like if i cut a corner here they'll
        // make me regret it in part 2

        // Get max value and return key pertaining to it
        int mostBeautifulKey = -1;
        int max = -1;

        for (Integer key : map.keySet()) {
            Set<Integer> v = map.get(key);

            max = Math.max(max, v.size());
            if (max == v.size())
                mostBeautifulKey = key;
        }

        // Commented out because it was a bad idea

        // Hmm... what if you spit out all the ones that have the most connections? I can do a little trial and error
//        for (Integer key : map.keySet()) {
//            Set<Integer> v = map.get(key);
//            if (max == v.size()) System.out.println("A good candidate is: " + key);
//        }

        // New plan:
        // Clearly this actually does make a grid, so let's see.
        // The ones with 2 connections are corner pieces. There should be 4.
        // The ones with 3 connections are edge pieces. If you count all these, then divide by 4, you'll see the
        //      side length of the grid (ASSUMPTION ALERT: is it a square? who knows?).
        // Then, divide side length by 2 to get the "middle".

        // Then... then what? then what? then what? I have the middle.
        // I guess I can figure out which ones are actual side pieces if they connect to another 3er and not a 4er
        // And I can get the row right inside the edge if I build all the 4ers that were connected to 3ers.
        // This is feeling a lot like that coding puzzle I did in high school where you terraform Mars

        return mostBeautifulKey;
    }

    public int part2() {

        return -1;
    }
}
