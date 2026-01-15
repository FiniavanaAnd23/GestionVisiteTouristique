package com.ecole;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import com.ecole.Site.AjoutSiteFragment;
import com.ecole.Site.EditSiteFragment;
import com.ecole.Site.ListeMontantFragment;
import com.ecole.Site.ListeSiteFragment;
import com.ecole.Visiter.AjoutVisiterFragment;
import com.ecole.Visiter.EditVisiterFragment;
import com.ecole.Visiter.ListeVisiterFragment;
import com.ecole.Visiteur.AjoutVisiteurFragment;
import com.ecole.Visiteur.EditVisiteurFragment;
import com.ecole.Visiteur.ListeEffectifFragment;
import com.ecole.Visiteur.ListeVisiteurFragment;
import com.google.android.material.navigation.NavigationView;

public class AccueilActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener{

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private NavigationView navigationView;
    private Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);

        drawerLayout = findViewById(R.id.drawer_layout);
        toolbar = findViewById(R.id.toolbar);
        navigationView = findViewById(R.id.navigation_view);

        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(AccueilActivity.this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        initialise();

    }

    private void initialise(){
        String value = getIntent().getStringExtra("name");
        Integer nb = Integer.parseInt(value);
        switch (nb) {
            case 0 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeVisiteurFragment()).commit();
                navigationView.setCheckedItem(R.id.nav_visiteur);
                break;
            case 1 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeSiteFragment()).commit();
                navigationView.setCheckedItem(R.id.nav_site);
                break;
            case 2 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeVisiterFragment()).commit();
                navigationView.setCheckedItem(R.id.nav_visiter);
                break;
            case 3 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeEffectifFragment()).commit();
                navigationView.setCheckedItem(R.id.nav_effectif);
                break;
            case 4 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeMontantFragment()).commit();
                navigationView.setCheckedItem(R.id.nav_montant);
                break;
            case 5 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new AjoutVisiteurFragment()).commit();
                break;
            case 6 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new AjoutSiteFragment()).commit();
                break;
            case 7 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new AjoutVisiterFragment()).commit();
                break;
            case 8 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new EditVisiteurFragment()).commit();
                break;
            case 9 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new EditSiteFragment()).commit();
                break;
            case 10 :
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new EditVisiterFragment()).commit();
                break;
            default:
                break;
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case R.id.nav_home:
                intent = new Intent(AccueilActivity.this, MainActivity.class);
                startActivity(intent);
                break;
            case R.id.nav_visiteur:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeVisiteurFragment()).commit();//0
                break;
            case R.id.nav_site:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeSiteFragment()).commit();//1
                break;
            case R.id.nav_visiter:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeVisiterFragment()).commit();//2
                break;
            case R.id.nav_montant:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeMontantFragment()).commit();//3
                break;
            case R.id.nav_effectif:
                getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContent, new ListeEffectifFragment()).commit();//4
                break;
            case R.id.action_quit:
                moveTaskToBack(true);
                android.os.Process.killProcess(android.os.Process.myPid());
                System.exit(1);
                break;
            default:
                break;
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}