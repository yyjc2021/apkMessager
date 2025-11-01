package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes6.dex */
public final class CGB extends AbstractC23022Avb {
    public float A00;
    public C56266RzI A01;
    public boolean A02;
    public final float A03;
    public final Path A04;
    public final RectF A05;

    public CGB(C6X7 c6x7, float f) {
        C24750yX.A0G(c6x7, 1);
        this.A03 = f;
        this.A02 = true;
        this.A04 = new Path();
        this.A05 = new RectF();
        c6x7.A02(new C22611AoV(this, 14), new C6XB[]{C6XB.A03});
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        throw r0;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        C56266RzI c56266RzI;
        C24750yX.A0G(canvas, 0);
        if (this.A02 && (c56266RzI = this.A01) != null) {
            int iA01 = AbstractC22355AkG.A01(this);
            int i = 600 < iA01 ? iA01 : 600;
            int intrinsicHeight = (c56266RzI.getIntrinsicHeight() * i) / c56266RzI.getIntrinsicWidth();
            this.A00 = getBounds().centerX() - (i / 2);
            c56266RzI.setBounds(0, 0, i, intrinsicHeight);
        }
        this.A02 = false;
        C56266RzI c56266RzI2 = this.A01;
        if (c56266RzI2 != null && !c56266RzI2.isPlaying()) {
            c56266RzI2.ChI();
        }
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
            C56266RzI c56266RzI3 = this.A01;
            if (c56266RzI3 != null) {
                c56266RzI3.draw(canvas);
            }
            canvas.restoreToCount(iSave);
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
        this.A02 = true;
        AbstractC23022Avb.A01(rect, this.A05);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (!z) {
            C56266RzI c56266RzI = this.A01;
            if (c56266RzI != null) {
                c56266RzI.stop();
            }
            C56266RzI c56266RzI2 = this.A01;
            if (c56266RzI2 != null) {
                c56266RzI2.Cue(0.0f);
            }
        }
        return super.setVisible(z, z2);
    }
}
