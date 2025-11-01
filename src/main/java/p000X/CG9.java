package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes6.dex */
public final class CG9 extends AbstractC23022Avb {
    public float A00;
    public float A01;
    public C56266RzI A02;
    public boolean A03;
    public final float A04;
    public final Path A05;
    public final RectF A06;

    public CG9(C6X7 c6x7, float f) {
        C24750yX.A0G(c6x7, 1);
        this.A04 = f;
        this.A03 = true;
        this.A05 = new Path();
        this.A06 = new RectF();
        c6x7.A02(new C22611AoV(this, 18), new C6XB[]{C6XB.A04, C6XB.A06, C6XB.A05});
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0079, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        throw r0;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        C56266RzI c56266RzI;
        C24750yX.A0G(canvas, 0);
        if (this.A03 && (c56266RzI = this.A02) != null) {
            int iA01 = AbstractC22355AkG.A01(this);
            int i = 400 < iA01 ? iA01 : 400;
            int intrinsicHeight = (c56266RzI.getIntrinsicHeight() * i) / c56266RzI.getIntrinsicWidth();
            this.A00 = getBounds().centerX() - (i / 2);
            this.A01 = getBounds().height() - ((i * 30) / 400);
            c56266RzI.setBounds(0, 0, i, intrinsicHeight);
            c56266RzI.ChI();
        }
        this.A03 = false;
        Path path = this.A05;
        path.rewind();
        RectF rectF = this.A06;
        float f = this.A04;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            float f2 = this.A00;
            float f3 = this.A01;
            iSave = canvas.save();
            canvas.translate(f2, f3);
            C56266RzI c56266RzI2 = this.A02;
            if (c56266RzI2 != null) {
                c56266RzI2.draw(canvas);
            }
            canvas.restoreToCount(iSave);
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
        this.A03 = true;
        AbstractC23022Avb.A01(rect, this.A06);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
