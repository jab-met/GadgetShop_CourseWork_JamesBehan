public class MP3 extends Gadget {
    private int memory;

    public MP3(String model, double price, int weight, String size, int memory) {
        super(model, price, weight, size);
        this.memory = memory;
    }

    public int getMemory() { return memory; }

    public void downloadMusic(int size) {
        if (size <= memory) {
            memory -= size;
            System.out.println("Downloaded music of size " + size + "MB");
        } else {
            System.out.println("Not enough memory to download music.");
        }
    }

    public void deleteMusic(int size) {
        memory += size;
        System.out.println("Deleted music of size " + size + "MB");
    }

    @Override
    public String toString() {
        return "MP3{model='" + getModel() + "', memory=" + memory + "MB}";
    }

    @Override
    public void display() {
        System.out.println("MP3");
        super.display();
        System.out.println("Available memory=" + memory + "MB");
    }
}