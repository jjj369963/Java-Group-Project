package Project;

public class PrjF1G7Item {

    private String name;
    private int size; 
    
    public PrjF1G7Item(String name, int size){
        this.name=name;
        this.size=size;
    }
    public PrjF1G7Item(){
    name = "";
    size = 0;
    }
    public String getName(){
        return name;
    }
    public int getSize(){
        return size;
    }
    public String toString(){
        return "Item Name: "+name+"\nItem Size: "+size+"cm^3";
    }               
}
