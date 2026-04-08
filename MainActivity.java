package com.example.braintrainerapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView questionText, scoreText, questionCountText;
    Button btn1, btn2, btn3, btn4;

    int correctAnswer;
    int score = 0;
    int totalQuestions = 0;
    int maxQuestions = 10; // limit game to 10 questions

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI elements
        questionText = findViewById(R.id.questionText);
        scoreText = findViewById(R.id.scoreText);
        questionCountText = findViewById(R.id.questionCountText);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);

        // Generate first question
        generateQuestion();

        // Click listener for all answer buttons
        View.OnClickListener answerClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(totalQuestions >= maxQuestions){
                    Toast.makeText(MainActivity.this, "Game Over! Your score: " + score, Toast.LENGTH_LONG).show();
                    resetGame();
                    return;
                }

                Button clickedButton = (Button)v;
                int selectedAnswer = Integer.parseInt(clickedButton.getText().toString());

                if(selectedAnswer == correctAnswer){
                    Toast.makeText(MainActivity.this, "Correct!", Toast.LENGTH_SHORT).show();
                    score++;
                } else {
                    Toast.makeText(MainActivity.this, "Wrong!", Toast.LENGTH_SHORT).show();
                }

                scoreText.setText("Score: " + score);
                totalQuestions++;

                if(totalQuestions < maxQuestions){
                    generateQuestion();
                } else {
                    questionText.setText("Game Over!");
                    questionCountText.setText("Final Score: " + score + " / " + maxQuestions);
                    disableButtons();
                }
            }
        };

        btn1.setOnClickListener(answerClickListener);
        btn2.setOnClickListener(answerClickListener);
        btn3.setOnClickListener(answerClickListener);
        btn4.setOnClickListener(answerClickListener);
    }

    // Generate random question
    void generateQuestion(){
        Random rand = new Random();
        int a = rand.nextInt(20); // 0-19
        int b = rand.nextInt(20);
        correctAnswer = a + b;

        questionText.setText(a + " + " + b + " = ?");
        questionCountText.setText("Question " + (totalQuestions+1) + " / " + maxQuestions);

        // Assign answers to buttons randomly
        int correctPosition = rand.nextInt(4);
        int[] answers = new int[4];
        for(int i=0; i<4; i++){
            if(i == correctPosition){
                answers[i] = correctAnswer;
            } else {
                int wrongAnswer;
                do {
                    wrongAnswer = rand.nextInt(40); // 0-39
                } while(wrongAnswer == correctAnswer);
                answers[i] = wrongAnswer;
            }
        }

        btn1.setText(String.valueOf(answers[0]));
        btn2.setText(String.valueOf(answers[1]));
        btn3.setText(String.valueOf(answers[2]));
        btn4.setText(String.valueOf(answers[3]));

        enableButtons();
    }

    void disableButtons(){
        btn1.setEnabled(false);
        btn2.setEnabled(false);
        btn3.setEnabled(false);
        btn4.setEnabled(false);
    }

    void enableButtons(){
        btn1.setEnabled(true);
        btn2.setEnabled(true);
        btn3.setEnabled(true);
        btn4.setEnabled(true);
    }

    void resetGame(){
        score = 0;
        totalQuestions = 0;
        scoreText.setText("Score: 0");
        generateQuestion();
    }
}
