package p000X;

import android.view.MenuItem;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;

/* renamed from: X.K1s, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42287K1s implements InterfaceC44405Kw9 {
    public final /* synthetic */ ActionMenuView A00;

    public C42287K1s(ActionMenuView actionMenuView) {
        this.A00 = actionMenuView;
    }

    @Override // p000X.InterfaceC44405Kw9
    public boolean CEm(MenuItem menuItem, K2O k2o) {
        InterfaceC44071Kqc interfaceC44071Kqc = this.A00.A08;
        if (interfaceC44071Kqc == null) {
            return false;
        }
        Toolbar toolbar = ((K25) interfaceC44071Kqc).A00;
        if (toolbar.A0d.A02(menuItem)) {
            return true;
        }
        InterfaceC44204Ksm interfaceC44204Ksm = toolbar.A0K;
        return interfaceC44204Ksm != null && interfaceC44204Ksm.onMenuItemClick(menuItem);
    }

    @Override // p000X.InterfaceC44405Kw9
    public void CEs(K2O k2o) {
        InterfaceC44405Kw9 interfaceC44405Kw9 = this.A00.A04;
        if (interfaceC44405Kw9 != null) {
            interfaceC44405Kw9.CEs(k2o);
        }
    }
}
