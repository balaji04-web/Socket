import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;
public class Vicky extends Frame implements Runnable, ActionListener
{
TextField textField;
TextArea textArea;
Button send;
Socket socket;
DataInputStream dataInputStream;
DataOutputStream dataOutputStream;
Thread chat;
Vicky()
{
textField=new TextField();
textField.setBounds(50,220,300,50);
textArea=new TextArea();
textArea.setBounds(50,50,350,150);
send=new Button("Send");
send.setBounds(150,280,50,50);

send.addActionListener(this);

addWindowListener(new WindowAdapter()
{
public void windowClosing(WindowEvent w)
{
System.exit(0);
}
});

try
{
socket=new Socket("localhost",5555);
dataInputStream=new DataInputStream(socket.getInputStream());
dataOutputStream=new DataOutputStream(socket.getOutputStream());
}
catch(Exception E)
{
System.out.println(E);
}
add(textField);
add(textArea);
add(send);

chat=new Thread(this);
chat.setDaemon(true);
chat.start();

setSize(500,500);
setTitle("VICKY");
setLayout(null);
setVisible(true);
}
public void actionPerformed(ActionEvent e)
{
String msg=textField.getText();
textArea.append("Vicky : "+msg+"\n");
textField.setText("");
try
{
dataOutputStream.writeUTF(msg);
dataOutputStream.flush();
}
catch(IOException ex)
{
System.out.println(ex);
}
}
public static void main(String args[])
{
new Vicky();
}
public void run()
{
while(true)
{
try
{
String msg=dataInputStream.readUTF();
textArea.append("Balaji : "+msg+"\n");
}
catch(Exception E)
{
System.out.println(E);
}
}
}
}