package p000X;

import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* renamed from: X.HeP */
/* loaded from: classes8.dex */
public final class C36854HeP extends Drawable implements Animatable {
    public static final ArgbEvaluator A08 = new ArgbEvaluator();
    public static final TimeInterpolator A09 = new C36855HeQ();
    public boolean A00;
    public final Paint A01;
    public final float A02;
    public final ValueAnimator.AnimatorUpdateListener A03;
    public final ValueAnimator A04;
    public final RectF A05;
    public final EnumC36870Hef A06;
    public final float[] A07;

    public C36854HeP(C40179J3t c40179J3t, C40179J3t c40179J3t2, EnumC36870Hef enumC36870Hef, float[] fArr, float f, int i, int i2, boolean z) {
        float f2;
        float f3;
        C24750yX.A0G(enumC36870Hef, 2);
        this.A06 = enumC36870Hef;
        C36856HeR c36856HeR = new C36856HeR(i2, 2, this);
        this.A03 = c36856HeR;
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A01 = paintA0U;
        this.A05 = AbstractC36435HSq.A0a();
        AbstractC36435HSq.A1R(paintA0U);
        paintA0U.setAntiAlias(true);
        this.A02 = f;
        this.A07 = fArr;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.A04 = valueAnimator;
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(c36856HeR);
        valueAnimator.setStartDelay((i % 10) * 200);
        valueAnimator.setDuration(2000L);
        valueAnimator.setInterpolator(A09);
        valueAnimator.setEvaluator(A08);
        if (z) {
            f2 = c40179J3t2.A00;
            f3 = c40179J3t2.A01;
        } else {
            f2 = c40179J3t.A00;
            f3 = c40179J3t.A01;
        }
        float[] fArrA1a = AbstractC36436HSr.A1a(f2, 2);
        fArrA1a[1] = f3;
        valueAnimator.setFloatValues(fArrA1a);
        paintA0U.setColor(AbstractC36835He4.A00(i2, f2));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float[] fArr;
        C24750yX.A0G(canvas, 0);
        int iOrdinal = this.A06.ordinal();
        if (iOrdinal == 0) {
            RectF rectF = this.A05;
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, this.A01);
        } else if (iOrdinal != 1 || (fArr = this.A07) == null) {
            RectF rectF2 = this.A05;
            float f = this.A02;
            canvas.drawRoundRect(rectF2, f, f, this.A01);
        } else {
            Path pathA0W = AbstractC36435HSq.A0W();
            pathA0W.addRoundRect(this.A05, fArr, Path.Direction.CW);
            canvas.drawPath(pathA0W, this.A01);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A04.isStarted();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A05.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A01;
        if (paint.getAlpha() != i) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (!z) {
            this.A04.cancel();
        } else if (this.A00) {
            C0ID.A00(this.A04);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (AbstractC47550MkG.A00) {
            return;
        }
        C0ID.A00(this.A04);
        this.A00 = true;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.A04.cancel();
        this.A00 = false;
    }
}
