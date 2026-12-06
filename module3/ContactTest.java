package module3;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach; 
 
public class ContactTest {
  private Contact contact; 
  private Contact second; 
 
 
  @BeforeEach
  void setUp() {
    contact = new Contact("Ada Lovelace", "+1 617 555 0101");

    second = new Contact("Ada Lovelace", "+1 617 555 0101");
  } 
 
  @Test
  void getName_returnsCorrectName() {
    assertEquals("Ada Lovelace", contact.getName());
  } 
 
  @Test
  void getPhone_returnsCorrectPhone() {
    assertEquals("+1 617 555 0101", contact.getPhone());
  } 
 
  @Test
  void toString_containsBothFields() {
    assertTrue(contact.toString().contains("Ada Lovelace"));
    assertTrue(contact.toString().contains("+1 617 555 0101"));
  }


  @Test 
  void constructor_setsNameCorrectly() {  
    assertEquals("Ada Lovelace", contact.getName()); 
  } 
 
@Test
void contacts_WithSameName_AreIndependent() {
    contact.setName("Jordan");
    assertEquals("Jordan", contact.getName());
    assertEquals("Ada Lovelace", second.getName());
}

  @Test
  void constructor_setsPhoneCorrectly() { 
    assertEquals("+1 617 555 0101", contact.getPhone()); 
  } 
 
  @Test
  void getName_returnsExactString_notTransformed() {  
    assertEquals("Ada Lovelace", contact.getName());
  } 
 
  @Test
  void toString_containsName() {  
    assertTrue(contact.toString().contains("Ada Lovelace"));
  } 
 
  @Test
  void toString_containsPhone() {
    assertTrue(contact.toString().contains("+1 617 555 0101"));
  }

    @Test
  void getName_doesNot_have_that_name() {  
    assertNotEquals("Grace Hopper", contact.getName());
  } 
 
    @Test
  void getName_returnsnotnull_variable() {  
    assertNotNull(contact.getName());
  } 
 
}
