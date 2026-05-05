package jp.project2by2.nfc;

import com.felicanetworks.felica.IFelicaAdapterExtra;

final class FelicaAdapterExtraService extends IFelicaAdapterExtra.Stub {
    @Override
    public boolean enable() {
        return BrokerClient.callBoolean(INfcFelicaBroker::enable, true);
    }

    @Override
    public boolean disable(boolean persist) {
        return BrokerClient.callBoolean(broker -> broker.disable(persist), true);
    }

    @Override
    public int getState() {
        return BrokerClient.callInt(INfcFelicaBroker::getState);
    }

    @Override
    public int getRwP2pState() {
        return BrokerClient.callInt(INfcFelicaBroker::getRwP2pState);
    }

    @Override
    public boolean setRwP2pMode(boolean isEnable) {
        return BrokerClient.callBoolean(broker -> broker.setRwP2pMode(isEnable), false);
    }

    @Override
    public void prepareSwitchedOffState() {
        BrokerClient.callVoid(INfcFelicaBroker::prepareSwitchedOffState);
    }
}
