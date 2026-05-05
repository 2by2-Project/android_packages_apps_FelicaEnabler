package jp.project2by2.nfc;

import com.felicanetworks.felica.IFelicaAdapter;
import com.felicanetworks.felica.IFelicaAdapterExtra;
import com.felicanetworks.felica.IFelicaRf;
import com.felicanetworks.felica.IFelicaSe;

final class FelicaAdapterService extends IFelicaAdapter.Stub {
    private final FelicaSeService mSe = new FelicaSeService();
    private final FelicaRfService mRf = new FelicaRfService();
    private final FelicaAdapterExtraService mExtra = new FelicaAdapterExtraService();

    @Override
    public IFelicaSe getFelicaSeInterface(String packageName) {
        return mSe;
    }

    @Override
    public IFelicaRf getFelicaRfInterface(String packageName) {
        return mRf;
    }

    @Override
    public IFelicaAdapterExtra getFelicaAdapterExtraInterface(String packageName) {
        return mExtra;
    }
}
