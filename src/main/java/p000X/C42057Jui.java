package p000X;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.facebook.messaging.media.viewer.adapter.MediaViewPager;

/* renamed from: X.Jui, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42057Jui implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ ViewGroup.LayoutParams A01;
    public final /* synthetic */ MediaViewPager A02;

    public C42057Jui(ViewGroup.LayoutParams layoutParams, MediaViewPager mediaViewPager, int i) {
        this.A02 = mediaViewPager;
        this.A00 = i;
        this.A01 = layoutParams;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C24750yX.A0G(valueAnimator, 0);
        int iA03 = AbstractC36439HSu.A03(valueAnimator);
        MediaViewPager mediaViewPager = this.A02;
        mediaViewPager.setTranslationY(iA03);
        if (iA03 == this.A00) {
            this.A01.height = 0;
            mediaViewPager.requestLayout();
        }
    }
}
