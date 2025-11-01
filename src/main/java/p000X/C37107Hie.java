package p000X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContextable;

/* renamed from: X.Hie, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37107Hie extends Drawable implements Animatable, Drawable.Callback, CallerContextable {
    public static final String __redex_internal_original_name = "MessageReactionsAnimationDrawable";
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public ValueAnimator A0A;
    public Paint A0B;
    public Paint A0C;
    public Paint A0D;
    public Paint A0E;
    public Rect A0F;
    public Rect A0G;
    public RectF A0H;
    public Drawable A0I;
    public float[] A0J;
    public float[] A0K;
    public PointF[] A0L;
    public PointF[] A0M;

    private final Path A00(int i) {
        RectF rectF = this.A0H;
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        float f = fCenterX - rectF.left;
        float f2 = i;
        float f3 = (fCenterY - rectF.top) + this.A05;
        matrixA0T.setScale((f + f2) / f, (f3 + f2) / f3, fCenterX, fCenterY);
        Path pathA0W = AbstractC36435HSq.A0W();
        float f4 = this.A03;
        pathA0W.addRoundRect(rectF, f4, f4, Path.Direction.CCW);
        pathA0W.transform(matrixA0T);
        return pathA0W;
    }

    private final void A01(Rect rect) {
        rect.top -= this.A04 + this.A01;
        int i = rect.left;
        int i2 = this.A07 + this.A09;
        rect.left = i - i2;
        rect.bottom += i2;
        rect.right += i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        AbstractC36437HSs.A1C(canvas);
        Rect rect = this.A0F;
        canvas.getClipBounds(rect);
        A01(rect);
        canvas.clipRect(rect);
        if (this.A02 > 0) {
            RectF rectF = this.A0H;
            float f = this.A03;
            canvas.drawRoundRect(rectF, f, f, this.A0D);
            canvas.drawText("+1", rectF.centerX() - (AbstractC36435HSq.A03(this.A0G) / 2.0f), rectF.centerY() + (r3.height() / 2.0f), this.A0E);
        }
        Drawable drawable = this.A0I;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        canvas.drawLines(this.A0J, this.A0B);
        canvas.drawLines(this.A0K, this.A0C);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        Rect rectCopyBounds = copyBounds();
        C24750yX.A0C(rectCopyBounds);
        A01(rectCopyBounds);
        return rectCopyBounds;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A0A.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        RectF rectF = this.A0H;
        rectF.set(rect);
        float f = rectF.top;
        float f2 = this.A05;
        rectF.top = f + f2;
        rectF.bottom -= f2;
        int iHeight = (int) rectF.height();
        int i = this.A04;
        this.A00 = iHeight + i;
        PathMeasure pathMeasure = new PathMeasure(A00(this.A08), false);
        float length = (pathMeasure.getLength() / 2.0f) / 6.0f;
        PathMeasure pathMeasure2 = new PathMeasure(A00(this.A07), false);
        float length2 = (pathMeasure2.getLength() / 2.0f) / 6.0f;
        float[] fArr = new float[2];
        float[] fArr2 = new float[2];
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i2 = 0;
        do {
            pathMeasure.getPosTan(f3, fArr, fArr2);
            AbstractC36439HSu.A1Z(this.A0M, fArr[0], fArr[1], i2);
            pathMeasure2.getPosTan(f4, fArr, fArr2);
            AbstractC36439HSu.A1Z(this.A0L, fArr[0], fArr[1], i2);
            f3 += length;
            f4 += length2;
            i2++;
        } while (i2 < 7);
        if (this.A0I != null) {
            int iHeight2 = i + ((int) rectF.height());
            int iWidth = (int) rectF.width();
            int i3 = this.A01;
            int i4 = (iWidth - i3) / 2;
            int i5 = ((int) rectF.bottom) - iHeight2;
            Drawable drawable = this.A0I;
            if (drawable != null) {
                int i6 = ((int) rectF.left) + i4;
                drawable.setBounds(i6, i5 - i3, i6 + i3, i5);
            }
        }
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d4  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onLevelChange(int i) {
        int i2;
        float fMin;
        Drawable drawable;
        super.onLevelChange(i);
        float f = (i / 10000.0f) * 1200.0f;
        int i3 = 0;
        if (f < 100.0f || f > 400.0f) {
            this.A0B.setAlpha(0);
            this.A0C.setAlpha(0);
        } else {
            this.A0B.setAlpha(255);
            this.A0C.setAlpha(255);
            float fA00 = AbstractC18590mV.A00((f - 100.0f) / 100.0f, 0.0f, 1.0f);
            float fA002 = AbstractC18590mV.A00((f - 200.0f) / 200.0f, 0.0f, 1.0f);
            do {
                PointF pointF = this.A0M[i3];
                PointF pointF2 = this.A0L[i3];
                float[] fArr = i3 % 2 == 0 ? this.A0J : this.A0K;
                int i4 = (i3 / 2) * 4;
                float f2 = pointF.x;
                float f3 = pointF2.x - f2;
                fArr[i4] = (f3 * fA00) + f2;
                float f4 = pointF.y;
                float f5 = pointF2.y - f4;
                fArr[i4 + 1] = (f5 * fA00) + f4;
                fArr[i4 + 2] = (f3 * fA002) + f2;
                fArr[i4 + 3] = (f5 * fA002) + f4;
                i3++;
            } while (i3 < 7);
        }
        int i5 = 255;
        if (f < 100.0f) {
            i5 = (int) (255.0f * (f / 100.0f));
        } else if (f > 1000.0f) {
            i5 = 255 - ((int) (((f - 1000.0f) / 200.0f) * 255.0f));
        }
        this.A02 = i5;
        this.A0D.setAlpha(i5);
        this.A0E.setAlpha(this.A02);
        Drawable drawable2 = this.A0I;
        if (drawable2 != null) {
            drawable2.setAlpha(this.A02);
        }
        if (this.A0I != null) {
            int i6 = this.A00;
            int iA0A = this.A01;
            if (f < 200.0f) {
                fMin = Math.min(f / 200.0f, 1.0f);
                i6 = (int) (i6 * fMin);
                i2 = this.A06;
            } else {
                if (f > 1000.0f) {
                    float f6 = (f - 1000.0f) / 200.0f;
                    i6 -= (int) (i6 * f6);
                    i2 = this.A06;
                    fMin = 1.0f - f6;
                }
                RectF rectF = this.A0H;
                int iWidth = (((int) rectF.width()) - iA0A) / 2;
                int i7 = ((int) rectF.bottom) - i6;
                drawable = this.A0I;
                if (drawable != null) {
                    int i8 = ((int) rectF.left) + iWidth;
                    drawable.setBounds(i8, i7 - iA0A, i8 + iA0A, i7);
                }
            }
            iA0A = AbstractC36435HSq.A0A(iA0A - i2, fMin) + i2;
            RectF rectF2 = this.A0H;
            int iWidth2 = (((int) rectF2.width()) - iA0A) / 2;
            int i72 = ((int) rectF2.bottom) - i6;
            drawable = this.A0I;
            if (drawable != null) {
            }
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        start();
        throw null;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        ValueAnimator valueAnimator = this.A0A;
        valueAnimator.cancel();
        valueAnimator.removeAllListeners();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
