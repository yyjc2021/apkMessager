package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC40991JaL;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C37096HiT;
import p000X.C39014Iem;
import p000X.C39015Ien;
import p000X.C40832JUj;
import p000X.JJ4;

/* loaded from: classes8.dex */
public class ShimmerFrameLayout extends FrameLayout {
    public boolean A00;
    public boolean A01;
    public final C37096HiT A02;
    public final Paint A03;

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A03 = AbstractC36435HSq.A0U();
        this.A02 = new C37096HiT();
        this.A01 = true;
        this.A00 = false;
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        setWillNotDraw(false);
        this.A02.setCallback(this);
        if (attributeSet == null) {
            A01(new C39014Iem().A00());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, JJ4.A00, 0, 0);
        try {
            AbstractC40991JaL c39015Ien = (typedArrayObtainStyledAttributes.hasValue(4) && typedArrayObtainStyledAttributes.getBoolean(4, false)) ? new C39015Ien() : new C39014Iem();
            c39015Ien.A05(typedArrayObtainStyledAttributes);
            A01(c39015Ien.A00());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void A01(C40832JUj c40832JUj) {
        int i;
        Paint paint;
        boolean zIsStarted;
        C37096HiT c37096HiT = this.A02;
        c37096HiT.A01 = c40832JUj;
        if (c40832JUj != null) {
            AbstractC36437HSs.A1E(c37096HiT.A03, c40832JUj.A0G ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN);
        }
        C37096HiT.A00(c37096HiT);
        if (c37096HiT.A01 != null) {
            ValueAnimator valueAnimator = c37096HiT.A00;
            if (valueAnimator != null) {
                zIsStarted = valueAnimator.isStarted();
                c37096HiT.A00.cancel();
                c37096HiT.A00.removeAllUpdateListeners();
            } else {
                zIsStarted = false;
            }
            float[] fArrA1Y = AbstractC36435HSq.A1Y();
            fArrA1Y[0] = 0.0f;
            C40832JUj c40832JUj2 = c37096HiT.A01;
            fArrA1Y[1] = (c40832JUj2.A0E / c40832JUj2.A0D) + 1.0f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
            c37096HiT.A00 = valueAnimatorOfFloat;
            AbstractC36437HSs.A1B(valueAnimatorOfFloat);
            c37096HiT.A00.setRepeatMode(c37096HiT.A01.A0B);
            c37096HiT.A00.setStartDelay(c37096HiT.A01.A0F);
            c37096HiT.A00.setRepeatCount(c37096HiT.A01.A0A);
            ValueAnimator valueAnimator2 = c37096HiT.A00;
            C40832JUj c40832JUj3 = c37096HiT.A01;
            valueAnimator2.setDuration(c40832JUj3.A0D + c40832JUj3.A0E);
            c37096HiT.A00.addUpdateListener(c37096HiT.A02);
            if (zIsStarted) {
                C0ID.A00(c37096HiT.A00);
            }
        }
        c37096HiT.invalidateSelf();
        if (c40832JUj == null || !c40832JUj.A0I) {
            i = 0;
            paint = null;
        } else {
            i = 2;
            paint = this.A03;
        }
        setLayerType(i, paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.A01) {
            this.A02.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1571718851);
        super.onAttachedToWindow();
        if (this.A01) {
            this.A02.A01();
        }
        C0DX.A0C(542711130, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1986135573);
        super.onDetachedFromWindow();
        this.A00 = false;
        C37096HiT c37096HiT = this.A02;
        ValueAnimator valueAnimator = c37096HiT.A00;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            c37096HiT.A00.cancel();
        }
        C0DX.A0C(1362900648, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A02.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        C37096HiT c37096HiT = this.A02;
        if (c37096HiT != null) {
            if (i != 0) {
                ValueAnimator valueAnimator = c37096HiT.A00;
                if (valueAnimator == null || !valueAnimator.isStarted()) {
                    return;
                }
                this.A00 = false;
                ValueAnimator valueAnimator2 = c37096HiT.A00;
                if (valueAnimator2 != null && valueAnimator2.isStarted()) {
                    c37096HiT.A00.cancel();
                }
                z = true;
            } else {
                if (!this.A00) {
                    return;
                }
                c37096HiT.A01();
                z = false;
            }
            this.A00 = z;
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A02;
    }

    public ShimmerFrameLayout(Context context) {
        super(context);
        this.A03 = AbstractC36435HSq.A0U();
        this.A02 = new C37096HiT();
        this.A01 = true;
        this.A00 = false;
        A00(context, null);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.A03 = AbstractC36435HSq.A0U();
        this.A02 = new C37096HiT();
        this.A01 = true;
        this.A00 = false;
        A00(context, attributeSet);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = AbstractC36435HSq.A0U();
        this.A02 = new C37096HiT();
        this.A01 = true;
        this.A00 = false;
        A00(context, attributeSet);
    }
}
