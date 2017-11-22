package rendezvous.admix;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridBagConstraints;

import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneLayout;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultCaret;

import rendezvous.logging.IJLog;
import rendezvous.logging.JLog;

public class TranscriptArea extends JTextArea implements IJLog{

	public TranscriptArea(Container parent) {
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.gridwidth = 3;
		gbc.weighty = 1;
		
		setEditable(false);
		setTextToDefault();
		// setBorder(new EmptyBorder(5, 5, 5, 5));
	    setLineWrap(true);
	    setWrapStyleWord( true );
	    
	    DefaultCaret caret = (DefaultCaret)getCaret();
	    caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
	    
		JLog.addListener(this);
		JLog.setLevel(JLog.LEVEL_FINE);
		Admix.addJComp(this, "transcriptArea");
		
		JScrollPane scroller = new JScrollPane(this);
		scroller.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		Admix.addJComp(parent, scroller, "transcriptAreaScroller", gbc);
	}
	
	public void setTextToDefault() {
		setText("Welcome to the Rendezvous.\n\nChoose a directory (...) to where to save the images\nand click Initiate to (duh!) Initiate\n\n");
	}
	
	public void addLog(String log) {
		setText(getText() + "\n" + log);
	}

	@Override
	public void receiveLog(String log) {
		
		addLog(log);
	}
}
