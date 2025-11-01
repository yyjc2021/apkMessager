package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.AuK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22947AuK extends AbstractC89334Eq {
    public boolean A00;
    public final C41681s6 A01;
    public final C57162hE A02;

    public C22947AuK(C41681s6 c41681s6, C57162hE c57162hE) {
        C24750yX.A0G(c41681s6, 1);
        this.A01 = c41681s6;
        this.A02 = c57162hE;
        this.A00 = true;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C24750yX.A0G(recyclerView, 0);
        boolean z = !AbstractC22354AkF.A1Z(recyclerView);
        if (this.A00 != z) {
            this.A00 = z;
            C93914aV.A06(this.A01, this.A02, !z);
        }
    }
}
