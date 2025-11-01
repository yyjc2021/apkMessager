package p000X;

import android.view.View;
import com.facebook.chatheads.view.bubble.BubbleView;

/* renamed from: X.S1f, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC56336S1f implements Runnable {
    public static final String __redex_internal_original_name = "BubbleView$3";
    public final /* synthetic */ UB0 A00;
    public final /* synthetic */ BubbleView A01;

    public RunnableC56336S1f(UB0 ub0, BubbleView bubbleView) {
        this.A01 = bubbleView;
        this.A00 = ub0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        UB0 ub0 = this.A00;
        ub0.BrP();
        View view = (View) ub0;
        view.setTranslationX(100000.0f);
        view.setFocusable(false);
        view.setVisibility(8);
        ub0.Bxw();
        ub0.Bxv();
    }
}
