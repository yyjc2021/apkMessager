package p000X;

import android.animation.Animator;
import android.animation.TimeAnimator;

/* renamed from: X.DhL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28822DhL implements Runnable {
    public static final String __redex_internal_original_name = "RotatingReactionEmojiComponent$render$2$2";
    public final /* synthetic */ C1075453g A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C24414BfP A02;

    public RunnableC28822DhL(C1075453g c1075453g, C2JG c2jg, C24414BfP c24414BfP) {
        this.A00 = c1075453g;
        this.A02 = c24414BfP;
        this.A01 = c2jg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C1075453g c1075453g = this.A00;
            if (AbstractC22352AkD.A0m(c1075453g) == null) {
                C45441zC c45441zC = (C45441zC) this.A01.A00();
                TimeAnimator timeAnimator = new TimeAnimator();
                timeAnimator.setTimeListener(new DBG(c45441zC));
                c1075453g.A01(timeAnimator);
            }
            Animator animator = (Animator) AbstractC22352AkD.A0m(c1075453g);
            if (animator == null || animator.isStarted()) {
                return;
            }
            C0ID.A00(animator);
        } catch (Exception unused) {
        }
    }
}
