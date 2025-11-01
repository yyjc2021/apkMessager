package com.facebook.rtc.views.common;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.widget.FacebookProgressCircleView;
import p000X.C1921693w;
import p000X.C1921793z;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class CountdownView extends FrameLayout {
    public int A00;
    public ValueAnimator A01;
    public TextView A02;
    public C1921793z A03;
    public FacebookProgressCircleView A04;
    public boolean A05;
    public boolean A06;
    public int A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountdownView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        Context context = getContext();
        TextView textView = new TextView(context);
        this.A02 = textView;
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TextView textView2 = this.A02;
        if (textView2 == null) {
            C24750yX.A0F(textView2);
        }
        textView2.setPadding(0, 0, 0, 4);
        addView(this.A02);
        TextView textView3 = this.A02;
        if (textView3 == null) {
            C24750yX.A0F(textView3);
        }
        textView3.setTextColor(-1);
        TextView textView4 = this.A02;
        if (textView4 == null) {
            C24750yX.A0F(textView4);
        }
        textView4.setGravity(17);
        FacebookProgressCircleView facebookProgressCircleView = new FacebookProgressCircleView(context);
        this.A04 = facebookProgressCircleView;
        facebookProgressCircleView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.A04);
        this.A07 = (int) Math.ceil(TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics()));
        FacebookProgressCircleView facebookProgressCircleView2 = this.A04;
        if (facebookProgressCircleView2 == null) {
            C24750yX.A0F(facebookProgressCircleView2);
        }
        int i = this.A07;
        facebookProgressCircleView2.A05 = i;
        facebookProgressCircleView2.A07.setStrokeWidth(i);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(100, 0);
        this.A01 = valueAnimatorOfInt;
        if (valueAnimatorOfInt == null) {
            C24750yX.A0F(valueAnimatorOfInt);
        }
        valueAnimatorOfInt.addUpdateListener(new C1921693w(this, 1));
        ValueAnimator valueAnimator = this.A01;
        if (valueAnimator == null) {
            C24750yX.A0F(valueAnimator);
        }
        valueAnimator.setInterpolator(new LinearInterpolator());
        this.A00 = 3;
        ValueAnimator valueAnimator2 = this.A01;
        if (valueAnimator2 == null) {
            C24750yX.A0F(valueAnimator2);
        }
        valueAnimator2.setDuration(this.A00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        FacebookProgressCircleView facebookProgressCircleView = this.A04;
        C24750yX.A0F(facebookProgressCircleView);
        facebookProgressCircleView.setSize(getMeasuredWidth() - this.A07);
        float measuredWidth = (int) (getMeasuredWidth() / getResources().getDisplayMetrics().density);
        float f = this.A05 ? 0.4f : 0.5f;
        TextView textView = this.A02;
        C24750yX.A0F(textView);
        textView.setTextSize(2, measuredWidth * f);
    }

    public final void setColor(int i) {
        TextView textView = this.A02;
        if (textView == null) {
            C24750yX.A0F(textView);
        }
        textView.setTextColor(i);
        FacebookProgressCircleView facebookProgressCircleView = this.A04;
        if (facebookProgressCircleView == null) {
            C24750yX.A0F(facebookProgressCircleView);
        }
        facebookProgressCircleView.A02 = i;
        facebookProgressCircleView.A04 = i;
        facebookProgressCircleView.A07.setColor(i);
        if (facebookProgressCircleView.A09) {
            FacebookProgressCircleView.A01(facebookProgressCircleView);
        }
        facebookProgressCircleView.invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountdownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }
}
