package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;

/* renamed from: X.Jul */
/* loaded from: classes8.dex */
public final class C42060Jul implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2278$t;
    public final Object A00;
    public final boolean A01;

    public C42060Jul(int i, Object obj, boolean z) {
        this.f2278$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction;
        View view;
        switch (this.f2278$t) {
            case 0:
                int iA02 = AbstractC36439HSu.A02(valueAnimator);
                View view2 = (View) this.A00;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (this.A01) {
                    layoutParams.height = iA02;
                } else {
                    layoutParams.width = iA02;
                }
                view2.setLayoutParams(layoutParams);
                return;
            case 1:
                int iA022 = AbstractC36439HSu.A02(valueAnimator);
                MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = (MontageViewerSwipeableMediaPickerContainerView) this.A00;
                View view3 = montageViewerSwipeableMediaPickerContainerView.A00;
                C24750yX.A0F(view3);
                view3.getLayoutParams().height = iA022;
                view3.requestLayout();
                animatedFraction = valueAnimator.getAnimatedFraction();
                view = montageViewerSwipeableMediaPickerContainerView.A01;
                C24750yX.A0F(view);
                if (this.A01) {
                    animatedFraction = 1.0f - animatedFraction;
                    break;
                }
                break;
            default:
                C24750yX.A0G(valueAnimator, 0);
                float fA00 = AbstractC22361AkM.A00(valueAnimator);
                AbstractC39237Ik9 abstractC39237Ik9 = (AbstractC39237Ik9) this.A00;
                C38289IEz c38289IEz = ((C39003Ieb) abstractC39237Ik9).A04;
                if (c38289IEz != null && (c38289IEz.A03 != null || c38289IEz.A02 != null)) {
                    abstractC39237Ik9.A0A.setAlpha(fA00);
                }
                animatedFraction = this.A01 ? 1.0f - valueAnimator.getAnimatedFraction() : valueAnimator.getAnimatedFraction();
                abstractC39237Ik9.A0B.setAlpha(animatedFraction);
                abstractC39237Ik9.A0E.setAlpha(animatedFraction);
                abstractC39237Ik9.A0F.setAlpha(animatedFraction);
                view = abstractC39237Ik9.A0C;
                break;
        }
        view.setAlpha(animatedFraction);
    }
}
