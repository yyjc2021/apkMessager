package p000X;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.animation.DecelerateInterpolator;

/* renamed from: X.Lv3 */
/* loaded from: classes9.dex */
public final class C46253Lv3 extends AnonymousClass438 {
    public C47778Mo2 A00;
    public boolean A01;

    public C46253Lv3() {
        this.A04.setStrokeCap(Paint.Cap.ROUND);
        invalidateSelf();
        A00();
    }

    @Override // p000X.AnonymousClass438
    public void A00() {
        this.A01 = false;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<C46253Lv3, Float>) this.A06, 0.0f, 1.0f);
        C24750yX.A0C(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.addListener(new LE6(this, 3));
        this.A03 = objectAnimatorOfFloat;
    }
}
