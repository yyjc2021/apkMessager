package p000X;

import android.content.Context;
import android.view.MenuItem;
import java.lang.ref.WeakReference;

/* renamed from: X.Hon */
/* loaded from: classes8.dex */
public final class C37364Hon extends J85 implements InterfaceC44405Kw9 {
    public InterfaceC44545KyR A00;
    public WeakReference A01;
    public final Context A02;
    public final K2O A03;
    public final /* synthetic */ C37355Hod A04;

    public C37364Hon(Context context, C37355Hod c37355Hod, InterfaceC44545KyR interfaceC44545KyR) {
        this.A04 = c37355Hod;
        this.A02 = context;
        this.A00 = interfaceC44545KyR;
        K2O k2o = new K2O(context);
        k2o.A00 = 1;
        this.A03 = k2o;
        k2o.A03 = this;
    }

    @Override // p000X.InterfaceC44405Kw9
    public boolean CEm(MenuItem menuItem, K2O k2o) {
        InterfaceC44545KyR interfaceC44545KyR = this.A00;
        if (interfaceC44545KyR != null) {
            return interfaceC44545KyR.BnW(menuItem, this);
        }
        return false;
    }

    @Override // p000X.InterfaceC44405Kw9
    public void CEs(K2O k2o) {
        if (this.A00 != null) {
            A01();
            K23 k23 = this.A04.A09.A04;
            if (k23 != null) {
                k23.A03();
            }
        }
    }
}
