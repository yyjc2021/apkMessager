package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.systrace.Systrace;

/* renamed from: X.Hic, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37105Hic extends Drawable implements Animatable {
    public static final TimeInterpolator A0D = new C42051Juc();
    public float A00;
    public int A01;
    public long A02;
    public AnimatorSet A03;
    public ValueAnimator A04;
    public D50 A05;
    public EnumC25909CJh A06;
    public boolean A07;
    public boolean A08;
    public final Paint A0B = AbstractC36435HSq.A0U();
    public final RectF A0C = AbstractC36435HSq.A0a();
    public final Paint A0A = AbstractC36435HSq.A0U();
    public final ValueAnimator.AnimatorUpdateListener A09 = new C36458HTw(this, 4);

    public static final ValueAnimator A00(C37105Hic c37105Hic) {
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(Math.round(30.599998f), Math.round(10.2f));
        if (valueAnimatorA0R != null) {
            valueAnimatorA0R.addUpdateListener(c37105Hic.A09);
            valueAnimatorA0R.setRepeatCount(-1);
            valueAnimatorA0R.setDuration(2000L);
            valueAnimatorA0R.setInterpolator(A0D);
        }
        C24750yX.A0F(valueAnimatorA0R);
        return valueAnimatorA0R;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        EnumC25909CJh enumC25909CJh = this.A06;
        if (enumC25909CJh == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iOrdinal = enumC25909CJh.ordinal();
        if (iOrdinal == 0) {
            canvas.drawRect(this.A0C, this.A0B);
        } else if (iOrdinal == 1) {
            RectF rectF = this.A0C;
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            if (fWidth > fHeight) {
                fWidth = fHeight;
            }
            canvas.drawCircle(fCenterX, fCenterY, fWidth / 2.0f, this.A0B);
        } else if (iOrdinal == 2) {
            RectF rectF2 = this.A0C;
            float f = this.A01;
            canvas.drawRoundRect(rectF2, f, f, this.A0B);
        } else if (iOrdinal == 3) {
            RectF rectF3 = this.A0C;
            float fWidth2 = rectF3.width();
            float fHeight2 = rectF3.height();
            if (fWidth2 > fHeight2) {
                fWidth2 = fHeight2;
            }
            canvas.drawPath(JFU.A00((int) fWidth2), this.A0B);
        }
        if (this.A08) {
            Paint paint = this.A0A;
            float currentPlayTime = (this.A04 != null ? r0.getCurrentPlayTime() : 0L) / this.A02;
            if (currentPlayTime > 1.0f) {
                currentPlayTime = 1.0f;
            }
            paint.setAlpha(AbstractC36435HSq.A0A(255.0f, AbstractC36435HSq.A00(this.A00, 0.0f, currentPlayTime)));
            EnumC25909CJh enumC25909CJh2 = this.A06;
            if (enumC25909CJh2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iOrdinal2 = enumC25909CJh2.ordinal();
            if (iOrdinal2 == 0) {
                canvas.drawRect(this.A0C, paint);
                return;
            }
            if (iOrdinal2 == 1) {
                RectF rectF4 = this.A0C;
                float fCenterX2 = rectF4.centerX();
                float fCenterY2 = rectF4.centerY();
                float fWidth3 = rectF4.width();
                float fHeight3 = rectF4.height();
                if (fWidth3 > fHeight3) {
                    fWidth3 = fHeight3;
                }
                canvas.drawCircle(fCenterX2, fCenterY2, fWidth3 / 2.0f, paint);
                return;
            }
            if (iOrdinal2 == 2) {
                RectF rectF5 = this.A0C;
                float f2 = this.A01;
                canvas.drawRoundRect(rectF5, f2, f2, paint);
            } else if (iOrdinal2 == 3) {
                RectF rectF6 = this.A0C;
                float fWidth4 = rectF6.width();
                float fHeight4 = rectF6.height();
                if (fWidth4 > fHeight4) {
                    fWidth4 = fHeight4;
                }
                canvas.drawPath(JFU.A00((int) fWidth4), paint);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        AnimatorSet animatorSet;
        ValueAnimator valueAnimator = this.A04;
        return (valueAnimator != null && valueAnimator.isStarted()) || ((animatorSet = this.A03) != null && animatorSet.isStarted());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A0C.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A0B;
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
        Systrace.A07(new KWA(this, new C41797Jnk(), AbstractC22352AkD.A0x()), "glimmer_drawable_start");
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Animator animator = this.A03;
        if (animator == null && (animator = this.A04) == null) {
            return;
        }
        animator.cancel();
    }
}
