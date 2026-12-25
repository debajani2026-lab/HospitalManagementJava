import javax.swing.*;
import java.awt.*;
import java.util.EnumMap;

// One radio button for each enum value
public class EnumRadio<E extends Enum<E>> extends JPanel {
    private final EnumMap<E, JRadioButton> buttons;

    EnumRadio(Class<E> type) {
        super(new FlowLayout(FlowLayout.LEFT, 4, 0));
        buttons = new EnumMap<>(type);
        ButtonGroup group = new ButtonGroup();
        for (E value : type.getEnumConstants()) {
            JRadioButton b = new JRadioButton(value.name());
            group.add(b);
            add(b);
            buttons.put(value, b);
        }
        set(type.getEnumConstants()[0]);
    }

    E get() {
        for (E key : buttons.keySet())
            if (buttons.get(key).isSelected()) return key;
        return null;
    }

    void set(E value) {
        buttons.get(value).setSelected(true);
    }
}
