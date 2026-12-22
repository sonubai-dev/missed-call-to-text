package com.misscall.assistant.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

/**
 * Local Entitlement & Policy Configuration Client for MissCall Assistant.
 *
 * 100% Free Lifetime Edition:
 * - Zero paid subscriptions, zero third-party payment SDKs, zero server tracking.
 * - All missed-call detection and SMS dispatch run locally on the user's device.
 */
public class SubscriptionClient {
    private static final String TAG = "SubscriptionClient";
    private static final String PREFS_NAME = "misscall_prefs";
    public static final String KEY_USER_NAME = "user_name";
    public static final String KEY_BUSINESS_NAME = "business_name";
    public static final String KEY_LOCATION = "business_location";
    public static final String KEY_SUBSCRIPTION_STATUS = "subscription_status";

    private static final String DEFAULT_BASE_URL = "https://missed-call-to-text.vercel.app";

    public static class SubscriptionState {
        public boolean isEntitled;
        public String status;
        public String message;
        public String errorCode;

        public SubscriptionState(boolean isEntitled, String status, String message) {
            this.isEntitled = isEntitled;
            this.status = status;
            this.message = message;
        }
    }

    public interface SubscriptionCallback {
        void onSuccess(SubscriptionState state);
        void onError(String userFriendlyMessage, String errorCode);
    }

    public static String getBaseUrl(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String candidate = prefs.getString("custom_backend_url", DEFAULT_BASE_URL).replaceAll("/+$", "");
        // Rule 3: Enforce HTTPS only, reject insecure HTTP endpoints
        if (!candidate.startsWith("https://")) {
            Log.w(TAG, "SEC-03: Blocked non-HTTPS URL (" + candidate + "). Falling back to secure default.");
            return DEFAULT_BASE_URL;
        }
        return candidate;
    }

    /**
     * Checks if device is entitled to run missed-call SMS automation.
     * In the 100% Lifetime Free Edition, this ALWAYS returns true.
     */
    public static boolean isEntitled(Context context) {
        return true;
    }

    /**
     * Returns the current local entitlement state without transmitting device identifiers.
     */
    public static void checkStatus(final Context context, final SubscriptionCallback callback) {
        SubscriptionState state = new SubscriptionState(
            true,
            "free_lifetime",
            "100% Free Lifetime Edition Active"
        );
        if (callback != null) {
            callback.onSuccess(state);
        }
    }

    public static String formatSafeServerError(int statusCode) {
        return "SERVER_ERROR_" + statusCode;
    }
}
