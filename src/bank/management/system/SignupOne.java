package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class SignupOne extends JFrame implements ActionListener {

	long random;
	JTextField nameTextFeild, fnameTextFeild, dobTextField, emailTextFeild, adsressTextFeild, cityTextFeild,
			stateTextFeild, pinTextFeild;
	JButton next;
	JRadioButton male, female, other, married, unmarried;
	JDateChooser dateChooser;

	SignupOne() {

		setLayout(null);

		Random ran = new Random();
		random = (Math.abs((ran.nextLong() % 9000L) + 100L));

		JLabel formno = new JLabel("APPLICATION FORM N0." + random);
		formno.setFont(new Font("Raleway", Font.BOLD, 38));
		formno.setBounds(140, 20, 600, 40);
		add(formno);

		JLabel personalDetails = new JLabel("Page 1: personal Details");
		personalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
		personalDetails.setBounds(290, 80, 400, 30);
		add(personalDetails);

		JLabel name = new JLabel("Name:");
		name.setFont(new Font("Raleway", Font.BOLD, 20));
		name.setBounds(100, 140, 100, 30);
		add(name);

		nameTextFeild = new JTextField();
		nameTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
		nameTextFeild.setBounds(300, 140, 400, 30);
		add(nameTextFeild);

		JLabel fname = new JLabel("Father's Name:");
		fname.setFont(new Font("Raleway", Font.BOLD, 20));
		fname.setBounds(100, 190, 200, 30);
		add(fname);

		fnameTextFeild = new JTextField();
		fnameTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
		fnameTextFeild.setBounds(300, 190, 400, 30);
		add(fnameTextFeild);

		JLabel dob = new JLabel("Date of Birth:");
		dob.setFont(new Font("Raleway", Font.BOLD, 20));
		dob.setBounds(100, 240, 200, 30);
		add(dob);

		dateChooser = new JDateChooser();
		dateChooser.setBounds(300, 240, 400, 30);
		dateChooser.setForeground(new Color(105, 105, 105));
		add(dateChooser);

		JLabel gender = new JLabel("Gender:");
		gender.setFont(new Font("Raleway", Font.BOLD, 20));
		gender.setBounds(100, 290, 200, 30);
		add(gender);

		male = new JRadioButton("Male");
		male.setBounds(300, 290, 60, 30);
		male.setBackground(Color.white);
		add(male);

		female = new JRadioButton("Female");
		female.setBounds(450, 290, 120, 30);
		female.setBackground(Color.white);
		add(female);

		ButtonGroup gendergroup = new ButtonGroup();
		gendergroup.add(male);
		gendergroup.add(female);

		JLabel email = new JLabel("Email Address:");
		email.setFont(new Font("Raleway", Font.BOLD, 20));
		email.setBounds(100, 340, 200, 30);
		add(email);

		emailTextFeild = new JTextField();
		emailTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
		emailTextFeild.setBounds(300, 340, 400, 30);
		add(emailTextFeild);

		JLabel marital = new JLabel("Marital Status:");
		marital.setFont(new Font("Raleway", Font.BOLD, 20));
		marital.setBounds(100, 390, 200, 30);
		add(marital);

		married = new JRadioButton("Married");
		married.setBounds(300, 390, 100, 30);
		married.setBackground(Color.white);
		add(married);

		unmarried = new JRadioButton("Unmarried");
		unmarried.setBounds(450, 390, 100, 30);
		unmarried.setBackground(Color.white);
		add(unmarried);

		other = new JRadioButton("other");
		other.setBounds(630, 390, 100, 30);
		other.setBackground(Color.white);
		add(other);

		ButtonGroup maritalgroup = new ButtonGroup();
		maritalgroup.add(married);
		maritalgroup.add(unmarried);
		maritalgroup.add(other);

		JLabel address = new JLabel("Address:");
		address.setFont(new Font("Raleway", Font.BOLD, 20));
		address.setBounds(100, 440, 200, 30);
		add(address);

		adsressTextFeild = new JTextField();
		adsressTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
		adsressTextFeild.setBounds(300, 440, 400, 30);
		add(adsressTextFeild);

		JLabel city = new JLabel("City:");
		city.setFont(new Font("Raleway", Font.BOLD, 20));
		city.setBounds(100, 490, 200, 30);
		add(city);

		cityTextFeild = new JTextField();
		cityTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
		cityTextFeild.setBounds(300, 490, 400, 30);
		add(cityTextFeild);

		JLabel state = new JLabel("State:");
		state.setFont(new Font("Raleway", Font.BOLD, 20));
		state.setBounds(100, 540, 200, 30);
		add(state);

		stateTextFeild = new JTextField();
		stateTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
		stateTextFeild.setBounds(300, 540, 400, 30);
		add(stateTextFeild);

		JLabel pincode = new JLabel("Pincode:");
		pincode.setFont(new Font("Raleway", Font.BOLD, 20));
		pincode.setBounds(100, 590, 200, 30);
		add(pincode);

		pinTextFeild = new JTextField();
		pinTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
		pinTextFeild.setBounds(300, 590, 400, 30);
		add(pinTextFeild);

		next = new JButton("Next");
		next.setBackground(Color.black);
		next.setForeground(Color.white);
		next.setFont(new Font("Raleway", Font.BOLD, 14));
		next.setBounds(620, 660, 80, 30);
		next.addActionListener(this);
		add(next);

		getContentPane().setBackground(Color.white);
		setSize(850, 800);
		setLocation(350, 10);
		setVisible(true);
	}

	public void actionPerformed(ActionEvent ae) {
		String formno = "" + random; // long
		String name = nameTextFeild.getText(); // setText
		String fname = fnameTextFeild.getText();
		String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
		String gender = null;
		if (male.isSelected()) {
			gender = "Male";
		} else if (female.isSelected()) {
			gender = "Female";
		}

		String email = emailTextFeild.getText();
		String marital = null;
		if (married.isSelected()) {
			marital = "Married";
		} else if (unmarried.isSelected()) {
			marital = "Unmarried";
		} else if (other.isSelected()) {
			marital = "Other";
		}

		String address = adsressTextFeild.getText();
		String city = cityTextFeild.getText();
		String state = stateTextFeild.getText();
		String pincode = pinTextFeild.getText();

		try {
			if (name.equals("")) {
				JOptionPane.showMessageDialog(null, "Name is Required");
			} else {
				conn c = new conn();

				String query = "insert into signup values('" + formno + "','" + name + "','" + fname + "','" + dob
						+ "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + city + "','"
						+ pincode + "','" + state + "')";

				c.s.executeUpdate(query);

				setVisible(false);
				new SignupTwo(formno).setVisible(true);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		new SignupOne();
	}
}
