package pk.millpro.mobile;

import android.content.Context;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.util.concurrent.Executor;

/** Fingerprint / face unlock. It only says "yes, the owner of this phone touched the sensor"; the app decides what that opens. */
@CapacitorPlugin(name = "BiometricBridge")
public class BiometricBridgePlugin extends Plugin {
    private static final int AUTH = BiometricManager.Authenticators.BIOMETRIC_STRONG | BiometricManager.Authenticators.BIOMETRIC_WEAK;

    /** {ok: true} when this phone has a fingerprint (or face) enrolled and ready. */
    @PluginMethod
    public void available(PluginCall call) {
        JSObject r = new JSObject();
        try {
            Context c = getContext();
            r.put("ok", BiometricManager.from(c).canAuthenticate(AUTH) == BiometricManager.BIOMETRIC_SUCCESS);
        } catch (Throwable e) {
            r.put("ok", false);
        }
        call.resolve(r);
    }

    /** Shows the system fingerprint window. Resolves {ok:true} on success, {ok:false, error:"..."} otherwise. */
    @PluginMethod
    public void authenticate(final PluginCall call) {
        final FragmentActivity act = getActivity();
        if (act == null) {
            JSObject r = new JSObject();
            r.put("ok", false);
            r.put("error", "No screen");
            call.resolve(r);
            return;
        }
        final String title = call.getString("title", "MillPro");
        final String sub = call.getString("subtitle", "");
        act.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    Executor ex = ContextCompat.getMainExecutor(act);
                    BiometricPrompt bp = new BiometricPrompt(act, ex, new BiometricPrompt.AuthenticationCallback() {
                        @Override
                        public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                            JSObject r = new JSObject();
                            r.put("ok", true);
                            call.resolve(r);
                        }

                        @Override
                        public void onAuthenticationError(int code, CharSequence msg) {
                            JSObject r = new JSObject();
                            r.put("ok", false);
                            r.put("error", String.valueOf(msg));
                            call.resolve(r);
                        }
                    });
                    BiometricPrompt.PromptInfo info = new BiometricPrompt.PromptInfo.Builder()
                            .setTitle(title)
                            .setSubtitle(sub)
                            .setNegativeButtonText("Use password")
                            .setAllowedAuthenticators(AUTH)
                            .build();
                    bp.authenticate(info);
                } catch (Throwable e) {
                    JSObject r = new JSObject();
                    r.put("ok", false);
                    r.put("error", String.valueOf(e.getMessage()));
                    call.resolve(r);
                }
            }
        });
    }
}
