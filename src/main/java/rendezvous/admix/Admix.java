package rendezvous.admix;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JComponent;
import javax.swing.JFrame;

public class Admix  extends JFrame {

	public static Admix frame;
	
	public Admix() {

		
		frame = this;
		
		setLayout(new BorderLayout());
		setMinimumSize(new Dimension(400, 200));
		setTitle("Rendezvous");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		new ActionPanel(this);
		
		setLocationRelativeTo(null);
		setVisible(true);
	}
	
	
	private static Map<String, JComponent> jComps = new HashMap<>();
	
	public static void addJComp(Container dst, JComponent src, String name, Object cnst) {
		
		dst.add(src, cnst);
		registerJComp(src, name);
	}
	
	public static void addJComp(JComponent src, String name, Object cnst) {
		
		frame.add(src, cnst);
		registerJComp(src, name);
	}
	
	public static void addJComp(JComponent src, String name) {
		
		frame.add(src);
		registerJComp(src, name);
	}
	
	
	public static void registerJComp(JComponent src, String name) {
		jComps.put(name, src);
	}
	
	public static JComponent getJComp(String name) {
		
		if (!jComps.containsKey(name))
			throw new IndexOutOfBoundsException("Jcomponent " + name + " does not exist");
		
		return jComps.get(name);
	}

}
