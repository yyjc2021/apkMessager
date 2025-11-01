package p000X;

import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hsj */
/* loaded from: classes8.dex */
public final class C37550Hsj extends AbstractC89334Eq {
    public final C71J A00;

    @NeverInline
    public C37550Hsj(C71J c71j) {
        C24750yX.A0G(c71j, 1);
        this.A00 = c71j;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        C24750yX.A0G(recyclerView, 0);
        boolean zA1Z = AbstractC22354AkF.A1Z(recyclerView);
        C71J c71j = this.A00;
        boolean z = zA1Z ? false : true;
        if (c71j.A00 != z) {
            c71j.A00 = z;
        }
    }
}
