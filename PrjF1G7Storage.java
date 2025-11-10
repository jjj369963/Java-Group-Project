package Project;

public class PrjF1G7Storage
{
    private String label;
    private int capacity;
    private int usedCapacity;
    private int numOfItem;
    private PrjF1G7Item[] items;
    private static final int maxItems = 30;

    public PrjF1G7Storage(String l, int c){
        this.label=l;
        this.capacity=c;
        this.usedCapacity = 0;
        this.numOfItem=0;
        this.items = new PrjF1G7Item[maxItems];
        }
    
    public String getLabel(){
        return label;
    }
    public int getCapacity() {
        return capacity;
    }
    public int getUsedCapacity() {
        return usedCapacity;
    }
    public int getNumOfItem(){
        return numOfItem;
    }
    public int getLeftCapacity() {
        return capacity - usedCapacity;
    }
    public boolean checkStatusIfFull(){
        if (getLeftCapacity()==0|| numOfItem>=maxItems){
            return true;
        }
        else{
            return false;
        }
    }
     public boolean checkStatusIfEmpty(){
        if (numOfItem==0){
            return true;
        }
        else{
            return false;
        }
    }
    public boolean addItem(PrjF1G7Item newItem) {
        if (newItem == null) {
            System.out.println("Please add a valid item!");
            return false;
        }
        if (checkStatusIfFull()) {
            System.out.println("Storage box is full now! Cannot add " + newItem.getName());
            return false;
        }
        if (newItem.getSize() > getLeftCapacity()) {
            System.out.println("Not enough space for " + newItem.getName());
            return false;
        }
        items[numOfItem] = newItem;
        numOfItem++;
        usedCapacity += newItem.getSize();
        System.out.println("Added "+newItem.getName()+" ("+newItem.getSize()+" cm^3) "+"to storage box named "+label);
        return true;
    }
    public boolean removeItem(String name) {
    if (checkStatusIfEmpty()) {
        System.out.println("Storage box named "+label+" is empty!");
        return false;
    }

    for (int i = 0; i < numOfItem; i++) {
        if (items[i].getName().equals(name)) {
            usedCapacity -= items[i].getSize();
            numOfItem--;
            items[i] = items[numOfItem]; 
            items[numOfItem] = null;
            System.out.println("Removed item: "+name+" from "+label);
            return true;
        }
    }
    System.out.println("Item "+name+" not found in "+label);
    return false;
    }
    public String toString(){
        return "Storage: "+label+"\nCapacity: " + capacity +"cm^3"+"\nUsed: "+ usedCapacity +"cm^3"+"\nLeft: " + getLeftCapacity() +"cm^3"+"\nItems: " + numOfItem;
    }
    public void displayItems() {
        System.out.println(toString());
        if (checkStatusIfEmpty()) {
            System.out.println("No items stored in storage box named "+label);
            return;
        }
        for (int i = 0; i < numOfItem; i++) {
            System.out.println((i + 1) + ". " + items[i].toString());
        }
    }   
}
  