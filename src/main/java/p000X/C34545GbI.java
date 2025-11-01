package p000X;

import androidx.core.widget.NestedScrollView;

/* renamed from: X.GbI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34545GbI implements InterfaceC44205Ksn {

    /* renamed from: $t */
    public final int f1809$t;
    public final Object A00;

    public C34545GbI(C41681s6 c41681s6, int i) {
        this.f1809$t = i;
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC44205Ksn
    public final void CRr(NestedScrollView nestedScrollView, int i, int i2) {
        C24750yX.A0G(nestedScrollView, 0);
        boolean z = !AbstractC22354AkF.A1Z(nestedScrollView);
        C41681s6 c41681s6 = (C41681s6) this.A00;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22361AkM.A0H(0, z), "updateState:FeedbackComponent.setScrolledToTopState");
        }
    }
}
