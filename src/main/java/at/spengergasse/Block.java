package at.spengergasse;

import java.util.Objects;

public class Block {
    private String material;
    private String color;

    public Block(String color, String material) {
        this.color = color;
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String toString() {
        return "material: " + this.material + " color: " + this.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(material, color);
        //return 1;
        //return color.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        Block b1 = (Block) obj;
        return b1.getMaterial().equals(this.material) && b1.getColor().equals(this.color);
        //return obj instanceof Block && ((Block) obj).getMaterial().equals(this.material) && ((Block) obj).getColor().equals(this.color);
    }
}



