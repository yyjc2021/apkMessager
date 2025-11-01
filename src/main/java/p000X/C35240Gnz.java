package p000X;

import android.view.MenuItem;
import androidx.appcompat.widget.SearchView;

/* renamed from: X.Gnz */
/* loaded from: classes7.dex */
public final class C35240Gnz implements InterfaceC44448Kwq {
    public final /* synthetic */ C30606EVx A00;

    public C35240Gnz(C30606EVx c30606EVx) {
        this.A00 = c30606EVx;
    }

    @Override // p000X.InterfaceC44448Kwq
    public void AFt() {
        MenuItem menuItem;
        SearchView searchView;
        GLL gll = this.A00.A05;
        if (gll == null || (menuItem = gll.A0A.A02) == null || (searchView = (SearchView) menuItem.getActionView()) == null) {
            return;
        }
        searchView.setQuery("", false);
    }

    @Override // p000X.InterfaceC44448Kwq
    public boolean Bb3() {
        MenuItem menuItem = this.A00.A02;
        return menuItem != null && menuItem.isActionViewExpanded();
    }
}
