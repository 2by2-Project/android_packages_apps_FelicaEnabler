package jp.project2by2.nfc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;

final class BrokerClient {
    static final int ERROR_NONE = 0;
    static final int ERROR_FAILED = -99;
    static final int ERROR_INVALID_PARAM = -10;

    private static final String TAG = "FelicaEnabler";
    private static final String BROKER_SERVICE = "nfc_felica_broker";
    private static final int BROKER_LOOKUP_RETRY_COUNT = 5;
    private static final long BROKER_LOOKUP_RETRY_DELAY_MS = 100;
    private static INfcFelicaBroker sBroker;

    private BrokerClient() {}

    static Bundle errorBundle(int error) {
        Bundle bundle = new Bundle();
        bundle.putInt("out", -1);
        bundle.putInt("e", error);
        return bundle;
    }

    static Bundle callBundle(BrokerBundleCall call) {
        INfcFelicaBroker broker = getBroker();
        if (broker == null) {
            return errorBundle(ERROR_FAILED);
        }
        try {
            Bundle result = call.run(broker);
            return result != null ? result : errorBundle(ERROR_FAILED);
        } catch (RemoteException | RuntimeException e) {
            Log.e(TAG, "broker call failed", e);
            clearBroker();
            return errorBundle(ERROR_FAILED);
        }
    }

    static int callInt(BrokerIntCall call) {
        INfcFelicaBroker broker = getBroker();
        if (broker == null) {
            return ERROR_FAILED;
        }
        try {
            return call.run(broker);
        } catch (RemoteException | RuntimeException e) {
            Log.e(TAG, "broker call failed", e);
            clearBroker();
            return ERROR_FAILED;
        }
    }

    static boolean callBoolean(BrokerBooleanCall call, boolean fallback) {
        INfcFelicaBroker broker = getBroker();
        if (broker == null) {
            return fallback;
        }
        try {
            return call.run(broker);
        } catch (RemoteException | RuntimeException e) {
            Log.e(TAG, "broker call failed", e);
            clearBroker();
            return fallback;
        }
    }

    static void callVoid(BrokerVoidCall call) {
        INfcFelicaBroker broker = getBroker();
        if (broker == null) {
            return;
        }
        try {
            call.run(broker);
        } catch (RemoteException | RuntimeException e) {
            Log.e(TAG, "broker call failed", e);
            clearBroker();
        }
    }

    private static synchronized INfcFelicaBroker getBroker() {
        if (sBroker != null) {
            return sBroker;
        }
        IBinder binder = null;
        for (int i = 0; i < BROKER_LOOKUP_RETRY_COUNT; i++) {
            binder = ServiceManager.checkService(BROKER_SERVICE);
            if (binder != null) {
                break;
            }
            sleepBeforeRetry();
        }
        if (binder == null) {
            Log.w(TAG, "nfc_felica_broker service is not available");
            return null;
        }
        try {
            binder.linkToDeath(BrokerClient::clearBroker, 0);
        } catch (RemoteException e) {
            Log.w(TAG, "nfc_felica_broker died while linking death recipient");
            return null;
        }
        sBroker = INfcFelicaBroker.Stub.asInterface(binder);
        return sBroker;
    }

    private static synchronized void clearBroker() {
        sBroker = null;
    }

    private static void sleepBeforeRetry() {
        try {
            Thread.sleep(BROKER_LOOKUP_RETRY_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    interface BrokerBundleCall {
        Bundle run(INfcFelicaBroker broker) throws RemoteException;
    }

    interface BrokerIntCall {
        int run(INfcFelicaBroker broker) throws RemoteException;
    }

    interface BrokerBooleanCall {
        boolean run(INfcFelicaBroker broker) throws RemoteException;
    }

    interface BrokerVoidCall {
        void run(INfcFelicaBroker broker) throws RemoteException;
    }
}
