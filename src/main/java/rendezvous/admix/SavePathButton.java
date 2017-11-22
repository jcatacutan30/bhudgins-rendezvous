package rendezvous.admix;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFileChooser;

import rendezvous.logging.JLog;

public class SavePathButton extends JButton implements ActionListener{
	
	File selectedFile;

	public SavePathButton(Container parent) {
	
		super("...");
		addActionListener(this);

		Font font = Font.getFont("Verdana");
		setFont(font);
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 1;
		gbc.gridy = 0;
		gbc.fill = GridBagConstraints.BOTH;
		

		Admix.addJComp(parent, this, "savePathButton", gbc);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
			
		JFileChooser chooser = new JFileChooser();
	    chooser.setDialogTitle("Choose a directory to save to");
	    chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
	    chooser.showOpenDialog(Admix.frame);
	    
	    selectedFile = chooser.getSelectedFile();
		SavePathText txt = (SavePathText) Admix.getJComp("savePathText");
		InitiateButton btn = (InitiateButton) Admix.getJComp("initiateButton");
	    
	    if (selectedFile == null) {
	    		txt.setTextToDefault();
	    		btn.setEnabled(false);
	    }
	    else {
	    		txt.setText(selectedFile.getAbsolutePath());
	    		btn.setEnabled(true);
	    }
		
	}
}
