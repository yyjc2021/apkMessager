package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class CGA extends AbstractC23022Avb {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public C56266RzI A05;
    public C56266RzI A06;
    public C56266RzI A07;
    public C56266RzI A08;
    public C56266RzI A09;
    public C56266RzI A0A;
    public C56266RzI A0B;
    public C56266RzI A0C;
    public boolean A0D;
    public float A0E;

    private final void A02(C56266RzI c56266RzI) {
        if (c56266RzI != null) {
            this.A0E = 150.0f;
            c56266RzI.setBounds(0, 0, MapboxConstants.ANIMATION_DURATION_SHORT, (int) ((150.0f * c56266RzI.getIntrinsicHeight()) / c56266RzI.getIntrinsicWidth()));
            c56266RzI.ChI();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave;
        C56266RzI c56266RzI;
        C56266RzI c56266RzI2;
        C56266RzI c56266RzI3;
        C24750yX.A0G(canvas, 0);
        if (this.A0D) {
            C56266RzI c56266RzI4 = this.A0A;
            if (c56266RzI4 != null && (c56266RzI = this.A08) != null && (c56266RzI2 = this.A09) != null && (c56266RzI3 = this.A07) != null) {
                if (AbstractC22355AkG.A01(this) >= this.A02) {
                    c56266RzI4 = c56266RzI;
                    c56266RzI2 = c56266RzI3;
                }
                if (!c56266RzI4.equals(this.A0C) || !c56266RzI2.equals(this.A0B)) {
                    C56266RzI c56266RzI5 = this.A0C;
                    if (c56266RzI5 != null) {
                        c56266RzI5.stop();
                    }
                    C56266RzI c56266RzI6 = this.A0B;
                    if (c56266RzI6 != null) {
                        c56266RzI6.stop();
                    }
                    this.A0C = c56266RzI4;
                    this.A0B = c56266RzI2;
                }
                Iterator itA0z = AbstractC22356AkH.A0z(new C56266RzI[]{c56266RzI4, c56266RzI2});
                while (itA0z.hasNext()) {
                    Drawable drawable = (Drawable) itA0z.next();
                    int iA01 = AbstractC22355AkG.A01(this);
                    this.A04 = iA01;
                    this.A03 = (iA01 * drawable.getIntrinsicHeight()) / drawable.getIntrinsicWidth();
                    int iCenterX = getBounds().centerX();
                    int i = this.A04;
                    this.A01 = iCenterX - (i / 2);
                    drawable.setBounds(0, 0, i, this.A03);
                }
                c56266RzI4.ChI();
                c56266RzI2.ChI();
            }
            A02(this.A05);
            A02(this.A06);
        }
        this.A0D = false;
        float f = this.A0E / 2.0f;
        float f2 = 0.0f - f;
        int iSave2 = canvas.save();
        canvas.translate(f2, f2);
        try {
            C56266RzI c56266RzI7 = this.A05;
            if (c56266RzI7 != null) {
                c56266RzI7.draw(canvas);
            }
            canvas.restoreToCount(iSave2);
            float f3 = this.A00;
            float f4 = (-f3) * 0.88f;
            float f5 = (f3 * 2.0f) / this.A03;
            float f6 = 1.0f / f5;
            int iA00 = AbstractC23022Avb.A00(canvas, this, f5);
            try {
                iSave2 = canvas.save();
                canvas.translate(this.A01, f4 * f6);
                try {
                    C56266RzI c56266RzI8 = this.A0C;
                    if (c56266RzI8 != null) {
                        c56266RzI8.draw(canvas);
                    }
                    canvas.restoreToCount(iA00);
                    iA00 = AbstractC23022Avb.A00(canvas, this, f5 * (-1.0f));
                    iSave = canvas.save();
                    canvas.translate(this.A01, (f4 - getBounds().height()) * f6);
                    C56266RzI c56266RzI9 = this.A0B;
                    if (c56266RzI9 != null) {
                        c56266RzI9.draw(canvas);
                    }
                    canvas.restoreToCount(iA00);
                    iSave2 = canvas.save();
                    canvas.scale(-1.0f, -1.0f, 0.0f, 0.0f);
                    try {
                        iSave2 = canvas.save();
                        canvas.translate((0.0f - AbstractC22355AkG.A01(this)) - f, (0.0f - getBounds().height()) - f);
                        C56266RzI c56266RzI10 = this.A06;
                        if (c56266RzI10 != null) {
                            c56266RzI10.draw(canvas);
                        }
                        canvas.restoreToCount(iSave2);
                    } catch (Throwable th) {
                        throw th;
                    } finally {
                    }
                } finally {
                    canvas.restoreToCount(iSave);
                }
            } catch (Throwable th2) {
                canvas.restoreToCount(iA00);
                throw th2;
            }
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
        this.A0D = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
