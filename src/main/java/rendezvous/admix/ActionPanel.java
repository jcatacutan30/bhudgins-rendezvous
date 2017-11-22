package rendezvous.admix;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridBagLayout;

import javax.swing.JPanel;

public class ActionPanel extends JPanel{

	public ActionPanel(Container parent) {
		
		setLayout(new GridBagLayout());
		
		new SavePathText(this);
		new SavePathButton(this);
		new InitiateButton(this);
		new TranscriptArea(this);
		
		Admix.addJComp(parent, this, "actionPanel", BorderLayout.CENTER);
	}
}
