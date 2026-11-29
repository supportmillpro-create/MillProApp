package pk.millpro.mobile;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanner;
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning;

/** Reads one QR code with Google's own scanner window (it needs Google Play services; no camera permission is needed). */
@CapacitorPlugin(name = "ScanBridge")
public class ScanBridgePlugin extends Plugin {
    @PluginMethod
    public void scan(final PluginCall call) {
        try {
            GmsBarcodeScannerOptions options = new GmsBarcodeScannerOptions.Builder()
                    .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
                    .build();
            GmsBarcodeScanner scanner = GmsBarcodeScanning.getClient(getContext(), options);
            scanner.startScan()
                    .addOnSuccessListener(new OnSuccessListener<Barcode>() {
                        @Override
                        public void onSuccess(Barcode barcode) {
                            JSObject r = new JSObject();
                            r.put("text", barcode.getRawValue() == null ? "" : barcode.getRawValue());
                            call.resolve(r);
                        }
                    })
                    .addOnCanceledListener(new OnCanceledListener() {
                        @Override
                        public void onCanceled() {
                            call.reject("cancelled");
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(Exception e) {
                            call.reject("The QR scanner is not available on this phone. Paste the code instead.");
                        }
                    });
        } catch (Throwable e) {
            call.reject("The QR scanner is not available on this phone. Paste the code instead.");
        }
    }
}
