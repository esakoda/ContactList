import java.util.ArrayList;
import java.util.Scanner;

public class ContactList {
    ArrayList<Person> contacts;

    public ContactList(){
        contacts = new ArrayList<Person>();
    }

    public ArrayList<Person> getContacts(){
        return contacts;
    }

    public void addContact(Person person){
        contacts.add(person);
    }

    public void printContacts(){
        for (int i = 0; i < contacts.size(); i++){
            System.out.println(contacts.get(i));
        }
    }

    public void sort(int sortBy){
        Person placeHolder;
        int n = contacts.size();
        if (sortBy == 0){
            for(int pass = 0; pass < n-1; pass++) {
                for(int comp = 0; comp < n-1-pass; comp++){
                    if (contacts.get(comp).getFirstName().compareTo(contacts.get(comp + 1).getFirstName()) > 0){
                        placeHolder = contacts.get(comp);
                        contacts.set(comp, contacts.get(comp + 1));
                        contacts.set(comp + 1, placeHolder);
                    }
                }
            }
        }
        else if (sortBy == 1){
            for(int pass = 0; pass < n-1; pass++) {
                for(int comp = 0; comp < n-1-pass; comp++){
                    if (contacts.get(comp).getLastName().compareTo(contacts.get(comp + 1).getLastName()) > 0){
                        placeHolder = contacts.get(comp);
                        contacts.set(comp, contacts.get(comp + 1));
                        contacts.set(comp + 1, placeHolder);
                    }
                }
            }
        }
        else if (sortBy == 2){
            for(int pass = 0; pass < n-1; pass++) {
                for(int comp = 0; comp < n-1-pass; comp++){
                    if (contacts.get(comp).getPhoneNumber().compareTo(contacts.get(comp + 1).getPhoneNumber()) > 0){
                        placeHolder = contacts.get(comp);
                        contacts.set(comp, contacts.get(comp + 1));
                        contacts.set(comp + 1, placeHolder);
                    }
                }
            }
        }
    }

    public Person searchByFirstName(String firstName){
        for(int i = 0; i < contacts.size(); i++){
            if(contacts.get(i).getFirstName().equals(firstName)){
                return contacts.get(i);
            }
        }
        return null;
    }

    public Person searchByLastName(String lastName){
        for(int i = 0; i < contacts.size(); i++){
            if(contacts.get(i).getLastName().equals(lastName)){
                return contacts.get(i);
            }
        }
        return null;
    }

    public Person searchByPhoneNumber(String phoneNumber){
        for(int i = 0; i < contacts.size(); i++){
            if(contacts.get(i).getPhoneNumber().equals(phoneNumber)){
                return contacts.get(i);
            }
        }
        return null;
    }

    public void listStudents(){
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i) instanceof Student){
                System.out.println(contacts.get(i));
            }
        }
    }

    public void run(){
        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        while (choice != 0){
            System.out.println("Menu:");
            System.out.println("1. Add Contact");
            System.out.println("2. List All Contacts by First Name");
            System.out.println("3. List All Contacts by Last Name");
            System.out.println("4. List All Contacts by Phone Number");
            System.out.println("5. List All Students");
            System.out.println("6. Search By First Name");
            System.out.println("7. Search By Last Name");
            System.out.println("8. Search By Phone Number");
            System.out.println("0. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1){
                int type = 0;
                while (type != 1 && type != 2 && type != 3){
                    System.out.println("Enter contact type (1 for Person, 2 for Student, 3 for Athlete):");
                    type = scanner.nextInt();
                    scanner.nextLine();
                }

                System.out.println("First Name: ");
                String firstName = scanner.nextLine();
                System.out.println("Last Name: ");
                String lastName = scanner.nextLine();
                System.out.println("Phone Number: ");
                String phoneNumber = scanner.nextLine();

                if (type == 1){
                    addContact(new Person(firstName, lastName, phoneNumber));
                }
                else if (type == 2){
                    System.out.println("Grade: ");
                    int grade = scanner.nextInt();
                    scanner.nextLine();
                    addContact(new Student(firstName, lastName, phoneNumber, grade));
                }
                else if (type == 3){
                    System.out.println("Sport: ");
                    String sport = scanner.nextLine();
                    addContact(new Athlete(firstName, lastName, phoneNumber, sport));
                }
            }
            else if (choice == 2){
                sort(0);
                printContacts();
            }
            else if (choice == 3){
                sort(1);
                printContacts();
            }
            else if (choice == 4){
                sort(2);
                printContacts();
            }
            else if (choice == 5){
                listStudents();
            }
            else if (choice == 6){
                System.out.println("Enter a name:");
                String firstName = scanner.nextLine();
                Person result = searchByFirstName(firstName);

                if (result != null){
                    System.out.println(result);
                } else {
                    System.out.println(firstName + " is not in the list");
                }
            }
            else if (choice == 7){
                System.out.println("Enter a last name:");
                String lastName = scanner.nextLine();
                Person result = searchByLastName(lastName);

                if (result != null){
                    System.out.println(result);
                } else {
                    System.out.println(lastName + " is not in the list");
                }
            }
            else if (choice == 8){
                System.out.println("Enter a phone number:");
                String phoneNumber = scanner.nextLine();
                Person result = searchByPhoneNumber(phoneNumber);

                if (result != null){
                    System.out.println(result);
                } else {
                    System.out.println(phoneNumber + " is not in the list");
                }
            }
        }
    }

    // Main method to test my code
    public static void main(String[] args){
        ContactList myContactList = new ContactList();
        myContactList.run();
    }
}
