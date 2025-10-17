package com.example.lifecycle;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.widget.Button;
import androidx.fragment.app.Fragment;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener {


    DisplayFragment displayFragment;

    @Override
    protected void onStart()
    {
        Log.d("MainActivity", "onStart");
        super.onStart();
    }
    @Override
    protected void onResume()
    {
        Log.d("MainActivity", "onResume");
        super.onResume();
    }
    @Override
    protected void onPause()
    {
        Log.d("MainActivity", "onPause");
        super.onPause();
    }
    @Override
    protected void onStop()
    {
        Log.d("MainActivity", "onStop");
        super.onStop();
    }

    @Override
    protected void onDestroy()
    {
        Log.d("MainActivity", "onDestroy");
        super.onDestroy();
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // Load InputFragment by default
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, new InputFragment(), "InputFragment")
                    .commit();
        }

        Button sendDataButton = findViewById(R.id.send_data_to_fragment_button);
        sendDataButton.setOnClickListener(v -> {
            Fragment fragment = getSupportFragmentManager().findFragmentById(R.id.fragmentContainer);
            if (fragment instanceof InputFragment) {
                ((InputFragment) fragment).updateText("Hello from MainActivity!");
            }
        });
    }


    @Override
    public void sendInput(String input) {
        // When receiving data from InputFragment → replace with DisplayFragment
        displayFragment = new DisplayFragment();
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, displayFragment)
                .addToBackStack(null)
                .commit();


        // Delay to ensure the fragment view is ready
        new Handler().postDelayed(() -> {
            displayFragment.updateText("Data from Fragment: " + input);
        }, 100);
    }
}
