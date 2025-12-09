package auce.hasan.hasanbank;

import static android.content.ContentValues.TAG;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

import auce.hasan.hasanbank.Adapters.LoanAdapter;
import auce.hasan.hasanbank.database.DatabaseHelper;

public class LoanActivity extends AppCompatActivity {
    private static  final String TAG= "LoanActivity";

    private RecyclerView recyclerView;
    private BottomNavigationView bottomNavigationView;

    private LoanAdapter adapter;
    private DatabaseHelper databaseHelper;

    private GetLoans getLoans;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan);

        initViews();
        initBottomNavView();

        adapter = new LoanAdapter(this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

       databaseHelper = new DatabaseHelper(this);

       Utils utils = new Utils(this);
       User user = utils.isUserLoggedIn();
       if(null != user){
           getLoans = new GetLoans();
           getLoans.execute(user.get_id());
       }

    }

    private class GetLoans extends AsyncTask<Integer,Void, ArrayList<Loan>>{
        @Override
        protected ArrayList<Loan> doInBackground(Integer... integers) {
            try{
                SQLiteDatabase db= databaseHelper.getReadableDatabase();
                Cursor cursor= db.query("loans",null,"user_id=?",
                        new String[] {String.valueOf(integers[0])},null,null,
                        "init_date DESC");

                if(null !=cursor){
                    if(cursor.moveToFirst()){
                        ArrayList<Loan> loans = new ArrayList<>();
                        for(int i=0; i<cursor.getCount(); i ++){
                            Loan loan = new Loan();
                            loan.set_id(cursor.getInt(cursor.getColumnIndexOrThrow("_id")));
                            loan.setUser_id(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")));
                            loan.setTransaction_id(cursor.getInt(cursor.getColumnIndexOrThrow("transaction_id")));
                            loan.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                            loan.setInit_date(cursor.getString(cursor.getColumnIndexOrThrow("init_date")));
                            loan.setFinish_date(cursor.getString(cursor.getColumnIndexOrThrow("finish_date")));
                            loan.setInit_amount(cursor.getDouble(cursor.getColumnIndexOrThrow("init_amount")));
                            loan.setMonthly_roi(cursor.getDouble(cursor.getColumnIndexOrThrow("monthly_roi")));
                            loan.setMonthly_payment(cursor.getDouble(cursor.getColumnIndexOrThrow("monthly_payment")));
                            loan.setRemained_amount(cursor.getDouble(cursor.getColumnIndexOrThrow("remained_amount")));

                            loans.add(loan);
                            cursor.moveToNext();




                        }
                        cursor.close();
                        db.close();
                        return loans;


                    }else{
                        cursor.close();
                        db.close();
                        return null;
                    }
                }else{
                    db.close();
                    return null;
                }

            }catch (SQLException e){
                e.printStackTrace();
                return null;
            }

        }

        @Override
        protected void onPostExecute(ArrayList<Loan> loans) {
            super.onPostExecute(loans);

            if(null !=loans){
                adapter.setLoans(loans);
            }else{
                adapter.setLoans(new ArrayList<Loan>());
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if(null != getLoans){
            if(!getLoans.isCancelled()){
                getLoans.cancel(true);
            }
        }
    }

    private void initViews() {
        Log.d(TAG, "initViews: started");
        recyclerView = (RecyclerView)  findViewById(R.id.loanRecView);
        bottomNavigationView= (BottomNavigationView) findViewById(R.id.bottomNavView);
    }

    private void initBottomNavView() {
        Log.d(TAG, "initBottomNavView: started");
        bottomNavigationView.setSelectedItemId(R.id.menu_item_loan);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                switch (menuItem.getItemId()) {
                    case R.id.menu_item_stats:
                        Intent statsIntent= new Intent(LoanActivity.this,StatsActivity.class);
                        statsIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(statsIntent);
                        break;
                    case R.id.menu_item_transaction:
                        Intent transactionIntent= new Intent(LoanActivity.this,TransactionActivity.class);
                        transactionIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(transactionIntent);

                        break;
                    case R.id.menu_item_home:
                        Intent homeIntent= new Intent(LoanActivity.this,MainActivity.class);
                        homeIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(homeIntent);

                        break;
                    case R.id.menu_item_loan:
                        Intent loanIntent= new Intent(LoanActivity.this,InvestmentActivity.class);
                        loanIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(loanIntent);


                        break;
                    case R.id.menu_item_investment:
                        Intent InvestmentIntent= new Intent(LoanActivity.this,InvestmentActivity.class);
                        InvestmentIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(InvestmentIntent);

                        break;
                    default:
                        break;
                }

                return false;
            }
        });
    }
}