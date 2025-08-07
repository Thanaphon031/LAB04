package com.example.lab03;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    public static void main(String[] args) {
//        Note note1 = new Note();
//        Note noteToKim = new Note();
//
//        note1.title = "MyDay";
//        note1.context = "I Have a good day , I very happy.";
//        note1.createdDate = "18/07/2025";
//        note1.getSummary();
//        noteToKim.title = "How are you Kim";
//        noteToKim.context = "How are you Kim? , You Okay?";
//        noteToKim.createdDate = "19/07/2025";
//        noteToKim.getSummary();

        TextNote textNote1 = new TextNote();
        textNote1.setTitle("OOP homework");
        //textNote1.textContent = "Do Lab4 and sent in the Google classroom.";
        textNote1.setTextContent("Do Lab4 and sent in the Google classroom.");
        textNote1.setCreatedDate("16 June 2025");
        textNote1.display();

        User userA = new User();
        User userB = new User();

        userA.setUsername("Abunabi");
        userA.setEmail("Abunabilnwza002@gmail.com");
        userA.setAge(31);
        userA.setRole("Lawyer");
        userA.setDateLogin("11/02/1999");
        userA.login();
        userA.write();
        userA.updateProfile();
        userA.logout();

        userB.setUsername("Kamiaotumpud");
        userB.setEmail("Kamiaotumpad_HanSomeAndTheCool@gmail.com");
        userB.setAge(89);
        userB.setRole("singer");
        userB.setDateLogin("29/02/2028");
        userB.resetPassword();
        userB.login();
        userB.write();
        userB.updateProfile();
        userB.logout();

        CheckListNote checklist = new CheckListNote();
        checklist.setTitle("My Days");
        checklist.setCreatedDate("07/08/2025");
        List<String> items = new ArrayList<>();
        items.add("Work homework");
        items.add("Listen music");
        items.add("Sleep");
        checklist.setItemList(items);
        checklist.display();
    }
}