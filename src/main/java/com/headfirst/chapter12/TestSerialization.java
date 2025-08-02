package com.headfirst.chapter12;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class TestSerialization {
    public static void main(String[] args) throws IOException {
        GameCharacter character1 = new GameCharacter(50, "Elf", List.of("bow", "sword", "dust"));
        GameCharacter character2 = new GameCharacter(200, "Troll", List.of("hands", "bare hands", "big ax"));
        GameCharacter character3 = new GameCharacter(120, "Magician", List.of("spells", "invisibility"));
/*
            FileOutputStream fileStream = new FileOutputStream("MyGame.txt");
            ObjectOutputStream os = new ObjectOutputStream(fileStream);
            os.writeObject(character1);
            os.writeObject(character2);
            os.writeObject(character3);
            os.close();
*/
        try {
            FileWriter writer = new FileWriter("MyGame.txt");
            writer.write(character1.getType());
            writer.write(character3.getType());
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}

