package com.facebook.browser.lite.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import java.util.regex.Pattern;
import p000X.AbstractC36435HSq;
import p000X.AbstractC48728NNx;
import p000X.C0ID;
import p000X.InterfaceC50550OYb;
import p000X.InterfaceC50561OYr;
import p000X.LLK;
import p000X.MOO;
import p000X.ODD;
import p000X.OZ4;

/* loaded from: classes9.dex */
public class BrowserLiteWrapperView extends LinearLayout {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public ObjectAnimator A04;
    public View A05;
    public ViewPropertyAnimator A06;
    public InterfaceC50561OYr A07;
    public OZ4 A08;
    public InterfaceC50550OYb A09;
    public MOO A0A;
    public boolean A0B;

    public BrowserLiteWrapperView(Context context) {
        super(context);
        this.A01 = 0;
        this.A0A = null;
    }

    public static void A00(BrowserLiteWrapperView browserLiteWrapperView) {
        if (browserLiteWrapperView.A02 != 2) {
            FragmentActivity activity = browserLiteWrapperView.A07.getActivity();
            Pattern pattern = AbstractC48728NNx.A01;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            browserLiteWrapperView.A03 = displayMetrics.heightPixels;
            int i = browserLiteWrapperView.A01;
            ViewGroup.LayoutParams layoutParams = browserLiteWrapperView.A05.getLayoutParams();
            int iArS = browserLiteWrapperView.A08.ArS();
            layoutParams.height = browserLiteWrapperView.A03 + iArS;
            browserLiteWrapperView.A05.setLayoutParams(layoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(((LLK) browserLiteWrapperView.A07).A0C);
            int i2 = browserLiteWrapperView.A03 - i;
            ((ViewGroup.LayoutParams) marginLayoutParamsA0i).height = i2;
            marginLayoutParamsA0i.setMargins(marginLayoutParamsA0i.leftMargin, -iArS, marginLayoutParamsA0i.rightMargin, marginLayoutParamsA0i.bottomMargin);
            ((LLK) browserLiteWrapperView.A07).A0C.setLayoutParams(marginLayoutParamsA0i);
            ViewGroup.LayoutParams layoutParams2 = browserLiteWrapperView.getLayoutParams();
            layoutParams2.height = browserLiteWrapperView.A03 + i2;
            browserLiteWrapperView.setLayoutParams(layoutParams2);
            browserLiteWrapperView.A00 = -i2;
        }
    }

    public void A01(int i, String str) {
        A02(null, new ODD(this, str, i), 0.0f, 300L);
        this.A0B = true;
    }

    public void A02(Interpolator interpolator, Runnable runnable, float f, long j) {
        if (this.A0B) {
            return;
        }
        float f2 = this.A00;
        if (f < f2) {
            f = f2;
        } else if (f > 0.0f) {
            f = 0.0f;
        }
        this.A04 = ObjectAnimator.ofFloat(this.A05, "alpha", (f / f2) * 0.4f).setDuration(j);
        ViewPropertyAnimator duration = animate().y(f).setDuration(j);
        this.A06 = duration;
        if (runnable != null) {
            duration.withEndAction(runnable);
        }
        if (interpolator != null) {
            this.A06.setInterpolator(interpolator);
            this.A04.setInterpolator(interpolator);
        }
        C0ID.A00(this.A04);
        this.A06.start();
    }

    public BrowserLiteWrapperView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = 0;
        this.A0A = null;
    }
}
