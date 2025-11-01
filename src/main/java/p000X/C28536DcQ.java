package p000X;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* renamed from: X.DcQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28536DcQ implements InterfaceC50489OVb {
    public SwipeRefreshLayout A00;
    public boolean A01;

    @Override // p000X.InterfaceC50489OVb
    public boolean CwK(C118825ig c118825ig, Object obj, int i) {
        C24750yX.A0G(obj, 2);
        if (i != 38) {
            return false;
        }
        boolean zA01 = AbstractC36841HeB.A01(obj);
        this.A01 = zA01;
        SwipeRefreshLayout swipeRefreshLayout = this.A00;
        if (swipeRefreshLayout == null) {
            return true;
        }
        swipeRefreshLayout.A08(zA01);
        return true;
    }
}
