package jp.project2by2.nfc;

import android.app.Application;
import android.os.ServiceManager;
import android.util.Log;

public final class FelicaEnabler extends Application {
    private static final String TAG = "FelicaEnabler";
    private static final String SERVICE_NAME = "felica";

    private static FelicaAdapterService sService;

    @Override
    public void onCreate() {
        super.onCreate();
        registerFelicaService();
    }

    static synchronized void registerFelicaService() {
        if (sService != null) {
            return;
        }
        if (ServiceManager.checkService(SERVICE_NAME) != null) {
            Log.i(TAG, "felica service already registered");
            return;
        }
        try {
            sService = new FelicaAdapterService();
            ServiceManager.addService(SERVICE_NAME, sService);
            Log.i(TAG, "registered felica service");
        } catch (RuntimeException e) {
            Log.e(TAG, "failed to register felica service", e);
            sService = null;
        }
    }
}
