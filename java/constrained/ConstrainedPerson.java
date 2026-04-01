package java.constrained;
import java.beans.*;
import java.io.Serializable;

public class ConstrainedPerson implements Serializable {
    private int age;
    private VetoableChangeSupport vcs = new VetoableChangeSupport(this);

    public ConstrainedPerson() {}

    public int getAge() { return age; }

    public void setAge(int newAge) throws PropertyVetoException {
        int oldAge = this.age;
        
        // This is the "Condition" your assignment asks for
        if (newAge < 18) {
            throw new PropertyVetoException("Age cannot be less than 18", 
                new PropertyChangeEvent(this, "age", oldAge, newAge));
        }
        
        vcs.fireVetoableChange("age", oldAge, newAge);
        this.age = newAge;
    }

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        vcs.addVetoableChangeListener(listener);
    }
}