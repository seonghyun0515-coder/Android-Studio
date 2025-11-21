package com.example.lastdance;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class Join extends Activity {

    EditText edtJID, edtJPe;
    Button btnJoinRegistration;

    SQLiteDatabase sqlDB;
    myDBHelper myHelper;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.join);

        edtJID = (EditText) findViewById(R.id.jId);
        edtJPe = (EditText) findViewById(R.id.jPe);
        btnJoinRegistration = (Button) findViewById(R.id.jRegistration);
        myHelper=new myDBHelper(this);


        btnJoinRegistration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sqlDB = myHelper.getWritableDatabase();
                sqlDB.execSQL("INSERT INTO JoinInfo VALUES('"
                        + edtJID.getText().toString()+"', '"
                        + edtJPe.getText().toString() +"');");


                Toast.makeText(getApplicationContext(), "가입됨",
                        Toast.LENGTH_LONG).show();


                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        }); //btnJoinRegistration()
    } //onCreate()

    public class myDBHelper extends SQLiteOpenHelper {

        public myDBHelper(Context context) {
            super(context, "LoginDB", null, 1); //DB명 생성
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE JoinInfo(uId TEXT, uPassword TEXT);"); //테이블 생성 쿼리 실행

        } //onCreate()

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

            db.execSQL("DROP TABLE IF EXISTS JoinInfo");
            onCreate(db);

        } //onUpgrade()
    } //myDBHelper()




} //Main