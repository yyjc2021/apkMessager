package p000X;

import android.animation.ObjectAnimator;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.JSb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40782JSb {
    public boolean A00;
    public final ObjectAnimator A01;
    public final ObjectAnimator A02;
    public final BetterTextView A03;

    public C40782JSb(BetterTextView betterTextView) {
        C24750yX.A0G(betterTextView, 1);
        this.A03 = betterTextView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(betterTextView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(250L);
        C36896Hf6.A00(objectAnimatorOfFloat, this, 12);
        this.A02 = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.A03, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(250L);
        objectAnimatorOfFloat2.setStartDelay(500L);
        C36896Hf6.A00(objectAnimatorOfFloat2, this, 11);
        this.A01 = objectAnimatorOfFloat2;
    }
}
