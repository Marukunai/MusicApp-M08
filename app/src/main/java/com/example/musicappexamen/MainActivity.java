package com.example.musicappexamen;

import android.os.Bundle;
import android.widget.Toast; // Importar Toast
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.example.musicappexamen.fragments.ArtistListFragment;
import com.example.musicappexamen.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = binding.navView;

        navView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_artists) {
                loadFragment(new ArtistListFragment());
                return true;
            } else if (itemId == R.id.navigation_albums) {
                Toast.makeText(this, "Albums clicat", Toast.LENGTH_SHORT).show();
                return false;
            } else if (itemId == R.id.navigation_songs) {
                Toast.makeText(this, "Songs clicat", Toast.LENGTH_SHORT).show();
                return false;
            }
            return false;
        });

        if (savedInstanceState == null) {
            loadFragment(new ArtistListFragment());
        }
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        fragmentTransaction.replace(R.id.nav_host_fragment_activity_main, fragment);
        fragmentTransaction.commit();
    }
}