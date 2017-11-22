package rendezvous.admix;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridBagConstraints;

import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class SavePathText extends JTextField {
	
	public SavePathText(Container parent) {
		
		this.setEditable(false);
		this.setForeground(Color.GRAY);
		this.setTextToDefault();
		setBorder(new EmptyBorder(5, 5, 5, 5));

		Font font = Font.getFont("Verdana");
		setFont(font);
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 1;
		gbc.fill = GridBagConstraints.BOTH;
		
		Admix.addJComp(parent, this, "savePathText", gbc);
	}
	
	public void setTextToDefault() {
		this.setText("-->   -->   -->   -->   -->");
	}

}
