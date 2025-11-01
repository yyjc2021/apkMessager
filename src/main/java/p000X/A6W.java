package p000X;

import android.animation.ValueAnimator;
import com.facebook.user.tiles.UserTileView;

/* loaded from: classes5.dex */
public final class A6W implements ValueAnimator.AnimatorUpdateListener {
    public ValueAnimator A00;
    public UserTileView A01;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C24750yX.A0G(valueAnimator, 0);
        if (this.A01 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iA01 = AnonymousClass001.A01(animatedValue);
            int i = 30 - iA01;
            UserTileView userTileView = this.A01;
            if (userTileView != null) {
                userTileView.setY(iA01);
            }
            UserTileView userTileView2 = this.A01;
            if (userTileView2 != null) {
                userTileView2.setElevation(i);
            }
        }
    }
}
