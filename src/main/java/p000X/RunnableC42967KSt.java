package p000X;

import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;

/* renamed from: X.KSt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42967KSt implements Runnable {
    public static final String __redex_internal_original_name = "DefaultSelfieCaptureOverlayFragment$setSelfieTopMarginAfterVisibilityChange$1";
    public final /* synthetic */ C39024Iew A00;

    public RunnableC42967KSt(C39024Iew c39024Iew) {
        this.A00 = c39024Iew;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39024Iew c39024Iew = this.A00;
        Interpolator interpolator = C39024Iew.A0N;
        ImageView imageView = c39024Iew.A02;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            RectF rectF = c39024Iew.A0H;
            float f = rectF.top;
            float f2 = f + ((rectF.bottom - f) / 2.0f);
            if (c39024Iew.A02 != null) {
                int measuredHeight = (int) (f2 - (r0.getMeasuredHeight() / 2.0f));
                if (marginLayoutParams.topMargin == measuredHeight) {
                    return;
                }
                marginLayoutParams.topMargin = measuredHeight;
                ImageView imageView2 = c39024Iew.A02;
                if (imageView2 != null) {
                    imageView2.requestLayout();
                    return;
                }
            }
        }
        C24750yX.A0O("selfieFaceWarning");
        throw C0RU.createAndThrow();
    }
}
