package p000X;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;

/* renamed from: X.Jug, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42055Jug implements ValueAnimator.AnimatorUpdateListener {
    public final Drawable A00;
    public final /* synthetic */ C40260J7a A01;

    public C42055Jug(Drawable drawable, C40260J7a c40260J7a) {
        this.A01 = c40260J7a;
        this.A00 = drawable;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.A00.setLevel(AnonymousClass001.A01(valueAnimator.getAnimatedValue()));
    }
}
