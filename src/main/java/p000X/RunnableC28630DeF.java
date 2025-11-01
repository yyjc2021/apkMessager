package p000X;

import android.animation.Animator;

/* renamed from: X.DeF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28630DeF implements Runnable {
    public static final String __redex_internal_original_name = "RotatingReactionEmojiComponent$render$1$1$1";
    public final /* synthetic */ Animator A00;

    public RunnableC28630DeF(Animator animator) {
        this.A00 = animator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Animator animator = this.A00;
            if (animator.isStarted()) {
                animator.end();
            }
        } catch (Exception unused) {
        }
    }
}
