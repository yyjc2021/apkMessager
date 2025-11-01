package p000X;

import android.os.Handler;
import android.os.SystemClock;
import android.view.MenuItem;
import java.util.List;

/* loaded from: classes8.dex */
public final class K28 implements InterfaceC44410KwE {
    public final /* synthetic */ ViewOnKeyListenerC37369Hos A00;

    public K28(ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos) {
        this.A00 = viewOnKeyListenerC37369Hos;
    }

    @Override // p000X.InterfaceC44410KwE
    public void CAU(MenuItem menuItem, K2O k2o) {
        ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos = this.A00;
        Handler handler = viewOnKeyListenerC37369Hos.A09;
        handler.removeCallbacksAndMessages(null);
        List list = viewOnKeyListenerC37369Hos.A0I;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (k2o == ((C40183J3x) list.get(i)).A01) {
                if (i != -1) {
                    int i2 = i + 1;
                    handler.postAtTime(new KXF(menuItem, this, i2 < list.size() ? (C40183J3x) list.get(i2) : null, k2o), k2o, SystemClock.uptimeMillis() + 200);
                    return;
                }
                return;
            }
        }
    }

    @Override // p000X.InterfaceC44410KwE
    public void CAV(MenuItem menuItem, K2O k2o) {
        this.A00.A09.removeCallbacksAndMessages(k2o);
    }
}
