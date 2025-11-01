package p000X;

import android.view.MenuItem;

/* renamed from: X.K1t */
/* loaded from: classes8.dex */
public final class C42288K1t implements InterfaceC44405Kw9 {
    public final /* synthetic */ JY9 A00;

    public C42288K1t(JY9 jy9) {
        this.A00 = jy9;
    }

    @Override // p000X.InterfaceC44405Kw9
    public boolean CEm(MenuItem menuItem, K2O k2o) {
        InterfaceC44202Ksk interfaceC44202Ksk = this.A00.A01;
        if (interfaceC44202Ksk != null) {
            return interfaceC44202Ksk.onMenuItemClick(menuItem);
        }
        return false;
    }

    @Override // p000X.InterfaceC44405Kw9
    public void CEs(K2O k2o) {
    }
}
