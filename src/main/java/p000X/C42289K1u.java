package p000X;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;

/* renamed from: X.K1u, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42289K1u implements InterfaceC44405Kw9 {
    public final /* synthetic */ Toolbar A00;

    public C42289K1u(Toolbar toolbar) {
        this.A00 = toolbar;
    }

    @Override // p000X.InterfaceC44405Kw9
    public boolean CEm(MenuItem menuItem, K2O k2o) {
        InterfaceC44405Kw9 interfaceC44405Kw9 = this.A00.A0E;
        return interfaceC44405Kw9 != null && interfaceC44405Kw9.CEm(menuItem, k2o);
    }

    @Override // p000X.InterfaceC44405Kw9
    public void CEs(K2O k2o) {
        Toolbar toolbar = this.A00;
        K23 k23 = toolbar.A0H.A07;
        if (k23 == null || !k23.A02()) {
            toolbar.A0d.A00(k2o);
        }
        InterfaceC44405Kw9 interfaceC44405Kw9 = toolbar.A0E;
        if (interfaceC44405Kw9 != null) {
            interfaceC44405Kw9.CEs(k2o);
        }
    }
}
