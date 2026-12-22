package com.example.bca_2080.projects;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.CustomCredential;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.exceptions.GetCredentialException;

import com.example.bca_2080.R;
import com.google.android.libraries.identity.googleid.GetGoogleIdOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;

public class signin extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mAuth = FirebaseAuth.getInstance();

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnSignUp = findViewById(R.id.btnSignUp);
        Button btnGoogleSignIn = findViewById(R.id.btnGoogleSignIn);
        Button goToLogin = findViewById(R.id.goToLogin);

        btnSignUp.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(signin.this, "Please enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this, task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(signin.this, "Sign Up Successful!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(signin.this, WelcomeActivity.class);
                            intent.putExtra("EXTRA_USERNAME", email);
                            startActivity(intent);
                            finish();
                        } else {
                            String errorMsg = task.getException() != null ? task.getException().getMessage() : "Unknown error";
                            Toast.makeText(signin.this, "Sign Up Failed: " + errorMsg, Toast.LENGTH_LONG).show();
                        }
                    });
        });

        btnGoogleSignIn.setOnClickListener(v -> launchGoogleSignIn());

        goToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(signin.this, login.class);
            startActivity(intent);
        });
    }

    private void launchGoogleSignIn() {
        int clientIdResId = getResources().getIdentifier("default_web_client_id", "string", getPackageName());
        String serverClientId = clientIdResId != 0 ? getString(clientIdResId) : "";

        if (serverClientId.isEmpty()) {
            Toast.makeText(this, "Google Web Client ID not found. Ensure Google Sign-In is enabled in Firebase & google-services.json is updated.", Toast.LENGTH_LONG).show();
            return;
        }

        GetGoogleIdOption googleIdOption = new GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(serverClientId)
                .build();

        GetCredentialRequest request = new GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build();

        CredentialManager credentialManager = CredentialManager.create(getBaseContext());
        credentialManager.getCredentialAsync(
                this,
                request,
                null,
                ContextCompat.getMainExecutor(this),
                new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                    @Override
                    public void onResult(GetCredentialResponse response) {
                        Credential cred = response.getCredential();
                        if (cred instanceof CustomCredential
                                && GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL.equals(cred.getType())) {
                            try {
                                GoogleIdTokenCredential googleCred =
                                        GoogleIdTokenCredential.createFrom(cred.getData());
                                AuthCredential firebaseCred =
                                        GoogleAuthProvider.getCredential(googleCred.getIdToken(), null);

                                mAuth.signInWithCredential(firebaseCred)
                                        .addOnCompleteListener(signin.this, task -> {
                                            if (task.isSuccessful()) {
                                                Toast.makeText(signin.this, "Google Sign-In Successful!", Toast.LENGTH_SHORT).show();
                                                Intent intent = new Intent(signin.this, WelcomeActivity.class);
                                                intent.putExtra("EXTRA_USERNAME", googleCred.getDisplayName());
                                                startActivity(intent);
                                                finish();
                                            } else {
                                                String err = task.getException() != null ? task.getException().getMessage() : "Auth failed";
                                                Toast.makeText(signin.this, "Firebase Auth Failed: " + err, Toast.LENGTH_LONG).show();
                                            }
                                        });
                            } catch (Exception e) {
                                Toast.makeText(signin.this, "Parsing error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        }
                    }

                    @Override
                    public void onError(GetCredentialException e) {
                        Toast.makeText(signin.this, "Google Sign-In cancelled or failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }
}
