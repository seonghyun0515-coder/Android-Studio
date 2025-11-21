package com.example.lastdance;

import androidx.appcompat.app.AppCompatActivity;


import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends Join {

    EditText edtId, edtPw;
    Button btnMainJoin, btnMainLogin;
    int idFlag=0;
    int pwFlag = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtId = (EditText) findViewById(R.id.edtId);
        edtPw = (EditText) findViewById(R.id.edtPe);
        btnMainJoin = (Button) findViewById(R.id.mainJoinBtn);
        btnMainLogin = (Button) findViewById(R.id.mainLoginBtn);



        btnMainJoin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), Join.class); //화면 이동 인스턴스
                startActivity(intent);
            }
        }); //btnMainJoin()

        btnMainLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor cursor;
                sqlDB = myHelper.getWritableDatabase();
                cursor = sqlDB.rawQuery("SELECT * FROM JoinInfo;", null);
                String mainId = null;
                String mainPw = null;
                String dbId = null;
                String dbPw = null;

                idFlag = 0;
                pwFlag = 0;

                while (cursor.moveToNext()) {
                    dbId = cursor.getString(0);
                    dbPw = cursor.getString(1);
                    mainId = edtId.getText().toString();
                    mainPw = edtPw.getText().toString();

                    if (dbId.equals(mainId)) {
                        idFlag = 1;
                        if (dbPw.equals(mainPw)) {
                            pwFlag = 1;
                            Toast.makeText(getApplicationContext(), "정상회원입니다.", Toast.LENGTH_SHORT).show();

                            // Todo 화면으로 이동
                            Intent intent = new Intent(MainActivity.this, Todo.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // 기존의 Activity를 종료하고 새로운 화면으로 이동
                            startActivity(intent);

                            finish();  // MainActivity 종료하여 뒤로 가기 버튼을 눌러도 MainActivity로 돌아가지 않도록
                        } else {
                            Toast.makeText(getApplicationContext(), "비밀번호를 다시 입력하세요", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
                cursor.close();
                sqlDB.close();

                // 로그인 실패 시 메시지 출력
                if (idFlag == 0 || pwFlag == 0) {
                    Toast.makeText(getApplicationContext(), "회원가입하세요", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}