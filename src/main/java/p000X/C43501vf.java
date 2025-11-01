package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: X.1vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43501vf extends Drawable implements Animatable {
    public static final Interpolator A06 = new LinearInterpolator();
    public static final Interpolator A07 = new C43511vg();
    public static final int[] A08 = {-16777216};
    public float A00;
    public float A01;
    public Animator A02;
    public Resources A03;
    public boolean A04;
    public final C43521vh A05;

    public C43501vf(Context context) {
        if (context == null) {
            C06D.A02(context);
            throw C0RU.createAndThrow();
        }
        this.A03 = context.getResources();
        C43521vh c43521vh = new C43521vh();
        this.A05 = c43521vh;
        int[] iArr = A08;
        c43521vh.A0G = iArr;
        c43521vh.A0C = 0;
        c43521vh.A0D = iArr[0];
        c43521vh.A08 = 2.5f;
        c43521vh.A0J.setStrokeWidth(2.5f);
        invalidateSelf();
        final C43521vh c43521vh2 = this.A05;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1vi
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fA00 = C18N.A00(valueAnimator.getAnimatedValue());
                C43501vf c43501vf = this;
                C43521vh c43521vh3 = c43521vh2;
                c43501vf.A01(c43521vh3, fA00);
                c43501vf.A02(c43521vh3, fA00, false);
                c43501vf.invalidateSelf();
            }
        });
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(A06);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: X.1vj
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                C43501vf c43501vf = this;
                C43521vh c43521vh3 = c43521vh2;
                c43501vf.A02(c43521vh3, 1.0f, true);
                c43521vh3.A07 = c43521vh3.A04;
                c43521vh3.A05 = c43521vh3.A01;
                c43521vh3.A06 = c43521vh3.A03;
                int i = c43521vh3.A0C + 1;
                int[] iArr2 = c43521vh3.A0G;
                int length = i % iArr2.length;
                c43521vh3.A0C = length;
                c43521vh3.A0D = iArr2[length];
                if (!c43501vf.A04) {
                    c43501vf.A01 += 1.0f;
                    return;
                }
                c43501vf.A04 = false;
                animator.cancel();
                animator.setDuration(1332L);
                C0ID.A00(animator);
                if (c43521vh3.A0F) {
                    c43521vh3.A0F = false;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                this.A01 = 0.0f;
            }
        });
        this.A02 = valueAnimatorOfFloat;
    }

    public void A00(int i) {
        float f = 10.0f;
        float f2 = 5.0f;
        float f3 = 7.5f;
        float f4 = 2.5f;
        if (i == 0) {
            f = 12.0f;
            f2 = 6.0f;
            f3 = 11.0f;
            f4 = 3.0f;
        }
        C43521vh c43521vh = this.A05;
        float f5 = this.A03.getDisplayMetrics().density;
        float f6 = f4 * f5;
        c43521vh.A08 = f6;
        c43521vh.A0J.setStrokeWidth(f6);
        c43521vh.A02 = f3 * f5;
        c43521vh.A0C = 0;
        c43521vh.A0D = c43521vh.A0G[0];
        c43521vh.A0B = (int) (f * f5);
        c43521vh.A0A = (int) (f2 * f5);
        invalidateSelf();
    }

    public void A01(C43521vh c43521vh, float f) {
        int i;
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = c43521vh.A0G;
            int i2 = c43521vh.A0C;
            int i3 = iArr[i2];
            int i4 = iArr[(i2 + 1) % iArr.length];
            i = ((((i3 >> 24) & 255) + ((int) ((((i4 >> 24) & 255) - r8) * f2))) << 24) | ((((i3 >> 16) & 255) + ((int) ((((i4 >> 16) & 255) - r7) * f2))) << 16) | ((((i3 >> 8) & 255) + ((int) ((((i4 >> 8) & 255) - r6) * f2))) << 8) | ((i3 & 255) + ((int) (f2 * ((i4 & 255) - r4))));
        } else {
            i = c43521vh.A0G[c43521vh.A0C];
        }
        c43521vh.A0D = i;
    }

    public void A02(C43521vh c43521vh, float f, boolean z) {
        float interpolation;
        float interpolation2;
        if (this.A04) {
            A01(c43521vh, f);
            float f2 = c43521vh.A06;
            float fFloor = (float) (Math.floor(f2 / 0.8f) + 1.0d);
            float f3 = c43521vh.A07;
            float f4 = c43521vh.A05;
            c43521vh.A04 = f3 + (((f4 - 0.01f) - f3) * f);
            c43521vh.A01 = f4;
            c43521vh.A03 = f2 + ((fFloor - f2) * f);
            return;
        }
        if (f != 1.0f || z) {
            float f5 = c43521vh.A06;
            if (f < 0.5f) {
                interpolation2 = c43521vh.A07;
                interpolation = (A07.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation2;
            } else {
                interpolation = c43521vh.A07 + 0.79f;
                interpolation2 = interpolation - (((1.0f - A07.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
            }
            float f6 = f5 + (0.20999998f * f);
            float f7 = (f + this.A01) * 216.0f;
            c43521vh.A04 = interpolation2;
            c43521vh.A01 = interpolation;
            c43521vh.A03 = f6;
            this.A00 = f7;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.A00, bounds.exactCenterX(), bounds.exactCenterY());
        C43521vh c43521vh = this.A05;
        RectF rectF = c43521vh.A0K;
        float f = c43521vh.A02;
        float fMin = (c43521vh.A08 / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((c43521vh.A0B * c43521vh.A00) / 2.0f, c43521vh.A08 / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = c43521vh.A04;
        float f3 = c43521vh.A03;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((c43521vh.A01 + f3) * 360.0f) - f4;
        Paint paint = c43521vh.A0J;
        paint.setColor(c43521vh.A0D);
        paint.setAlpha(c43521vh.A09);
        float f6 = c43521vh.A08 / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, c43521vh.A0I);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, paint);
        if (c43521vh.A0F) {
            Path path = c43521vh.A0E;
            if (path == null) {
                Path path2 = new Path();
                c43521vh.A0E = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (c43521vh.A0B * c43521vh.A00) / 2.0f;
            c43521vh.A0E.moveTo(0.0f, 0.0f);
            c43521vh.A0E.lineTo(c43521vh.A0B * c43521vh.A00, 0.0f);
            Path path3 = c43521vh.A0E;
            float f9 = c43521vh.A0B;
            float f10 = c43521vh.A00;
            path3.lineTo((f9 * f10) / 2.0f, c43521vh.A0A * f10);
            c43521vh.A0E.offset((fMin2 + rectF.centerX()) - f8, rectF.centerY() + (c43521vh.A08 / 2.0f));
            c43521vh.A0E.close();
            Paint paint2 = c43521vh.A0H;
            paint2.setColor(c43521vh.A0D);
            paint2.setAlpha(c43521vh.A09);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(c43521vh.A0E, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A05.A09;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A02.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A05.A09 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A05.A0J.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        long j;
        Animator animator = this.A02;
        animator.cancel();
        C43521vh c43521vh = this.A05;
        float f = c43521vh.A04;
        c43521vh.A07 = f;
        float f2 = c43521vh.A01;
        c43521vh.A05 = f2;
        c43521vh.A06 = c43521vh.A03;
        if (f2 != f) {
            this.A04 = true;
            j = 666;
        } else {
            c43521vh.A0C = 0;
            c43521vh.A0D = c43521vh.A0G[0];
            c43521vh.A07 = 0.0f;
            c43521vh.A05 = 0.0f;
            c43521vh.A06 = 0.0f;
            c43521vh.A04 = 0.0f;
            c43521vh.A01 = 0.0f;
            c43521vh.A03 = 0.0f;
            j = 1332;
        }
        animator.setDuration(j);
        C0ID.A00(animator);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.A02.cancel();
        this.A00 = 0.0f;
        C43521vh c43521vh = this.A05;
        if (c43521vh.A0F) {
            c43521vh.A0F = false;
        }
        c43521vh.A0C = 0;
        c43521vh.A0D = c43521vh.A0G[0];
        c43521vh.A07 = 0.0f;
        c43521vh.A05 = 0.0f;
        c43521vh.A06 = 0.0f;
        c43521vh.A04 = 0.0f;
        c43521vh.A01 = 0.0f;
        c43521vh.A03 = 0.0f;
        invalidateSelf();
    }
}
