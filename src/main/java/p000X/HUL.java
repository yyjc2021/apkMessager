package p000X;

import android.animation.AnimatorSet;
import android.widget.LinearLayout;

/* loaded from: classes8.dex */
public final class HUL extends LinearLayout {
    public AnimatorSet A00;
    public HUK A01;

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        AnimatorSet animatorSet;
        int iA06 = C0DX.A06(-327638327);
        super.onAttachedToWindow();
        AnimatorSet animatorSet2 = this.A00;
        if ((animatorSet2 == null || !animatorSet2.isStarted()) && (animatorSet = this.A00) != null) {
            C0ID.A00(animatorSet);
        }
        C0DX.A0C(-1882049637, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AnimatorSet animatorSet;
        int iA06 = C0DX.A06(1586378804);
        super.onDetachedFromWindow();
        AnimatorSet animatorSet2 = this.A00;
        if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = this.A00) != null) {
            animatorSet.end();
        }
        C0DX.A0C(1359596737, iA06);
    }
}
