package edu.uic.cs478.BroadcastReceiver3WithResult;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    private static final String TOAST_INTENT =
            "edu.uic.cs478.BroadcastReceiver3WithResult.showToast";

    private MyReceiver mReceiver1 ;
    private MyReceiver2 mReceiver2 ;
    private MyReceiver3 mReceiver3 ;
    private IntentFilter mFilter1 ;
    private IntentFilter mFilter2 ;
    private IntentFilter mFilter3 ;

    /** Called when the activity is first created. */
    @RequiresApi(api = Build.VERSION_CODES.TIRAMISU)
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        Button mButton;
        // UB:  Look what I have to do for Oreo...
        mReceiver1 = new MyReceiver();
        mReceiver2 = new MyReceiver2();
        mReceiver3 = new MyReceiver3();
        mFilter1 = new IntentFilter(TOAST_INTENT);
        mFilter1.setPriority(1);
        mFilter2 = new IntentFilter(TOAST_INTENT);
        mFilter2.setPriority(10);
        mFilter3 = new IntentFilter(TOAST_INTENT);
        mFilter3.setPriority(20);
        registerReceiver(mReceiver1, mFilter1, Context.RECEIVER_EXPORTED);
        registerReceiver(mReceiver2, mFilter2, Context.RECEIVER_EXPORTED);
        registerReceiver(mReceiver3, mFilter3, Context.RECEIVER_EXPORTED);

        mButton = findViewById(R.id.button1);

        mButton.setOnClickListener(
                (view) -> {
                    Intent aIntent = new Intent(TOAST_INTENT);
                    sendOrderedBroadcast(aIntent, null,
                            new BroadcastReceiver() {
                                public void onReceive(Context context, Intent intent) {
                                    String s = getResultData();
                                    Toast.makeText(context, s, Toast.LENGTH_LONG).show();
                                }
                            },
                            null, 0, null, null);
                });
    }

    protected void onDestroy() {
        super.onDestroy() ;
        unregisterReceiver(mReceiver1) ;
        unregisterReceiver(mReceiver2) ;
        unregisterReceiver(mReceiver3) ;
    }
}