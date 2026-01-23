import java.util.ArrayList;

public class ContactList {
    ArrayList<Person> contacts;

    public ContactList(){
        contacts = new ArrayList<Person>();
    }

    public ArrayList<Person> getContacts(){
        return contacts;
    }

    public void addContact(Person person){
        // Write a function to add a contact to your list. The user should be able to add either
        //a Student object or an object of your new class to the list.
        contacts.add()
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
                    if (contacts.get(comp).getFirstName().compareTo(contacts.get(comp + 1).getFirstName()) > 0);
			            placeHolder = contacts.get(comp);
                        contacts.get(comp) = contacts.get(comp + 1);
                        contacts.get(comp + 1) = placeHolder;
                }
            }
        }
        else if (sortBy == 1){
            Person placeHolder;
            int n = contacts.size();
            for(int pass = 0; pass < n-1; pass++) {
                for(int comp = 0; comp < n-1-pass; comp++){
                    if (contacts.get(comp).getLastName().compareTo(contacts.get(comp + 1).getLastName()) > 0);
                    placeHolder = contacts.get(comp);
                    contacts.get(comp) = contacts.get(comp + 1);
                    contacts.get(comp + 1) = placeHolder;
                }
            }
        }
        else if (sortBy == 2){
            Person placeHolder;
            int n = contacts.size();
            for(int pass = 0; pass < n-1; pass++) {
                for(int comp = 0; comp < n-1-pass; comp++){
                    if (contacts.get(comp).getPhoneNumber().compareTo(contacts.get(comp + 1).getPhoneNumber()) > 0);
                    placeHolder = contacts.get(comp);
                    contacts.get(comp) = contacts.get(comp + 1);
                    contacts.get(comp + 1) = placeHolder;
                }
            }
        }
    }

    public Person searchByFirstName(String firstName){
        for(int i = 0; i < contacts.size(); i++){
            if
        }
    }
}
