package at.spengergasse;

import java.util.HashSet;
import java.util.Set;

public class Main {
    static void main() {
        Set<Block> inventory = new HashSet<>();

        Block b1 = new Block( "Gray", "Stone");
        Block b2 = new Block( "Gray", "Stone");
        Block b3 = new Block("Black", "Stone");
        Block b4 = new Block("Brown", "Wood");

        inventory.add(b1);
        inventory.add(b2);
        inventory.add(b3);
        inventory.add(b4);

        System.out.println(inventory.size());
        System.out.println(inventory);

    }
}
