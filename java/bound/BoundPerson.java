import java.beans.*;
import java.io.Serializable;

public class BoundPerson implements Serializable {
    private String name;
    
    // This helper object handles all the "listening" for us
    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public BoundPerson() {}

    public String getName() { return name; }

    public void setName(String newName) {
        String oldName = this.name;
        this.name = newName;
        // This line "fires" the event to notify listeners of the change
        pcs.firePropertyChange("name", oldName, newName);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }
}