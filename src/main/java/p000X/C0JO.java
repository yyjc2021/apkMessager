package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.animation.Animation;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0JO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JO {
    public final AnimatorSet A00;
    public final Animation A01;

    @NeverInline
    public C0JO(Animator animator) {
        this.A01 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.A00 = animatorSet;
        animatorSet.play(animator);
    }

    public C0JO(Animation animation) {
        this.A01 = animation;
        this.A00 = null;
    }
}
