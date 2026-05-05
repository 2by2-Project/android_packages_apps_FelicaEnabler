package jp.project2by2.nfc;

import android.os.Bundle;
import android.os.IBinder;

import com.felicanetworks.felica.IFelicaSe;

final class FelicaSeService extends IFelicaSe.Stub {
    @Override
    public Bundle open(String packageName, IBinder callback) {
        if (callback == null) {
            return BrokerClient.errorBundle(BrokerClient.ERROR_INVALID_PARAM);
        }
        return BrokerClient.callBundle(broker -> broker.openSe(packageName, callback));
    }

    @Override
    public int close(String packageName, int handle, IBinder callback) {
        return BrokerClient.callInt(broker -> broker.closeSe(packageName, handle, callback));
    }

    @Override
    public Bundle transceive(String packageName, int handle, byte[] commandApdu, int timeoutMs) {
        return BrokerClient.callBundle(
                broker -> broker.transceiveSe(packageName, handle, commandApdu, timeoutMs));
    }

    @Override
    public int cancel(String packageName, int handle) {
        return BrokerClient.callInt(broker -> broker.cancelSe(packageName, handle));
    }

    @Override
    public int connect(String packageName, int handle) {
        return BrokerClient.callInt(broker -> broker.connectSe(packageName, handle));
    }

    @Override
    public int disconnect(String packageName, int handle) {
        return BrokerClient.callInt(broker -> broker.disconnectSe(packageName, handle));
    }
}
