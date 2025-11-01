package com.facebook.spherical.p110ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.orca.R$color.C01872;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC81593qX;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.EnumC41571rt;

/* loaded from: classes8.dex */
public class SphericalGyroAnimationView extends View {
    public Animator A00;
    public AnimatorSet A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public Paint A06;
    public RectF A07;
    public final ObjectAnimator A08;
    public static final int A09 = AbstractC81593qX.A02(28.0f);
    public static final int A0B = AbstractC81593qX.A02(2.0f);
    public static final int A0C = AbstractC81593qX.A02(1.0f);
    public static final int A0A = AbstractC81593qX.A02(3.0f);
    public static final int A0D = AbstractC81593qX.A02(15.0f);
    public static final int A0F = AbstractC81593qX.A02(13.0f);
    public static final int A0E = AbstractC81593qX.A02(4.0f);

    public SphericalGyroAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A05 = 0;
        this.A06 = AbstractC36435HSq.A0U();
        this.A07 = AbstractC36435HSq.A0a();
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        fArrA1Y[0] = this.A05;
        fArrA1Y[1] = 100.0f;
        this.A08 = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("offset", fArrA1Y));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        Paint paint = this.A06;
        AbstractC36435HSq.A1R(paint);
        Context context = getContext();
        EnumC41571rt enumC41571rt = EnumC41571rt.A04;
        C41611rx c41611rx = C41601rw.A02;
        paint.setColor(c41611rx.A03(context, enumC41571rt));
        paint.setAntiAlias(true);
        paint.setAlpha(StringTreeSet.OFFSET_BASE_ENCODING);
        RectF rectF = this.A07;
        float f = this.A02;
        float f2 = A09;
        float f3 = A0A;
        float f4 = this.A03;
        rectF.set((f - f2) - f3, (f4 - f2) - f3, f + f2 + f3, f4 + f2 + f3);
        canvas.drawOval(rectF, paint);
        float f5 = this.A02;
        float f6 = this.A05;
        float f7 = f5 - f6;
        float f8 = f5 + f6;
        float fMin = Math.min(f7, f8);
        float fMax = Math.max(f7, f8);
        paint.setStrokeWidth(A0C);
        AbstractC36435HSq.A1Q(paint);
        AbstractC36436HSr.A0w(context, paint, C01872._name_removed__res_0x7f18039c);
        paint.setAlpha(MapboxConstants.ANIMATION_DURATION_SHORT);
        float f9 = this.A03;
        rectF.set(fMin, f9 - f2, fMax, f9 + f2);
        canvas.drawOval(rectF, paint);
        canvas.rotate(3.0f, this.A02, this.A03);
        AbstractC36435HSq.A1R(paint);
        paint.setColor(c41611rx.A00(context));
        paint.setAlpha(51);
        float f10 = this.A02;
        float f11 = this.A03;
        float f12 = A0D;
        float f13 = this.A04 / 6.0f;
        rectF.set(f10 - f2, (f11 - f12) - f13, f10 + f2, f11 + f12 + f13);
        canvas.drawOval(rectF, paint);
        paint.setAlpha(255);
        AbstractC36436HSr.A0w(context, paint, C01872._name_removed__res_0x7f18039c);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        canvas.drawOval(rectF, paint);
        canvas.rotate(-3.0f, this.A02, this.A03);
        float f14 = this.A03;
        rectF.set(fMin, f14 - f2, fMax, f14 + f2);
        canvas.drawArc(rectF, this.A05 > 0 ? 90.0f : -90.0f, 360.0f, false, paint);
        paint.setStyle(style);
        AbstractC36436HSr.A0w(context, paint, C01872._name_removed__res_0x7f18039b);
        paint.setStrokeWidth(A0B);
        float f15 = this.A02;
        float f16 = this.A03;
        rectF.set(f15 - f2, f16 - f2, f15 + f2, f16 + f2);
        canvas.drawOval(rectF, paint);
        if (this.A05 >= 0) {
            float f17 = this.A03;
            rectF.set(fMin, f17 - f2, fMax, f17 + f2);
            canvas.clipRect(rectF);
            paint.setTextSize(A0F);
            AbstractC36437HSs.A18(c41611rx.A00(context), paint);
            paint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(getResources().getString(2132033363), this.A02, this.A03 + A0E, paint);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.A02 = r0 / 2;
        this.A03 = r1 / 2;
        super.onMeasure(i, i2);
    }

    public void setOffset(float f) {
        double d = (float) (((f * 4.537855971961473d) / 100.0d) + 0.8726646259971648d);
        double dTan = Math.tan(d);
        float fSqrt = (float) ((1.0f * 0.75f) / Math.sqrt((0.75f * 0.75f) + (((1.0f * 1.0f) * dTan) * dTan)));
        double d2 = d % 6.283185307179586d;
        if (d2 > 1.5707963267948966d && d2 < 4.71238898038469d) {
            fSqrt = -fSqrt;
        }
        this.A05 = (int) (A09 * fSqrt);
        this.A04 = (-r0) / 2;
        invalidate();
    }

    public SphericalGyroAnimationView(Context context) {
        this(context, null);
    }

    public SphericalGyroAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
