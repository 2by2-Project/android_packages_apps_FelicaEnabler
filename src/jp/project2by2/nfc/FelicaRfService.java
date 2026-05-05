package jp.project2by2.nfc;

import android.os.Bundle;
import android.os.IBinder;

import com.felicanetworks.felica.IFelicaRf;

final class FelicaRfService extends IFelicaRf.Stub {
    @Override
    public Bundle open(String packageName, IBinder callback) {
        if (callback == null) {
            return BrokerClient.errorBundle(BrokerClient.ERROR_INVALID_PARAM);
        }
        return BrokerClient.callBundle(broker -> broker.openRf(packageName, callback));
    }

    @Override
    public int close(String packageName, int handle, IBinder callback) {
        return BrokerClient.callInt(broker -> broker.closeRf(packageName, handle, callback));
    }

    @Override
    public Bundle transceive(String packageName, int handle, byte[] commandData, int timeoutMs) {
        return BrokerClient.callBundle(
                broker -> broker.transceiveRf(packageName, handle, commandData, timeoutMs));
    }

    @Override
    public int cancel(String packageName, int handle) {
        return BrokerClient.callInt(broker -> broker.cancelRf(packageName, handle));
    }

    @Override
    public int connect(String packageName, int handle, int timeoutMs) {
        return BrokerClient.callInt(broker -> broker.connectRf(packageName, handle, timeoutMs));
    }

    @Override
    public int disconnect(String packageName, int handle) {
        return BrokerClient.callInt(broker -> broker.disconnectRf(packageName, handle));
    }
}
