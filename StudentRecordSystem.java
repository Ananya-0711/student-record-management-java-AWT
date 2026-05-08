import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentRecordSystem extends Frame implements ActionListener
{
    Label l1,l2,l3,l4;
    TextField t1,t2,t3,t4;
    Button b1,b2,b3,b4,b5,b6;
    TextArea ta;

    ArrayList<Student> students = new ArrayList<Student>();

    StudentRecordSystem()
    {
        setTitle("Student Record Management System");
        setSize(650,650);   
        setLayout(null);

        l1 = new Label("Roll No");
        l2 = new Label("Name");
        l3 = new Label("Branch");
        l4 = new Label("Age");

        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();
        t4 = new TextField();

        b1 = new Button("Add");
        b2 = new Button("Search");
        b3 = new Button("Update");
        b4 = new Button("Delete");
        b5 = new Button("Display All");
        b6 = new Button("Exit");

        ta = new TextArea();

        l1.setBounds(50,50,80,30);
        t1.setBounds(150,50,150,30);

        l2.setBounds(50,100,80,30);
        t2.setBounds(150,100,150,30);

        l3.setBounds(50,150,80,30);
        t3.setBounds(150,150,150,30);

        l4.setBounds(50,200,80,30);
        t4.setBounds(150,200,150,30);

        b1.setBounds(350,50,100,30);
        b2.setBounds(350,90,100,30);
        b3.setBounds(350,130,100,30);
        b4.setBounds(350,170,100,30);
        b5.setBounds(350,210,100,30);
        b6.setBounds(350,250,100,30);

        ta.setBounds(50,320,550,250);   

        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(l4); add(t4);

        add(b1); add(b2); add(b3);
        add(b4); add(b5); add(b6);

        add(ta);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);

        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==b1)
        {
            int roll = Integer.parseInt(t1.getText());
            String name = t2.getText();
            String branch = t3.getText();
            int age = Integer.parseInt(t4.getText());

            students.add(new Student(roll,name,branch,age));
            ta.setText("Student Added Successfully");
        }

        else if(e.getSource()==b2)
        {
            int roll = Integer.parseInt(t1.getText());
            boolean found=false;

            for(Student s: students)
            {
                if(s.roll==roll)
                {
                    ta.setText("Roll No: "+s.roll+
                               "\nName: "+s.name+
                               "\nBranch: "+s.branch+
                               "\nAge: "+s.age);
                    found=true;
                }
            }

            if(found==false)
                ta.setText("Student Not Found");
        }

        else if(e.getSource()==b3)
        {
            int roll = Integer.parseInt(t1.getText());

            for(Student s: students)
            {
                if(s.roll==roll)
                {
                    s.name=t2.getText();
                    s.branch=t3.getText();
                    s.age=Integer.parseInt(t4.getText());

                    ta.setText("Record Updated");
                }
            }
        }

        else if(e.getSource()==b4)
        {
            int roll = Integer.parseInt(t1.getText());

            for(int i=0;i<students.size();i++)
            {
                if(students.get(i).roll==roll)
                {
                    students.remove(i);
                    ta.setText("Record Deleted");
                }
            }
        }

        else if(e.getSource()==b5)
        {
            ta.setText("");

            for(Student s: students)
            {
                ta.append("Roll No.: "+s.roll+
                          " Name: "+s.name+
                          " Branch: "+s.branch+
                          " Age: "+s.age+"\n");
            }
        }

        else if(e.getSource()==b6)
        {
            System.exit(0);
        }
    }

    public static void main(String args[])
    {
        new StudentRecordSystem();
    }
}

class Student
{
    int roll;
    String name;
    String branch;
    int age;

    Student(int roll,String name,String branch,int age)
    {
        this.roll=roll;
        this.name=name;
        this.branch=branch;
        this.age=age;
    }
}