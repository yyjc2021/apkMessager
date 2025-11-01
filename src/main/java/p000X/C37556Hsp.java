package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Hsp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37556Hsp extends AbstractC89334Eq {
    public final Function0 A04;
    public final int A03 = 5;
    public int A00 = -1;
    public boolean A01 = true;
    public final Runnable A02 = new KTT(this);

    public C37556Hsp(Function0 function0) {
        this.A04 = function0;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        int iA1t;
        C24750yX.A0G(recyclerView, 0);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (!(abstractC882949k instanceof LinearLayoutManager)) {
            throw AnonymousClass001.A0L("This page listener requires a linear layout manager.");
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
        int iA0W = linearLayoutManager.A0W();
        if (iA0W <= 0 || (iA1t = linearLayoutManager.A1t()) < 0 || (iA0W - iA1t) - 1 > this.A03) {
            return;
        }
        if (this.A00 != iA0W || this.A01) {
            this.A00 = iA0W;
            this.A04.invoke();
            this.A01 = false;
            Runnable runnable = this.A02;
            recyclerView.removeCallbacks(runnable);
            recyclerView.postDelayed(runnable, 500L);
        }
    }
}
