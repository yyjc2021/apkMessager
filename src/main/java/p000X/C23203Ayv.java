package p000X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ayv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23203Ayv extends AbstractC89334Eq {
    public final C273418w A00 = C273318u.A00(16447);
    public final Function1 A01;

    public C23203Ayv(Function1 function1) {
        this.A01 = function1;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C24750yX.A0G(recyclerView, 0);
        C273418w.A0E(this.A00).execute(new RunnableC28818DhH(this, AbstractC22354AkF.A1Z(recyclerView), recyclerView.canScrollVertically(1)));
    }
}
