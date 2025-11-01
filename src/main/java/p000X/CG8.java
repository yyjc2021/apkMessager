package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes6.dex */
public final class CG8 extends AbstractC23022Avb {
    public float A00;
    public C56266RzI A01;
    public boolean A02;
    public final float A03;
    public final Path A04;
    public final RectF A05;

    public CG8(C6X7 c6x7, float f) {
        C24750yX.A0G(c6x7, 1);
        this.A03 = f;
        this.A02 = true;
        this.A04 = new Path();
        this.A05 = new RectF();
        c6x7.A02(new C22611AoV(this, 13), new C6XB[]{C6XB.A02});
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C56266RzI c56266RzI;
        C24750yX.A0G(canvas, 0);
        if (this.A02 && (c56266RzI = this.A01) != null) {
            int iA01 = AbstractC22355AkG.A01(this);
            int i = 600 < iA01 ? iA01 : 600;
            int intrinsicHeight = (c56266RzI.getIntrinsicHeight() * i) / c56266RzI.getIntrinsicWidth();
            this.A00 = getBounds().centerX() - (i / 2);
            c56266RzI.setBounds(0, 0, i, intrinsicHeight);
            c56266RzI.ChI();
        }
        this.A02 = false;
        Path path = this.A04;
        path.rewind();
        RectF rectF = this.A05;
        float f = this.A03;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            float fCenterX = getBounds().centerX();
            iSave = canvas.save();
            canvas.scale(1.5f, 1.5f, fCenterX, 0.0f);
            float f2 = this.A00;
            iSave = canvas.save();
            canvas.translate(f2, 0.0f);
            try {
                C56266RzI c56266RzI2 = this.A01;
                if (c56266RzI2 != null) {
                    c56266RzI2.draw(canvas);
                }
                canvas.restoreToCount(iSave);
                canvas.restoreToCount(iSave);
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        } finally {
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
        this.A02 = true;
        AbstractC23022Avb.A01(rect, this.A05);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
