package pk.millpro.mobile;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(WidgetBridgePlugin.class);
        registerPlugin(NoteBridgePlugin.class);
        registerPlugin(BiometricBridgePlugin.class);
        registerPlugin(ScanBridgePlugin.class);
        registerPlugin(TrackBridgePlugin.class);
        super.onCreate(savedInstanceState);
    }
}
