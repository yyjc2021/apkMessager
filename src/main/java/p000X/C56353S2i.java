package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.S2i, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56353S2i extends Drawable {
    public static final S8K A0I = new S8K();
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public Paint A07;
    public Paint A08;
    public RectF A09;
    public RectF A0A;
    public Drawable A0B;
    public Drawable A0C;
    public Drawable A0D;
    public Drawable A0E;
    public C62D A0F;
    public boolean A0G;
    public boolean A0H;

    public static void A00(Drawable drawable, int i, int i2, int i3) {
        int intrinsicWidth = i3 - (drawable.getIntrinsicWidth() / 2);
        int intrinsicHeight = (i + i2) - (drawable.getIntrinsicHeight() / 2);
        drawable.setBounds(intrinsicWidth, intrinsicHeight, drawable.getIntrinsicWidth() + intrinsicWidth, drawable.getIntrinsicHeight() + intrinsicHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A0G) {
            this.A0G = false;
            int iCenterX = getBounds().centerX();
            int iCenterY = getBounds().centerY();
            this.A09.set(getBounds());
            this.A0H = true;
            A00(this.A0B, this.A03, iCenterY, iCenterX);
            A00(this.A0C, this.A05, iCenterY, this.A04 + iCenterX);
            int i = this.A06;
            int i2 = iCenterY - (i / 2);
            int i3 = i + i2;
            this.A0D.setBounds(getBounds().left, i2, getBounds().right, i3);
            int iHeight = iCenterX - (getBounds().height() / 2);
            this.A0E.setBounds(iHeight, i2, getBounds().height() + iHeight, i3);
        }
        float f = this.A02;
        if (f > 0.0f) {
            if (this.A0H) {
                RectF rectF = this.A0A;
                RectF rectF2 = this.A09;
                float f2 = rectF2.left;
                float f3 = rectF2.bottom;
                rectF.set(f2, f3 - (this.A01 * 2.0f), rectF2.right, f3 + f);
                this.A0H = false;
            }
            RectF rectF3 = this.A0A;
            float f4 = this.A01;
            canvas.drawRoundRect(rectF3, f4, f4, this.A07);
        }
        RectF rectF4 = this.A09;
        float f5 = this.A01;
        canvas.drawRoundRect(rectF4, f5, f5, this.A08);
        this.A0D.draw(canvas);
        float fCenterX = getBounds().centerX();
        float fCenterY = getBounds().centerY();
        int iSave = canvas.save();
        canvas.rotate(90.0f, fCenterX, fCenterY);
        try {
            this.A0E.draw(canvas);
            canvas.restoreToCount(iSave);
            float fA01 = AbstractC066207a.A01(this.A00, -1.0f, 1.0f) * 15.0f;
            Drawable drawable = this.A0C;
            C24750yX.A0C(drawable.getBounds());
            float fWidth = r2.left + (r2.width() * 0.714f);
            float fHeight = r2.top + (r2.height() * 0.31f);
            int iSave2 = canvas.save();
            try {
                canvas.rotate(fA01, fWidth, fHeight);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave2);
                iSave2 = canvas.save();
                canvas.scale(-1.0f, 1.0f, getBounds().centerX(), getBounds().centerY());
                canvas.rotate(fA01, fWidth, fHeight);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave2);
                this.A0B.draw(canvas);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave2);
                throw th;
            }
        } catch (Throwable th2) {
            canvas.restoreToCount(iSave);
            throw th2;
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
        this.A0G = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
