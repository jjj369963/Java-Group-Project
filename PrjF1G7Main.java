package Project;

import java.util.Scanner;

public class PrjF1G7Main {

    private static final int MAX_STORAGE = 20;
    private static final int CABINET_CAPACITY = 1000000;
    private static PrjF1G7Storage[] storages = new PrjF1G7Storage[MAX_STORAGE];
    private static int numOfStorages = 0;
    private static int usedCabinetSpace = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("============ CABINET STORAGE SYSTEM MENU ============");
            System.out.println("1. Add Storage Box");
            System.out.println("2. Add Items into Storage Box");
            System.out.println("3. View Items in Storage Boxes");
            System.out.println("4. Remove Items from Storage Boxes");
            System.out.println("5. Exit");
            System.out.println("====================================================");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            while (choice < 1 || choice > 5) {
                System.out.print("Invalid choice! Please enter 1 - 5: ");
                choice = input.nextInt();
            }
            input.nextLine();
            System.out.println("====================================================");

            switch (choice) {
                case 1:
                    addStorageBox(input);
                    break;
                case 2:
                    addItemToBox(input);
                    break;
                case 3:
                    viewAllStorageBoxes();
                    break;
                case 4:
                    removeItemFromBox(input);
                    break;
                case 5:
                    System.out.println("Exiting program... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        input.close();
    }

    private static void addStorageBox(Scanner input) {
        if (numOfStorages >= MAX_STORAGE) {
            System.out.println("No more space to add new storage boxes!");
            return;
        }

        System.out.print("Enter storage box label: ");
        String label = input.nextLine();
        while(label.isEmpty()){
            System.out.println("Label cannot be empty");
            System.out.print("Enter storage box label: ");
            label=input.nextLine();
        }

        for (int i = 0; i < numOfStorages; i++) {
            if (storages[i].getLabel().equals(label)) {
                System.out.println("A storage box with this label already exists!");
                return;
            }
        }

        System.out.print("Enter storage box capacity (cm^3): ");
        int capacity =input.nextInt();
        while (capacity<=0) {
            System.out.print("Please enter a valid number【greater than 0】: ");
            capacity=input.nextInt();
        }
        input.nextLine();

        if (usedCabinetSpace + capacity > CABINET_CAPACITY) {
            System.out.println("Not enough space in cabinet to add this box!");
            return;
        }

        storages[numOfStorages] = new PrjF1G7Storage(label, capacity);
        numOfStorages++;
        usedCabinetSpace += capacity;
        System.out.println("Storage box '" + label + "' added successfully!");
    }

    private static void addItemToBox(Scanner input) {
        if (numOfStorages == 0) {
            System.out.println("No storage boxes available! Please add one first.");
            return;
        }

        System.out.print("Enter item name: ");
        String itemName = input.nextLine();

        System.out.print("Enter item size (cm^3): ");
        int itemSize = input.nextInt();
        while (itemSize <=0) {
            System.out.print("Please enter a valid number【greater than 0】: ");
            itemSize=input.nextInt();
        }
        input.nextLine();

        System.out.println("Available storage boxes:");
        for (int i = 0; i < numOfStorages; i++) {
            System.out.println((i + 1) + ". " + storages[i].getLabel() +
        " (Remaining: " + storages[i].getLeftCapacity() + " cm^3)");
        }

        System.out.print("Choose storage box from (1-" + numOfStorages + "): ");
        int choice = input.nextInt();

        while (choice < 1 || choice > numOfStorages) {
            System.out.print("Invalid choice! Please enter between 1 and " + numOfStorages + ": ");
            choice = input.nextInt();
        }
        input.nextLine();

        PrjF1G7Item newItem = new PrjF1G7Item(itemName, itemSize);
        storages[choice - 1].addItem(newItem);
    }

    private static void viewAllStorageBoxes() {
        if (numOfStorages == 0) {
            System.out.println("No storage boxes have been added yet.");
            return;
        }

        System.out.println("============ CABINET OVERVIEW =============");
        System.out.println("Cabinet Capacity: " + CABINET_CAPACITY + " cm^3 | Used: "
        + usedCabinetSpace + " cm^3 | Remaining: "
        + (CABINET_CAPACITY - usedCabinetSpace) + " cm^3");

        for (int i = 0; i < numOfStorages; i++) {
              System.out.println("====================================================");
              storages[i].displayItems();
        }
        System.out.println("====================================================");
    }

    private static void removeItemFromBox(Scanner input){
       if (numOfStorages == 0) {
        System.out.println("No storage boxes available! Please add one first.");
        return;
    }

    System.out.println("Available storage boxes:");
    for (int i = 0; i < numOfStorages; i++) {
        System.out.println((i + 1) + ". " + storages[i].getLabel()
                + " (Items: " + storages[i].getNumOfItem() + ")");
    }

    System.out.print("Choose storage box to remove an item from (1-" + numOfStorages + "): ");
    int choice = input.nextInt();

    while (choice < 1 || choice > numOfStorages) {
        System.out.print("Invalid choice! Please enter 1 - " + numOfStorages + ": ");
        choice = input.nextInt();
    }
    input.nextLine();

    PrjF1G7Storage box = storages[choice - 1];

    if (box.checkStatusIfEmpty()) {
        System.out.println("This storage box is empty.");
        return;
    }

    System.out.println("Items in '" + box.getLabel() + "':");
    box.displayItems();

    System.out.print("Enter the exact item name to remove: ");
    String itemName = input.nextLine();

    boolean removed = box.removeItem(itemName);

    if (!removed) {
        System.out.println("Failed to remove item '" + itemName + "'. Make sure the name matches exactly.");
    }
    }
}

