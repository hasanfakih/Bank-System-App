package auce.hasan.hasanbank.Dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import auce.hasan.hasanbank.AddInvestmentActivity;
import auce.hasan.hasanbank.AddLoanActivity;
import auce.hasan.hasanbank.R;
import auce.hasan.hasanbank.ShoppingActivity;
import auce.hasan.hasanbank.TransferActivity;

public class AddTransactionDialog extends DialogFragment {
    private static final String TAG= "AddTransactionDialog";

    private RelativeLayout shopping, investment, loan, transaction;


    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view= getActivity().getLayoutInflater().inflate(R.layout.dialog_add_transaction,null);
        shopping = view.findViewById(R.id.shoppingRelLayout);
        investment = view.findViewById(R.id.investmentRelLayout);
        loan= view.findViewById(R.id.loanRelLayout);
        transaction= view.findViewById(R.id.transactionRelLayout);

        shopping.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO: navigate the user to activity
                Intent intent= new Intent(getActivity(), ShoppingActivity.class);
                startActivity(intent);
            }
        });

        investment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent= new Intent(getActivity(), AddInvestmentActivity.class);
                startActivity(intent);
            }
        });

        loan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent= new Intent(getActivity(), AddLoanActivity.class);
                startActivity(intent);

            }
        });
        transaction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               Intent intent= new Intent(getActivity(), TransferActivity.class);
               startActivity(intent);
            }
        });



        AlertDialog.Builder builder= new AlertDialog.Builder(getActivity())
                .setTitle("Add transaction")
                .setNegativeButton("dismiss", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                }).setView(view);





        return builder.create();
    }
}
