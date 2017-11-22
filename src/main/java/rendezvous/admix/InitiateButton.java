package rendezvous.admix;

import java.awt.Container;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import rendezvous.collection.Seeker;
import rendezvous.logging.JLog;

public class InitiateButton extends JButton implements ActionListener {

	public InitiateButton(Container parent) {
		
		super("Initiate");
		addActionListener(this);
		
		setEnabled(false);

		Font font = Font.getFont("Verdana");
		setFont(font);
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 2;
		gbc.gridy = 0;
		gbc.fill = GridBagConstraints.BOTH;
		
		Admix.addJComp(parent, this, "initiateButton", gbc);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		SavePathButton btn = (SavePathButton) Admix.getJComp("savePathButton");
		btn.setEnabled(false);
		this.setEnabled(false);
		
		JLog.info("Seeking...");
		Seeker.seek();
	}
}
