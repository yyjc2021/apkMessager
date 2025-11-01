package p000X;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: X.Juj */
/* loaded from: classes8.dex */
public final class C42058Juj implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ J7l A01;
    public final /* synthetic */ boolean A02;

    public C42058Juj(View view, J7l j7l, boolean z) {
        this.A01 = j7l;
        this.A00 = view;
        this.A02 = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C24750yX.A0G(valueAnimator, 0);
        float fA00 = AbstractC22361AkM.A00(valueAnimator);
        J7l j7l = this.A01;
        int i = (int) (j7l.A04 * fA00);
        int i2 = (int) (j7l.A00 * fA00);
        int i3 = (int) (j7l.A03 * fA00);
        int i4 = (int) (j7l.A01 * fA00);
        int i5 = (int) (fA00 * j7l.A02);
        this.A00.setPadding(i, i, i, i2);
        boolean z = this.A02;
        View view = j7l.A08;
        if (z) {
            view.setPadding(0, i3, i5, i4);
        } else {
            view.setPadding(0, 0, 0, 0);
        }
    }
}
