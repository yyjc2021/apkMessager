package p000X;

import android.animation.Animator;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class JWL {
    public Animator A00;
    public boolean A01;

    @NeverInline
    public final void A00() {
        if (this.A01) {
            this.A01 = false;
            Animator animator = this.A00;
            if (animator != null) {
                animator.cancel();
            }
            this.A00 = null;
        }
    }
}
