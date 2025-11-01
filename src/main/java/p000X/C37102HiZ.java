package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37102HiZ extends Drawable implements Animatable {
    public static final TimeInterpolator A08 = new C42052Jud();
    public int A00;
    public int A01;
    public ValueAnimator A02;
    public Integer A03;
    public boolean A04;
    public final Paint A06 = AbstractC36435HSq.A0U();
    public final RectF A07 = AbstractC36435HSq.A0a();
    public final ValueAnimator.AnimatorUpdateListener A05 = new C36458HTw(this, 28);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Integer num = this.A03;
        if (num == null) {
            throw AnonymousClass001.A0O();
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            canvas.drawRect(this.A07, this.A06);
            return;
        }
        if (iIntValue == 1) {
            RectF rectF = this.A07;
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (float) (Math.min(rectF.width(), rectF.height()) / 2.0d), this.A06);
        } else if (iIntValue == 2) {
            RectF rectF2 = this.A07;
            float f = this.A00;
            canvas.drawRoundRect(rectF2, f, f, this.A06);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ValueAnimator valueAnimator = this.A02;
        if (valueAnimator == null) {
            return false;
        }
        return valueAnimator.isStarted();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A07.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A06;
        if (paint.getAlpha() != i) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        ValueAnimator valueAnimator = this.A02;
        if (valueAnimator == null) {
            throw AnonymousClass001.A0P("Animator is not prepared!");
        }
        if (AnonymousClass050.isEndToEndTestRun) {
            return;
        }
        C0ID.A00(valueAnimator);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        ValueAnimator valueAnimator = this.A02;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
