
import javax.swing.*;
import java.awt.*;

class VentanaMail extends JFrame {

    public VentanaMail() {

        GridBagLayout gbl = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        getContentPane().setLayout(gbl);
        getContentPane().setBackground(Color.WHITE);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Formulario");


        JPanel panelIzq = new JPanel();
        panelIzq.setBackground(Color.WHITE);

        GridBagLayout gblIzq = new GridBagLayout();
        GridBagConstraints gbcIzq = new GridBagConstraints();
        gbcIzq.insets = new Insets(5,5,5,5);
        gbcIzq.anchor = GridBagConstraints.WEST;

        panelIzq.setLayout(gblIzq);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbl.setConstraints(panelIzq, gbc);
        add(panelIzq);

        gbcIzq.gridx = 0;
        gbcIzq.gridy = 0;

        JLabel lblInclude = new JLabel("Include the following:");
        gblIzq.setConstraints(lblInclude, gbcIzq);
        panelIzq.add(lblInclude);

        gbcIzq.gridy++;
        JCheckBox chkTitle = new JCheckBox("a title for your form", true);
        gblIzq.setConstraints(chkTitle, gbcIzq);
        panelIzq.add(chkTitle);

        gbcIzq.gridy++;
        JTextField txtTitle = new JTextField("Subscribe to our mailing list",20);
        gblIzq.setConstraints(txtTitle, gbcIzq);
        panelIzq.add(txtTitle);

        gbcIzq.gridy++;
        JRadioButton r1 = new JRadioButton("only required fields");
        gblIzq.setConstraints(r1, gbcIzq);
        panelIzq.add(r1);

        gbcIzq.gridy++;
        JRadioButton r2 = new JRadioButton("all fields", true);
        gblIzq.setConstraints(r2, gbcIzq);
        panelIzq.add(r2);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(r1);
        grupo.add(r2);

        gbcIzq.gridy++;
        JCheckBox chkInterest = new JCheckBox("interest group fields", true);
        gblIzq.setConstraints(chkInterest, gbcIzq);
        panelIzq.add(chkInterest);

        gbcIzq.gridy++;
        JCheckBox chkRequired = new JCheckBox("required field indicators", true);
        gblIzq.setConstraints(chkRequired, gbcIzq);
        panelIzq.add(chkRequired);

        gbcIzq.gridy++;
        JLabel lblWidth = new JLabel("Set form width");
        gblIzq.setConstraints(lblWidth, gbcIzq);
        panelIzq.add(lblWidth);

        gbcIzq.gridy++;
        JTextField txtWidth = new JTextField(15);
        gblIzq.setConstraints(txtWidth, gbcIzq);
        panelIzq.add(txtWidth);

        gbcIzq.gridy++;
        JLabel lblEnhance = new JLabel("Enhance your form");
        gblIzq.setConstraints(lblEnhance, gbcIzq);
        panelIzq.add(lblEnhance);

        gbcIzq.gridy++;
        JCheckBox chkPopup = new JCheckBox("enable evil popup mode");
        gblIzq.setConstraints(chkPopup, gbcIzq);
        panelIzq.add(chkPopup);

        gbcIzq.gridy++;
        JCheckBox chkDisableJS = new JCheckBox("disable all JavaScript");
        gblIzq.setConstraints(chkDisableJS, gbcIzq);
        panelIzq.add(chkDisableJS);

        gbcIzq.gridy++;
        JCheckBox chkArchive = new JCheckBox("include archive link");
        gblIzq.setConstraints(chkArchive, gbcIzq);
        panelIzq.add(chkArchive);

        gbcIzq.gridy++;
        JCheckBox chkMonkey = new JCheckBox("include MonkeyRewards link");
        gblIzq.setConstraints(chkMonkey, gbcIzq);
        panelIzq.add(chkMonkey);



        JPanel panelDer = new JPanel();
        panelDer.setBackground(Color.WHITE);

        GridBagLayout gblDer = new GridBagLayout();
        GridBagConstraints gbcDer = new GridBagConstraints();
        gbcDer.insets = new Insets(5,5,5,5);

        panelDer.setLayout(gblDer);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbl.setConstraints(panelDer, gbc);
        add(panelDer);

        gbcDer.gridx = 0;
        gbcDer.gridy = 0;
        gbcDer.gridwidth = 2;

        JLabel lblPreview = new JLabel("Preview");
        gblDer.setConstraints(lblPreview, gbcDer);
        panelDer.add(lblPreview);

        gbcDer.gridwidth = 1;

        gbcDer.gridy++;
        JLabel lblEmail = new JLabel("Email Address *");
        gblDer.setConstraints(lblEmail, gbcDer);
        panelDer.add(lblEmail);

        gbcDer.gridx = 1;
        JTextField txtEmail = new JTextField(20);
        gblDer.setConstraints(txtEmail, gbcDer);
        panelDer.add(txtEmail);

        gbcDer.gridx = 0;
        gbcDer.gridy++;
        JLabel lblFirst = new JLabel("First Name");
        gblDer.setConstraints(lblFirst, gbcDer);
        panelDer.add(lblFirst);

        gbcDer.gridx = 1;
        JTextField txtFirst = new JTextField(20);
        gblDer.setConstraints(txtFirst, gbcDer);
        panelDer.add(txtFirst);

        gbcDer.gridx = 0;
        gbcDer.gridy++;
        JLabel lblLast = new JLabel("Last Name");
        gblDer.setConstraints(lblLast, gbcDer);
        panelDer.add(lblLast);

        gbcDer.gridx = 1;
        JTextField txtLast = new JTextField(20);
        gblDer.setConstraints(txtLast, gbcDer);
        panelDer.add(txtLast);

        gbcDer.gridx = 0;
        gbcDer.gridy++;
        gbcDer.gridwidth = 2;

        JButton btn = new JButton("Subscribe");
        btn.setIcon(new ImageIcon("./Iconos/icons8-agregar-24.png"));
        gblDer.setConstraints(btn, gbcDer);
        panelDer.add(btn);

        gbcDer.gridy++;
        JTextArea area = new JTextArea("System.out.print('Hello world')",8,25);
        JScrollPane scroll = new JScrollPane(area);
        gblDer.setConstraints(scroll, gbcDer);
        panelDer.add(scroll);


        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}


public class PruebaGridBagLayout {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            
        	@Override
            public void run() {
                new VentanaMail();
            }
        });

    }
}
