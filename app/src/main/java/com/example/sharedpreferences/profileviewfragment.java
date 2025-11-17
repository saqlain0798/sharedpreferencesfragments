package com.example.sharedpreferences;

public class profileviewfragment {package com.example.userpreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
    public class ProfileViewFragment extends Fragment {
        private TextView tvUsername, tvEmail, tvTheme, tvNotifications;
        private SharedPreferencesHelper prefsHelper;
        private static final String KEY_USERNAME = "username";
        private static final String KEY_EMAIL = "email";
        private static final String KEY_THEME = "theme_color";
        private static final String KEY_NOTIFICATIONS = "notifications_enabled";
        @Nullable
        @Override
        public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
            View view = inflater.inflate(R.layout.fragment_profile_view, container, false);
            prefsHelper = SharedPreferencesHelper.getInstance(getContext());
            tvUsername = view.findViewById(R.id.tvUsername);
            tvEmail = view.findViewById(R.id.tvEmail);
            tvTheme = view.findViewById(R.id.tvTheme);
            tvNotifications = view.findViewById(R.id.tvNotifications);
            displayPreferences();
            return view;
        }
        @Override
        public void onResume() {
            super.onResume();
            displayPreferences();
        }
        private void displayPreferences() {
            String username = prefsHelper.getString(KEY_USERNAME, "Not set");
            String email = prefsHelper.getString(KEY_EMAIL, "Not set");
            String theme = prefsHelper.getString(KEY_THEME, "Not set");
            boolean notifications = prefsHelper.getBoolean(KEY_NOTIFICATIONS, false);
            tvUsername.setText("Username: " + username);
            tvEmail.setText("Email: " + email);
            tvTheme.setText("Theme Color: " + theme);
            tvNotifications.setText("Notifications: " +
                    (notifications ? "Enabled" : "Disabled"));
        }
    }

}
