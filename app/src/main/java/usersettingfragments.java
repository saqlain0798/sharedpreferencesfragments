import android.text.TextUtils;
import android.util.Patterns;
import android.widget.TextView;

private boolean validateInputs() {
    TextView etUsername = null;
    TextView etEmail = null;
    TextView etPassword = null;
    String username = etUsername.getText().toString().trim();
    String email = etEmail.getText().toString().trim();
    String password = etPassword.getText().toString().trim();

    if (TextUtils.isEmpty(username)) {
        etUsername.setError("Username is required");
        etUsername.requestFocus();
        return false;
    }

    if (username.length() < 3) {
        etUsername.setError("Username must be at least 3 characters");
        etUsername.requestFocus();
        return false;
    }

    if (TextUtils.isEmpty(email)) {
        etEmail.setError("Email is required");
        etEmail.requestFocus();
        return false;
    }

    if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
        etEmail.setError("Please enter a valid email address");
        etEmail.requestFocus();
        return false;
    }

    if (TextUtils.isEmpty(password)) {
        etPassword.setError("Password is required");
        etPassword.requestFocus();
        return false;
    }

    if (password.length() < 6) {
        etPassword.setError("Password must be at least 6 characters");
        etPassword.requestFocus();
        return false;
    }
    return true;
}
