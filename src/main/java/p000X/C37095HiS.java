package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37095HiS extends Drawable {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Paint A03;
    public final Rect A04;

    public C37095HiS(int i, int i2, int i3) {
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        Paint paintA0T = AbstractC36437HSs.A0T();
        AbstractC36435HSq.A1Q(paintA0T);
        this.A03 = paintA0T;
        this.A04 = AbstractC36435HSq.A0Y();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        float f2;
        C24750yX.A0G(canvas, 0);
        Rect rect = this.A04;
        rect.set(getBounds());
        int i = this.A01;
        boolean zA1N = AnonymousClass001.A1N(i);
        int i2 = this.A00;
        boolean z = i2 != 0;
        if (zA1N && z) {
            f2 = this.A02;
            f = f2 * 3.0f;
        } else {
            f = this.A02;
            f2 = f;
        }
        int i3 = (int) (f / 2.0f);
        rect.inset(i3, i3);
        if (zA1N) {
            Paint paint = this.A03;
            paint.setColor(i);
            paint.setStrokeWidth(z ? f2 * 3.0f : f2);
            float fCenterX = rect.centerX();
            float fCenterY = rect.centerY();
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (iWidth > iHeight) {
                iWidth = iHeight;
            }
            canvas.drawCircle(fCenterX, fCenterY, iWidth / 2.0f, paint);
        }
        if (z) {
            Paint paint2 = this.A03;
            paint2.setColor(i2);
            paint2.setStrokeWidth(f2);
            float fCenterX2 = rect.centerX();
            float fCenterY2 = rect.centerY();
            int iWidth2 = rect.width();
            int iHeight2 = rect.height();
            if (iWidth2 > iHeight2) {
                iWidth2 = iHeight2;
            }
            canvas.drawCircle(fCenterX2, fCenterY2, iWidth2 / 2.0f, paint2);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C37095HiS) {
                C37095HiS c37095HiS = (C37095HiS) obj;
                if (this.A00 != c37095HiS.A00 || this.A02 != c37095HiS.A02 || this.A01 != c37095HiS.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int hashCode() {
        return (((this.A00 * 31) + this.A02) * 31) + this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A03.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A03.setColorFilter(colorFilter);
    }

    public C37095HiS() {
        this(0, 0, 0);
    }
}
