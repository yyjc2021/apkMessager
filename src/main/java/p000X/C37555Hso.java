package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hso */
/* loaded from: classes8.dex */
public final class C37555Hso extends AbstractC89334Eq {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ JVD A01;
    public final /* synthetic */ boolean A02;

    public C37555Hso(C41681s6 c41681s6, JVD jvd, boolean z) {
        this.A02 = z;
        this.A01 = jvd;
        this.A00 = c41681s6;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        if (this.A02) {
            return;
        }
        JUN jun = this.A01.A00;
        Boolean boolA0K = AnonymousClass001.A0K();
        jun.A03 = boolA0K;
        C41681s6 c41681s6 = this.A00;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(boolA0K), "updateState:InboxAdsPostclickVerticalView.updateUserDidScroll");
        }
    }
}
