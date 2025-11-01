package com.facebook.quicksilver.views.loading.progress;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C22808As2;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CircularProgressView extends View {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public ValueAnimator A06;
    public List A07;
    public boolean A08;
    public int A09;
    public final float A0A;
    public final float A0B;
    public final long A0C;
    public final float A0D;
    public final float A0E;
    public final Paint A0F;
    public final Paint A0G;
    public final RectF A0H;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularProgressView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public final void A00() {
        this.A08 = true;
        if (this.A07 == null) {
            this.A07 = AnonymousClass001.A0t();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.A0A);
            long j = this.A0C;
            valueAnimatorOfFloat.setDuration(j);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setRepeatCount(-1);
            C22808As2.A01(valueAnimatorOfFloat, this, 19);
            List list = this.A07;
            if (list != null) {
                list.add(valueAnimatorOfFloat);
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(-1.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(j);
            valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat2.setRepeatCount(-1);
            C22808As2.A01(valueAnimatorOfFloat2, this, 20);
            List list2 = this.A07;
            if (list2 != null) {
                list2.add(valueAnimatorOfFloat2);
            }
        }
        boolean z = this.A08;
        List<Animator> list3 = this.A07;
        if (list3 != null) {
            for (Animator animator : list3) {
                if (z) {
                    C0ID.A00(animator);
                } else {
                    animator.cancel();
                }
            }
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-291789545);
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.A06;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        List list = this.A07;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).cancel();
            }
        }
        C0DX.A0C(886869394, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        C24750yX.A0G(canvas, 0);
        RectF rectF = this.A0H;
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.A0F);
        if (!this.A08) {
            canvas.drawArc(rectF, 270.0f, this.A03, false, this.A0G);
            this.A00 = this.A03;
            return;
        }
        float f2 = this.A01;
        if (f2 > 0.0f) {
            f = this.A02 - this.A0D;
        } else {
            f2 = -f2;
            f = (this.A02 - this.A0D) - f2;
        }
        canvas.drawArc(rectF, f, f2 + this.A0E, false, this.A0G);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1307633685);
        super.onSizeChanged(i, i2, i3, i4);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fMin = (Math.min(getWidth(), getHeight()) / 2.0f) - this.A09;
        this.A0H.set(width - fMin, height - fMin, width + fMin, height + fMin);
        C0DX.A0C(1158657599, iA06);
    }

    public final void setProgress(int i, int i2) {
        int i3;
        int i4 = this.A05;
        if (i > i4) {
            int i5 = (i - i4) * i2;
            this.A05 = i;
            int i6 = this.A04;
            if (i > i6) {
                this.A05 = i6;
                i = i6;
            }
            if (i < 0) {
                this.A05 = 0;
            }
            ValueAnimator valueAnimator = this.A06;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.A03 = this.A00;
            invalidate();
            int i7 = this.A04;
            if (i7 > 0 && (i3 = this.A05) > 0) {
                this.A03 = (i3 * 360.0f) / i7;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.A00, this.A03);
            this.A06 = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(i5);
            }
            ValueAnimator valueAnimator2 = this.A06;
            if (valueAnimator2 != null) {
                valueAnimator2.setInterpolator(new DecelerateInterpolator());
            }
            ValueAnimator valueAnimator3 = this.A06;
            if (valueAnimator3 != null) {
                C22808As2.A01(valueAnimator3, this, 18);
            }
            ValueAnimator valueAnimator4 = this.A06;
            if (valueAnimator4 != null) {
                C0ID.A00(valueAnimator4);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0C = 1000L;
        this.A0D = 10.0f;
        float f = 10.0f * 2.0f;
        this.A0E = f;
        this.A0B = 180.0f;
        this.A0A = (360.0f - 180.0f) - f;
        this.A0H = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC43441vY.A0J, 0, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            int color = typedArrayObtainStyledAttributes.getColor(6, -1);
            int color2 = typedArrayObtainStyledAttributes.getColor(5, -16777216);
            float dimension = typedArrayObtainStyledAttributes.getDimension(7, 5.0f);
            this.A09 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, C0CS.A00(context, 5.0f));
            boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint(1);
            paint.setColor(color);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint.Cap cap = Paint.Cap.BUTT;
            paint.setStrokeCap(cap);
            paint.setStrokeWidth(dimension);
            this.A0F = paint;
            Paint paint2 = new Paint(1);
            paint2.setColor(color2);
            paint2.setStyle(style);
            paint2.setStrokeCap(cap);
            paint2.setStrokeWidth(dimension);
            this.A0G = paint2;
            this.A05 = 0;
            this.A04 = 100;
            this.A02 = 0.0f;
            this.A01 = 0.0f;
            this.A03 = 0.0f;
            this.A00 = 0.0f;
            if (z) {
                A00();
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ CircularProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
