package com.facebook.video.plugins;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.animation.Interpolator;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.spherical.p110ui.SphericalGyroAnimationView;
import com.facebook.spherical.p110ui.SphericalPhoneAnimationView;
import com.facebook.video.engine.api.VideoPlayerParams;
import p000X.AbstractC07540Bh;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36482HUz;
import p000X.C24750yX;
import p000X.C39140IhC;
import p000X.C6J9;
import p000X.HUM;
import p000X.JJ6;
import p000X.JOW;

/* loaded from: classes8.dex */
public final class Video360NuxAnimationPlugin extends AbstractC36482HUz {
    public SphericalGyroAnimationView A00;
    public SphericalPhoneAnimationView A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Video360NuxAnimationPlugin(Context context) {
        super(context, null, 0);
        C24750yX.A0G(context, 1);
        A0D(C01932._name_removed__res_0x7f1e0742);
        this.A00 = (SphericalGyroAnimationView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1502);
        this.A01 = (SphericalPhoneAnimationView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1503);
        this.A00.setVisibility(0);
        A0g(C39140IhC.A00(this, 62), C39140IhC.A00(this, 61), C39140IhC.A00(this, 63));
    }

    @Override // p000X.AbstractC36482HUz
    public void A0L() {
        A0N();
        super.A0L();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        SphericalGyroAnimationView sphericalGyroAnimationView = this.A00;
        AnimatorSet animatorSet = sphericalGyroAnimationView.A01;
        if (animatorSet != null && animatorSet.isStarted()) {
            sphericalGyroAnimationView.A01.end();
        }
        Animator animator = sphericalGyroAnimationView.A00;
        if (animator != null) {
            animator.end();
        }
        SphericalPhoneAnimationView sphericalPhoneAnimationView = this.A01;
        AnimatorSet animatorSet2 = sphericalPhoneAnimationView.A03;
        if (animatorSet2 == null || !animatorSet2.isStarted()) {
            return;
        }
        sphericalPhoneAnimationView.A03.end();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        if (videoPlayerParams == null || videoPlayerParams.A0Z == null) {
            this.A0D = true;
            return;
        }
        this.A0D = false;
        if (z) {
            SphericalGyroAnimationView sphericalGyroAnimationView = this.A00;
            sphericalGyroAnimationView.setAlpha(0.0f);
            ObjectAnimator objectAnimator = sphericalGyroAnimationView.A08;
            objectAnimator.setDuration(2000L);
            objectAnimator.setRepeatMode(1);
            objectAnimator.setRepeatCount(0);
            Interpolator interpolator = JJ6.A00;
            AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(sphericalGyroAnimationView, "alpha", 1.0f);
            Interpolator interpolator2 = JJ6.A00;
            objectAnimatorOfFloat.setInterpolator(interpolator2);
            objectAnimatorOfFloat.setDuration(0L);
            animatorSetA0Q.play(objectAnimatorOfFloat);
            animatorSetA0Q.play(objectAnimator).after(objectAnimatorOfFloat);
            sphericalGyroAnimationView.A01 = animatorSetA0Q;
            HUM.A00(animatorSetA0Q, sphericalGyroAnimationView, 16);
            JOW jow = new JOW(sphericalGyroAnimationView);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(sphericalGyroAnimationView, "alpha", 0.0f);
            objectAnimatorOfFloat2.setInterpolator(interpolator2);
            objectAnimatorOfFloat2.setDuration(300L);
            HUM.A00(objectAnimatorOfFloat2, jow, 17);
            sphericalGyroAnimationView.A00 = objectAnimatorOfFloat2;
            SphericalPhoneAnimationView sphericalPhoneAnimationView = this.A01;
            sphericalPhoneAnimationView.setAlpha(0.0f);
            sphericalPhoneAnimationView.A00 = 0.0f;
            float[] fArrA1Y = AbstractC36435HSq.A1Y();
            fArrA1Y[0] = 0.0f;
            fArrA1Y[1] = 100.0f;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(sphericalPhoneAnimationView, PropertyValuesHolder.ofFloat("offset", fArrA1Y));
            objectAnimatorOfPropertyValuesHolder.setDuration(2000L);
            objectAnimatorOfPropertyValuesHolder.setRepeatMode(1);
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(1);
            AnimatorSet animatorSetA0Q2 = AbstractC36435HSq.A0Q();
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(sphericalPhoneAnimationView, "alpha", 1.0f);
            objectAnimatorOfFloat3.setInterpolator(interpolator2);
            objectAnimatorOfFloat3.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(sphericalPhoneAnimationView, "alpha", 0.0f);
            objectAnimatorOfFloat4.setInterpolator(interpolator2);
            objectAnimatorOfFloat4.setDuration(300L);
            HUM.A00(objectAnimatorOfFloat4, null, 17);
            animatorSetA0Q2.play(objectAnimatorOfFloat3);
            animatorSetA0Q2.play(objectAnimatorOfPropertyValuesHolder).after(objectAnimatorOfFloat3);
            animatorSetA0Q2.play(objectAnimatorOfFloat4).after(objectAnimatorOfPropertyValuesHolder);
            animatorSetA0Q2.setStartDelay(5400L);
            sphericalPhoneAnimationView.A03 = animatorSetA0Q2;
        }
    }
}
