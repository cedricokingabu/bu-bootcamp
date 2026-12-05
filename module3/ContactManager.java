package module3;
import java.util.ArrayList;
import java.util.HashMap;

import module3.Contact;

public class ContactManager {

  public static void main(String[] args) {

    HashMap<String, Contact> contacts = new HashMap<>();

    // Step 4: add contacts here
    Contact contact1 = new Contact("John Doe", "123-456-7890");
    Contact contact2 = new Contact("Jane Smith", "987-654-3210");
    Contact contact3 = new Contact("Alice Johnson", "555-123-4567");
    Contact contact4 = new Contact("Ada Lovelace", "+1 617 555 0101");
    contacts.put(contact1.getName(), contact1);
    contacts.put(contact2.getName(), contact2);
    contacts.put(contact3.getName(), contact3);
    contacts.put(contact4.getName(), contact4);

    // Step 5: look up a contact
    String nameToLookup = "Big Daddy";
    Contact foundContact = contacts.get(nameToLookup);
    if (foundContact != null) {
      System.out.println("Found contact: " + foundContact.toString());
    } else {
      System.out.println("Contact not found: " + nameToLookup);
    }

    // Step 6: print sorted list
    System.out.println("=== All Contacts ===");
    ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
    sorted.sort((a, b) -> a.getName().compareTo(b.getName()));
    sorted.forEach(contact -> System.out.println(contact.toString()));
  }
}
