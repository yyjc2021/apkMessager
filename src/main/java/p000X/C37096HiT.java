package p000X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiT */
/* loaded from: classes8.dex */
public final class C37096HiT extends Drawable {
    public ValueAnimator A00;
    public C40832JUj A01;
    public final ValueAnimator.AnimatorUpdateListener A02 = new C36458HTw(this, 40);
    public final Paint A03;
    public final Matrix A04;
    public final Rect A05;

    public C37096HiT() {
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A03 = paintA0U;
        this.A05 = AbstractC36435HSq.A0Y();
        this.A04 = AbstractC36435HSq.A0T();
        paintA0U.setAntiAlias(true);
    }

    public static void A00(C37096HiT c37096HiT) {
        C40832JUj c40832JUj;
        Shader radialGradient;
        Rect bounds = c37096HiT.getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (c40832JUj = c37096HiT.A01) == null) {
            return;
        }
        int iA0A = c40832JUj.A08;
        if (iA0A <= 0) {
            iA0A = AbstractC36435HSq.A0A(c40832JUj.A04, iWidth);
        }
        int iA0A2 = c40832JUj.A07;
        if (iA0A2 <= 0) {
            iA0A2 = AbstractC36435HSq.A0A(c40832JUj.A01, iHeight);
        }
        if (c40832JUj.A0C != 1) {
            int i = c40832JUj.A06;
            if (i == 1 || i == 3) {
                iA0A = 0;
            } else {
                iA0A2 = 0;
            }
            radialGradient = new LinearGradient(0.0f, 0.0f, iA0A, iA0A2, c40832JUj.A0L, c40832JUj.A0K, Shader.TileMode.CLAMP);
        } else {
            radialGradient = new RadialGradient(iA0A / 2.0f, iA0A2 / 2.0f, (float) (Math.max(iA0A, iA0A2) / Math.sqrt(2.0d)), c40832JUj.A0L, c40832JUj.A0K, Shader.TileMode.CLAMP);
        }
        c37096HiT.A03.setShader(radialGradient);
    }

    public void A01() {
        C40832JUj c40832JUj;
        ValueAnimator valueAnimator = this.A00;
        if (valueAnimator == null || valueAnimator.isStarted() || (c40832JUj = this.A01) == null || !c40832JUj.A0H || getCallback() == null) {
            return;
        }
        C0ID.A00(this.A00);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fA00;
        if (this.A01 != null) {
            Paint paint = this.A03;
            if (paint.getShader() != null) {
                float fTan = (float) Math.tan(Math.toRadians(this.A01.A03));
                Rect rect = this.A05;
                float fHeight = rect.height() + (AbstractC36435HSq.A03(rect) * fTan);
                float fA03 = AbstractC36435HSq.A03(rect) + (fTan * rect.height());
                float fA002 = 0.0f;
                ValueAnimator valueAnimator = this.A00;
                float fA04 = valueAnimator != null ? AbstractC36438HSt.A04(valueAnimator) : 0.0f;
                int i = this.A01.A06;
                if (i != 1) {
                    if (i == 2) {
                        fA002 = AbstractC36435HSq.A00(-fA03, fA03, fA04);
                    } else if (i != 3) {
                        fA002 = AbstractC36435HSq.A00(fA03, -fA03, fA04);
                    } else {
                        fA00 = AbstractC36435HSq.A00(-fHeight, fHeight, fA04);
                    }
                    fA00 = 0.0f;
                } else {
                    fA00 = AbstractC36435HSq.A00(fHeight, -fHeight, fA04);
                }
                Matrix matrix = this.A04;
                matrix.reset();
                matrix.setRotate(this.A01.A03, AbstractC36435HSq.A03(rect) / 2.0f, rect.height() / 2.0f);
                matrix.preTranslate(fA002, fA00);
                paint.getShader().setLocalMatrix(matrix);
                canvas.drawRect(rect, paint);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        C40832JUj c40832JUj = this.A01;
        if (c40832JUj != null) {
            return (c40832JUj.A0I || c40832JUj.A0G) ? -3 : -1;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.A05.set(rect);
        A00(this);
        A01();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
