package day06;

import models.Day;
import util.FileHelper;

import java.util.*;

public class Day6 extends Day {

    private final String[] INPUT;

    public Day6(boolean practice) {
        super(6, 1567, 7, practice);
        INPUT = FileHelper.readIntoArray_String(INPUT_FILE_NAME, INPUT_NUM_LINES);
    }

    public int part1() {

        BiNodeGrid grid = new BiNodeGrid();

        // Parse input
        for (String line : INPUT) {

            int a = Integer.parseInt(line.split("-")[0]);
            int[] bs = Arrays.stream(line.split("-")[1].split(",")).mapToInt(Integer::parseInt).toArray();

            grid.addNode(a, bs);
        }

        return grid.findMiddleNode().value;
    }

    public int part2() {

        return -1;
    }
}

// Bidirectional and bisexual
class BiNode {

    int value;
    Set<BiNode> nexts = new HashSet<>();

//    BiNode north;
//    BiNode south;
//    BiNode west;
//    BiNode east;

    BiNode(int value) {
        this.value = value;
    }

    void print() {
        System.out.print("(" + value + ")");
    }

    void printNexts() {
        System.out.print("(" + value + ") is connected to ");
        for (BiNode next : nexts) {
            next.print();
            System.out.print(" ");
        }
        System.out.println();
    }

    void addNext(BiNode notThis) {
        nexts.add(notThis);
    }

    void sever() {
        nexts.forEach(node -> node.nexts.remove(this));
        nexts.clear();
    }

    int getValue() { return value; }
    int getCount() { return nexts.size(); }

    @Override
    public boolean equals(Object notThis) {
        return this.value == ((BiNode) notThis).getValue();
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

class BiNodeGrid {

    Set<BiNode> allNodes = new HashSet<>();
    BiNode[][] grid = new BiNode[45][45]; // I got 45 from peeking at the input. sqrt(2026) ~ 45

    BiNodeGrid() { }

    void addNode(int nodeValue, int[] nextValues) {

        allNodes.add(new BiNode(nodeValue));

        BiNode a = get(nodeValue);
        for (int v : nextValues) {
            allNodes.add(new BiNode(v));
            BiNode b = get(v);
            pair(a, b);
        }
    }

    BiNode get(int value) {
        Optional<BiNode> search = allNodes.stream().filter(node -> node.getValue() == value).findAny();
        return search.orElse(null);
    }

    void pair(BiNode a, BiNode b) {
        if (a == b) System.out.println("Houston what the fuck??");
        else {
            b.addNext(a);
            a.addNext(b);
        }
    }

    void print() {
        System.out.println("Printing grid...");
        for (BiNode n : allNodes) {
            n.printNexts();
            System.out.println();
        }
    }

    List<BiNode> getOuterNodes() {
        return allNodes.stream().filter(node -> node.getCount() < 4).toList();
    }

    List<BiNode> getInnerNodes() {
        return allNodes.stream().filter(node -> node.getCount() == 4).toList();
    }

    void removeOuterNodes() {

        // Start by just printing them
        System.out.println("Removing outer nodes ...");

        System.out.println("\nOuter nodes are: ");
        List<BiNode> outers = getOuterNodes();
        outers.forEach(BiNode::printNexts);

        // Then, go through all the outer nodes and remove all their connections
        outers.forEach(BiNode::sever);

        // Then, remove them from the allNodes list
        outers.forEach(allNodes::remove); // I would have used mySet.removeAll(outers), but IDE said it would work slowly because it's set-on-set violence

        // Then, for good measure, print the grid again :)
        print();
    }

    BiNode findMiddleNode() {

        while (allNodes.size() > 1) {
            removeOuterNodes();
        }

        return allNodes.stream().findFirst().get();
    }
}
