package p000X;

import android.content.Context;
import android.view.MenuItem;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* renamed from: X.Hom */
/* loaded from: classes8.dex */
public final class C37363Hom extends J85 implements InterfaceC44405Kw9 {
    public Context A00;
    public InterfaceC44545KyR A01;
    public K2O A02;
    public ActionBarContextView A03;
    public WeakReference A04;
    public boolean A05;

    @Override // p000X.InterfaceC44405Kw9
    public boolean CEm(MenuItem menuItem, K2O k2o) {
        return this.A01.BnW(menuItem, this);
    }

    @Override // p000X.InterfaceC44405Kw9
    public void CEs(K2O k2o) {
        A01();
        K23 k23 = this.A03.A04;
        if (k23 != null) {
            k23.A03();
        }
    }
}
