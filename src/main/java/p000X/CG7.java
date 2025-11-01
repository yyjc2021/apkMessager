package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;

/* loaded from: classes6.dex */
public final class CG7 extends AbstractC23022Avb {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public C56266RzI A04;
    public C56266RzI A05;
    public C56266RzI A06;
    public boolean A07;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C56266RzI c56266RzI;
        C56266RzI c56266RzI2;
        C24750yX.A0G(canvas, 0);
        if (this.A07 && (c56266RzI = this.A06) != null && (c56266RzI2 = this.A05) != null) {
            if (AbstractC22355AkG.A01(this) >= this.A02) {
                c56266RzI = c56266RzI2;
            }
            if (!c56266RzI.equals(this.A04)) {
                C56266RzI c56266RzI3 = this.A04;
                if (c56266RzI3 != null) {
                    c56266RzI3.stop();
                }
                this.A04 = c56266RzI;
            }
            int iA01 = AbstractC22355AkG.A01(this);
            this.A03 = (c56266RzI.getIntrinsicHeight() * iA01) / c56266RzI.getIntrinsicWidth();
            this.A01 = getBounds().centerX() - (iA01 / 2);
            c56266RzI.setBounds(0, 0, iA01, this.A03);
            c56266RzI.ChI();
        }
        this.A07 = false;
        float f = this.A00;
        float f2 = (-f) * 0.88f;
        float f3 = (f * 2.0f) / this.A03;
        float f4 = 1.0f / f3;
        int iA00 = AbstractC23022Avb.A00(canvas, this, f3);
        try {
            float f5 = this.A01;
            float f6 = f2 * f4;
            int iSave = canvas.save();
            canvas.translate(f5, f6);
            try {
                C56266RzI c56266RzI4 = this.A04;
                if (c56266RzI4 != null) {
                    c56266RzI4.draw(canvas);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        } finally {
            canvas.restoreToCount(iA00);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A07 = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
