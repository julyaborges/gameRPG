package Game;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;

public class FabricaPersonagem {

	private JFrame frame;
	private JTextField txtNome;
	private JTextField txtPoder;
	private JTextField txtVida;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FabricaPersonagem window = new FabricaPersonagem();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public FabricaPersonagem() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 367);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(10, 11, 183, 239);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblPersonagem = new JLabel("Nome do Personagem:");
		lblPersonagem.setBounds(10, 11, 113, 14);
		panel.add(lblPersonagem);
		
		JLabel lblNvelDePoder = new JLabel("Nível de Poder:");
		lblNvelDePoder.setBounds(9, 61, 113, 14);
		panel.add(lblNvelDePoder);
		
		txtNome = new JTextField();
		txtNome.setBounds(10, 29, 147, 20);
		panel.add(txtNome);
		txtNome.setColumns(10);
		
		txtPoder = new JTextField();
		txtPoder.setColumns(10);
		txtPoder.setBounds(9, 78, 147, 20);
		panel.add(txtPoder);
		
		JLabel lblNvelDeVida = new JLabel("Nível de Vida:");
		lblNvelDeVida.setBounds(13, 108, 113, 14);
		panel.add(lblNvelDeVida);
		
		txtVida = new JTextField();
		txtVida.setColumns(10);
		txtVida.setBounds(11, 127, 147, 20);
		panel.add(txtVida);
		
		JLabel lblSelecionarPersonagem = new JLabel("Selecione o Personagem:");
		lblSelecionarPersonagem.setBounds(10, 164, 131, 14);
		panel.add(lblSelecionarPersonagem);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_1.setBounds(241, 11, 183, 239);
		frame.getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblImagem = new JLabel("");
		lblImagem.setBounds(10, 11, 163, 217);
		panel_1.add(lblImagem);
		
		
		
		JComboBox cdPersonagem = new JComboBox();
		cdPersonagem.setModel(new DefaultComboBoxModel(new String[] {"Selecione o Personagem", "Personagem 1", "Personagem 2", "Personagem 3", "Personagem 4"}));
		cdPersonagem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				switch(cdPersonagem.getSelectedIndex()) {
				case 0 : lblImagem.setIcon(null);break;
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
		});
		cdPersonagem.setBounds(10, 189, 147, 22);
		panel.add(cdPersonagem);
		
		JButton btnCriar = new JButton("Criar Personagem");
		btnCriar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Personagem p = new Personagem(
						txtNome.getText(),
						Integer.parseInt(txtPoder.getText()),
						Integer.parseInt(txtVida.getText()),
						cdPersonagem.getSelectedIndex()
						);
				
				CardPersonagem card = new CardPersonagem(p);
				card.setVisible(true);
			}
		});
		btnCriar.setBounds(53, 274, 140, 23);
		frame.getContentPane().add(btnCriar);
	}
}
