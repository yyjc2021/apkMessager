package p000X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* renamed from: X.Hkw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37232Hkw extends View {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public ValueAnimator A0A;
    public Paint.Style A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public boolean A0F;

    public final void A00() {
        int i;
        ValueAnimator valueAnimator = this.A0A;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            this.A08 = 0;
            float f = this.A0E;
            float f2 = f * this.A04;
            float f3 = f * this.A00;
            float f4 = f * this.A01;
            float[] fArrA1Y = AbstractC36435HSq.A1Y();
            fArrA1Y[0] = f2;
            fArrA1Y[1] = f3;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
            this.A0A = valueAnimatorOfFloat;
            C24750yX.A0F(valueAnimatorOfFloat);
            valueAnimatorOfFloat.setDuration(2000L);
            ValueAnimator valueAnimator2 = this.A0A;
            C24750yX.A0F(valueAnimator2);
            AbstractC36437HSs.A1B(valueAnimator2);
            ValueAnimator valueAnimator3 = this.A0A;
            C24750yX.A0F(valueAnimator3);
            HUM.A00(valueAnimator3, this, 14);
            ValueAnimator valueAnimator4 = this.A0A;
            C24750yX.A0F(valueAnimator4);
            valueAnimator4.addUpdateListener(new C42064Jup(this, f4, f3, f2));
            int i2 = this.A07;
            ValueAnimator valueAnimator5 = this.A0A;
            if (i2 > 0) {
                C24750yX.A0F(valueAnimator5);
                i = this.A07;
            } else {
                C24750yX.A0F(valueAnimator5);
                i = -1;
            }
            valueAnimator5.setRepeatCount(i);
            ValueAnimator valueAnimator6 = this.A0A;
            C24750yX.A0F(valueAnimator6);
            valueAnimator6.setStartDelay(100L);
            ValueAnimator valueAnimator7 = this.A0A;
            C24750yX.A0F(valueAnimator7);
            C0ID.A00(valueAnimator7);
        }
    }

    public final void A01() {
        ValueAnimator valueAnimator = this.A0A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.A02 = 0.0f;
        this.A03 = 0.0f;
        this.A0F = false;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(402458607);
        super.onAttachedToWindow();
        C0DX.A0C(-1098996074, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A02 != 0.0f) {
            Paint paintA0T = AbstractC36437HSs.A0T();
            paintA0T.setStyle(this.A0B);
            paintA0T.setStrokeWidth(((int) AbstractC36437HSs.A0X(this).density) * 2);
            paintA0T.setColor(this.A05);
            paintA0T.setAlpha(this.A06);
            canvas.drawCircle(this.A0C, this.A0D, this.A02, paintA0T);
            paintA0T.setAlpha(this.A09);
            canvas.drawCircle(this.A0C, this.A0D, this.A03, paintA0T);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iA06 = C0DX.A06(610518235);
        if (i == 0 && i2 == 0) {
            i5 = 767163146;
        } else {
            this.A0E = AbstractC36438HSt.A0C(this);
            this.A0C = AbstractC36435HSq.A0M(this);
            this.A0D = getHeight() / 2;
            A01();
            A00();
            i5 = 1314119710;
        }
        C0DX.A0C(i5, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        if (i != 0) {
            ValueAnimator valueAnimator = this.A0A;
            if (valueAnimator != null && valueAnimator.isStarted()) {
                A01();
                this.A0F = true;
            }
        } else if (this.A0F) {
            A00();
            this.A0F = false;
        }
        super.onVisibilityChanged(view, i);
    }
}
