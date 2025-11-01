package p000X;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import redex.C$StoreFenceHelper;

/* renamed from: X.DfA */
/* loaded from: classes6.dex */
public final class RunnableC28687DfA implements Runnable {
    public static final String __redex_internal_original_name = "ScrollBarScrollListener$1";
    public final /* synthetic */ RecyclerView A00;
    public final /* synthetic */ C22990Av1 A01;

    public RunnableC28687DfA(RecyclerView recyclerView, C22990Av1 c22990Av1) {
        this.A01 = c22990Av1;
        this.A00 = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        C22990Av1 c22990Av1 = this.A01;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        c22990Av1.A00 = valueAnimatorOfFloat;
        RecyclerView recyclerView = this.A00;
        C22992Av3 c22992Av3 = c22990Av1.A03;
        DBI dbi = new DBI();
        dbi.A00 = recyclerView;
        dbi.A01 = c22992Av3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        valueAnimatorOfFloat.addUpdateListener(dbi);
        c22990Av1.A00.setDuration(200L);
        C0ID.A00(c22990Av1.A00);
        c22990Av1.A02 = false;
    }
}
