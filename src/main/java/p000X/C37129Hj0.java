package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: X.Hj0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37129Hj0 extends Drawable implements C4E4 {
    public float A00;
    public int A01;
    public int A02;
    public Paint A03;
    public Paint A04;
    public float[] A05;
    public int[] A06;

    @Override // p000X.C4E4
    /* renamed from: BX4 */
    public boolean isEquivalentTo(C4E4 c4e4) {
        C24750yX.A0G(c4e4, 0);
        return equals(c4e4);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Paint paint = this.A03;
        if (paint != null) {
            RectF rectF = new RectF(getBounds());
            float f = this.A00;
            float[] fArr = this.A05;
            int length = fArr.length - 1;
            for (int i = 0; i < length; i++) {
                f += fArr[i];
            }
            int i2 = this.A02;
            for (int i3 = 0; i3 < i2; i3++) {
                paint.setColor(this.A06[i3]);
                canvas.drawRoundRect(rectF, f, f, paint);
                float f2 = this.A05[i3];
                f -= f2;
                rectF.inset(f2, f2);
                canvas.drawRoundRect(rectF, f, f, this.A04);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C37129Hj0) {
                C37129Hj0 c37129Hj0 = (C37129Hj0) obj;
                if (!Arrays.equals(this.A05, c37129Hj0.A05) || !Arrays.equals(this.A06, c37129Hj0.A06) || this.A01 != c37129Hj0.A01 || this.A00 != c37129Hj0.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public int hashCode() {
        return (((AbstractC36437HSs.A0M(Integer.valueOf(this.A01), Integer.valueOf(this.A02), Float.valueOf(this.A00)) * 31) + Arrays.hashCode(this.A05)) * 31) + Arrays.hashCode(this.A06);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C24750yX.A0G(obj, 0);
        return equals(obj);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A03;
        if (paint != null) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.A03;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }
}
