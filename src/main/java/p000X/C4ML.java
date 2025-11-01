package p000X;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* renamed from: X.4ML */
/* loaded from: classes3.dex */
public final class C4ML extends Animation {

    /* renamed from: $t */
    public final int f347$t;
    public final Object A00;

    public C4ML(SwipeRefreshLayout swipeRefreshLayout, int i) {
        this.f347$t = i;
        this.A00 = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        int i = this.f347$t;
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) this.A00;
        switch (i) {
            case 0:
                swipeRefreshLayout.setAnimationProgress(f);
                break;
            case 1:
                int iAbs = swipeRefreshLayout.A05 - Math.abs(swipeRefreshLayout.A04);
                swipeRefreshLayout.A06((swipeRefreshLayout.A02 + ((int) ((iAbs - r1) * f))) - swipeRefreshLayout.A0A.getTop());
                C43501vf c43501vf = swipeRefreshLayout.A0B;
                float f2 = 1.0f - f;
                C43521vh c43521vh = c43501vf.A05;
                if (f2 != c43521vh.A00) {
                    c43521vh.A00 = f2;
                }
                c43501vf.invalidateSelf();
                break;
            default:
                swipeRefreshLayout.A06((swipeRefreshLayout.A02 + ((int) ((swipeRefreshLayout.A04 - r1) * f))) - swipeRefreshLayout.A0A.getTop());
                break;
        }
    }
}
