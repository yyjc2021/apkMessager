package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hj2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37131Hj2 extends Drawable implements C4E4 {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public Paint A05;
    public Paint A06;

    public C37131Hj2() {
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        Paint.Style style = Paint.Style.FILL;
        paintA0V.setStyle(style);
        this.A05 = paintA0V;
        Paint paintA0V2 = AbstractC36435HSq.A0V(1);
        paintA0V2.setStyle(style);
        this.A06 = paintA0V2;
    }

    private final void A00(Canvas canvas, Paint paint, float f, float f2, float f3) {
        float f4 = getBounds().bottom;
        float f5 = this.A00;
        canvas.drawRoundRect(getBounds().left + f3, getBounds().top, getBounds().left + f3 + (f2 * f), f4, f5, f5, paint);
    }

    @Override // p000X.C4BZ
    /* renamed from: BX4, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(C4E4 c4e4) {
        C24750yX.A0G(c4e4, 0);
        if (!equals(c4e4)) {
            if (c4e4 instanceof C37131Hj2) {
                C37131Hj2 c37131Hj2 = (C37131Hj2) c4e4;
                if (this.A05.getColor() != c37131Hj2.A05.getColor() || this.A06.getColor() != c37131Hj2.A06.getColor() || this.A00 != c37131Hj2.A00 || this.A01 != c37131Hj2.A01 || this.A04 != c37131Hj2.A04 || this.A03 != c37131Hj2.A03 || this.A02 != c37131Hj2.A02) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fA01 = AbstractC22355AkG.A01(this) - (this.A02 * (this.A04 - 1));
        int i = this.A04;
        float f = fA01 / i;
        float f2 = 0.0f;
        int i2 = 0;
        while (i2 < i) {
            int i3 = this.A03;
            if (i2 == i3) {
                float f3 = this.A01;
                A00(canvas, this.A05, 1.0f, f, f2);
                A00(canvas, this.A06, f3, f, f2);
            } else {
                A00(canvas, i2 < i3 ? this.A06 : this.A05, 1.0f, f, f2);
            }
            f2 += this.A02 + f;
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A06.setAlpha(i);
        this.A05.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A06.setColorFilter(colorFilter);
        this.A05.setColorFilter(colorFilter);
    }
}
