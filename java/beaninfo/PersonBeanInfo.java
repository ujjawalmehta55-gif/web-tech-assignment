package beaninfo; 
import java.beans.*;
import beans.Person;

public class PersonBeanInfo extends SimpleBeanInfo {

    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            // This tells Java that our "Person" bean has a property called "name"
            PropertyDescriptor nameDescriptor = new PropertyDescriptor("name", Person.class);
            
            // We return it in an array as required by the assignment
            return new PropertyDescriptor[] { nameDescriptor };
        } catch (IntrospectionException e) {
            e.printStackTrace();
            return null;
        }
    }
}