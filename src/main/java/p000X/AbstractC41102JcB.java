package p000X;

import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JcB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41102JcB {
    public static final void A00(Context context, View view, int i) {
        C24750yX.A0G(view, 1);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, C0CS.A00(context, i), 0.0f);
        translateAnimation.setDuration(250L);
        translateAnimation.setInterpolator(new OvershootInterpolator(1.0f));
        translateAnimation.setFillAfter(true);
        view.startAnimation(translateAnimation);
    }

    @NeverInline
    public static final void A01(View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(250L);
        alphaAnimation.setAnimationListener(new K18(view, 3));
        view.startAnimation(alphaAnimation);
    }
}
