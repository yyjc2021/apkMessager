package p000X;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Av1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22990Av1 extends AbstractC89334Eq {
    public ValueAnimator A00;
    public Runnable A01;
    public boolean A02;
    public final C22992Av3 A03;
    public final boolean A04;

    public C22990Av1(C22992Av3 c22992Av3, boolean z) {
        this.A03 = c22992Av3;
        c22992Av3.A01 = this;
        this.A02 = AnonymousClass001.A1N((c22992Av3.A00 > 0.0f ? 1 : (c22992Av3.A00 == 0.0f ? 0 : -1)));
        this.A04 = z;
        if (z) {
            c22992Av3.A00 = 1.0f;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        if (this.A04) {
            return;
        }
        if (i == 0) {
            RunnableC28687DfA runnableC28687DfA = new RunnableC28687DfA(recyclerView, this);
            this.A01 = runnableC28687DfA;
            recyclerView.postDelayed(runnableC28687DfA, 1500L);
            return;
        }
        recyclerView.removeCallbacks(this.A01);
        if (this.A02) {
            return;
        }
        ValueAnimator valueAnimator = this.A00;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.A00.cancel();
        }
        C22992Av3 c22992Av3 = this.A03;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c22992Av3.A00, 1.0f);
        DBI dbi = new DBI();
        dbi.A00 = recyclerView;
        dbi.A01 = c22992Av3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        valueAnimatorOfFloat.addUpdateListener(dbi);
        valueAnimatorOfFloat.setDuration(200L);
        C0ID.A00(valueAnimatorOfFloat);
        this.A02 = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C22990Av1 c22990Av1 = (C22990Av1) obj;
        if (this.A04 == c22990Av1.A04) {
            return this.A03.equals(c22990Av1.A03);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A03, Boolean.valueOf(this.A04));
    }
}
