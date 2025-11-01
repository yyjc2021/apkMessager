package p000X;

import android.animation.AnimatorSet;

/* renamed from: X.KWg */
/* loaded from: classes8.dex */
public final class RunnableC43058KWg implements Runnable {
    public static final String __redex_internal_original_name = "MediaSyncChromeAnimator$createHideControlsRunnable$1";
    public final /* synthetic */ C41616JkW A00;
    public final /* synthetic */ C41614JkU A01;
    public final /* synthetic */ C41963JsY A02;

    public RunnableC43058KWg(C41616JkW c41616JkW, C41614JkU c41614JkU, C41963JsY c41963JsY) {
        this.A02 = c41963JsY;
        this.A00 = c41616JkW;
        this.A01 = c41614JkU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41963JsY c41963JsY = this.A02;
        AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
        c41963JsY.A01 = animatorSetA0Q;
        animatorSetA0Q.playTogether(C41963JsY.A01(this.A00, this.A01, c41963JsY, false));
        AnimatorSet animatorSet = c41963JsY.A01;
        if (animatorSet != null) {
            C36896Hf6.A00(animatorSet, c41963JsY, 16);
        }
        AnimatorSet animatorSet2 = c41963JsY.A01;
        if (animatorSet2 != null) {
            C0ID.A00(animatorSet2);
        }
    }
}
