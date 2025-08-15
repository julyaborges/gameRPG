package Game;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;

public class CardPersonagem extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();


	/**
	 * Create the dialog.
	 */
	public CardPersonagem(Personagem p) {
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JPanel panel = new JPanel();
			panel.setBounds(10, 11, 162, 206);
			contentPanel.add(panel);
			panel.setLayout(null);
			{
				JLabel lblNome = new JLabel("New label");
				lblNome.setBounds(10, 27, 142, 28);
				lblNome.setText(p.getNome());
				panel.add(lblNome);
			}
			{
				JLabel lbLPoder = new JLabel((String) null);
				lbLPoder.setBounds(10, 68, 142, 28);
				lbLPoder.setText(String.valueOf(p.getNivelPoder()));
				panel.add(lbLPoder);
			}
			{
				JLabel lblVida = new JLabel((String) null);
				lblVida.setBounds(10, 111, 142, 28);
				lblVida.setText(String.valueOf(p.getNivelPoder()));
				panel.add(lblVida);
			}
		}
		{
			JPanel panel2 = new JPanel();
			panel2.setLayout(null);
			panel2.setBounds(212, 11, 212, 206);
			contentPanel.add(panel2);
			
			switch(p.getSelectedIndex()) {
			//case 0 : lblImagem.setIcon(null);break;
			case 1 : {
				ImageIcon icone = new ImageIcon(this.getClass().getResource("/IMG/personagem1.png"));
				Image image = icone.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
				lblImagem.setIcon(new ImageIcon(image));
				break;
			}
			case 2 : {
				ImageIcon icone = new ImageIcon(this.getClass().getResource("/IMG/personagem2.png"));
				Image image = icone.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
				lblImagem.setIcon(new ImageIcon(image));
				break;
			}
			case 3 : {
				ImageIcon icone = new ImageIcon(this.getClass().getResource("/IMG/personagem3.png"));
				Image image = icone.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
				lblImagem.setIcon(new ImageIcon(image));
				break;
			}	
			case 4 : {
				ImageIcon icone = new ImageIcon(this.getClass().getResource("/IMG/personagem4.png"));
				Image image = icone.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
				lblImagem.setIcon(new ImageIcon(image));
				break;
			}
			}
			
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
		}
	}

}
