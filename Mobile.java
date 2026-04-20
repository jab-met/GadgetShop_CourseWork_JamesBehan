public class Mobile extends Gadget {
    private int credit;
    
    public Mobile(String model, double price, int weight, String size, int credit) {
        super(model, price, weight, size);
        this.credit = credit;
    }

    public int getCredit() { return credit; }

    public void addCredit(int amount) {
        if (amount > 0) {
            credit += amount;
        } else {
            System.out.println("Enter a positive amount.");
        }
    }

    public void makeCall(String phoneNumber, int duration) {
        if (duration <= credit) {
            System.out.println("Calling " + phoneNumber + " for " + duration + " minutes.");
            credit -= duration;
        } else {
            System.out.println("Insufficient credit to make the call.");
        }
    }

    @Override
    public String toString() {
        return "Mobile{model='" + getModel() + "', credit=" + credit + "}";
    }

    @Override
    public void display() {
        System.out.println("Mobile");
        super.display();
        System.out.println("Credit=" + credit + " minutes");
    }
}