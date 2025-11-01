package p000X;

import android.view.ViewGroup;

/* renamed from: X.Ddy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28623Ddy implements Runnable {
    public static final String __redex_internal_original_name = "AiBotNestedScrollingLayout$handleNullStateView$1";
    public final /* synthetic */ AwE A00;

    public RunnableC28623Ddy(AwE awE) {
        this.A00 = awE;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AwE awE = this.A00;
        ViewGroup viewGroup = awE.A02;
        if (viewGroup != null) {
            if (awE.A0D) {
                awE.A0D = false;
                AwE.A00(awE);
            }
            awE.A0F = awE.A0E;
            AbstractC186008pI.A00(viewGroup);
        }
    }
}
