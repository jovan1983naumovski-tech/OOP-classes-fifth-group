package oopprinciples.electronicDevice;

public class Laptop extends ElectronicDevice {

     boolean haveCdRom;
     boolean haveKeyboardWithNumPad;

    public Laptop(String name, String brand, String model, String color, int price, boolean haveCdRom, boolean haveKeyboardWithNumPad) {
        super(name, brand, model, color, price);
        this.haveCdRom = haveCdRom;
        this.haveKeyboardWithNumPad = haveKeyboardWithNumPad;
    }

    public Laptop() {
    }

    public void setHaveCdRom(boolean haveCdRom) {
        this.haveCdRom = haveCdRom;
    }

    public boolean getHaveCdRom() {
        return haveCdRom;
    }

    public void setHaveKeyboardWithNumPad(boolean haveKeyboardWithNumPad) {
        this.haveKeyboardWithNumPad = haveKeyboardWithNumPad;
    }

    public boolean getHaveKeyboardWithNumPad() {
        return haveKeyboardWithNumPad;
    }

    @Override
    public String unlockingDevice() {
        return "The laptop " + getBrand() + " " + getModel() + " is unlocked";
    }
}