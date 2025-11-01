package p000X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;

/* renamed from: X.Hol, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37362Hol extends AbstractC36484HVb {
    public static final double A0B = Math.cos(Math.toRadians(45.0d));
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public Paint A05;
    public Paint A06;
    public Path A07;
    public RectF A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.AbstractC36484HVb, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        if (this.A0A) {
            Rect bounds = getBounds();
            float f4 = this.A01;
            RectF rectF = this.A08;
            AbstractC36439HSu.A15(bounds, rectF, f4, bounds.left + f4);
            AbstractC36440HSv.A0q(rectF, super.A00);
            float f5 = this.A00;
            float f6 = -f5;
            RectF rectF2 = new RectF(f6, f6, f5, f5);
            RectF rectF3 = new RectF(rectF2);
            float f7 = -this.A02;
            rectF3.inset(f7, f7);
            Path path = this.A07;
            if (path == null) {
                this.A07 = AbstractC36435HSq.A0W();
            } else {
                path.reset();
            }
            this.A07.setFillType(Path.FillType.EVEN_ODD);
            this.A07.moveTo(f6, 0.0f);
            this.A07.rLineTo(-this.A02, 0.0f);
            this.A07.arcTo(rectF3, 180.0f, 90.0f, false);
            this.A07.arcTo(rectF2, 270.0f, -90.0f, false);
            this.A07.close();
            float f8 = -rectF3.top;
            if (f8 > 0.0f) {
                float f9 = f5 / f8;
                this.A05.setShader(new RadialGradient(0.0f, 0.0f, f8, new int[]{0, this.A04, this.A03, 0}, new float[]{0.0f, f9, AbstractC36436HSr.A00(1.0f, f9) + f9, 1.0f}, Shader.TileMode.CLAMP));
            }
            Paint paint = this.A06;
            paint.setShader(new LinearGradient(0.0f, rectF2.top, 0.0f, rectF3.top, new int[]{this.A04, this.A03, 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAntiAlias(false);
            this.A0A = false;
        }
        int iSave = canvas.save();
        RectF rectF4 = this.A08;
        canvas.rotate(0.0f, rectF4.centerX(), rectF4.centerY());
        float f10 = this.A00;
        float f11 = -f10;
        float f12 = f11 - this.A02;
        float f13 = f10 * 2.0f;
        boolean zA1T = C18O.A1T(((rectF4.width() - f13) > 0.0f ? 1 : ((rectF4.width() - f13) == 0.0f ? 0 : -1)));
        boolean zA1T2 = C18O.A1T(((rectF4.height() - f13) > 0.0f ? 1 : ((rectF4.height() - f13) == 0.0f ? 0 : -1)));
        float f14 = this.A01;
        float f15 = f14 - (0.25f * f14);
        float f16 = f14 - (f14 * 0.5f);
        float f17 = f14 - (f14 * 1.0f);
        if (f10 == 0.0f) {
            f = 0.5f / (f16 + 0.5f);
            f2 = 0.5f / (f15 + 0.5f);
            f3 = 0.5f / (f17 + 0.5f);
        } else {
            f = f10 / (f16 + f10);
            f2 = f10 / (f15 + f10);
            f3 = f10 / (f17 + f10);
        }
        int iSave2 = canvas.save();
        canvas.translate(rectF4.left + f10, rectF4.top + f10);
        canvas.scale(f, f2);
        Path path2 = this.A07;
        Paint paint2 = this.A05;
        canvas.drawPath(path2, paint2);
        if (zA1T) {
            canvas.scale(1.0f / f, 1.0f);
            canvas.drawRect(0.0f, f12, rectF4.width() - f13, f11, this.A06);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        canvas.translate(rectF4.right - f10, rectF4.bottom - f10);
        canvas.scale(f, f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.A07, paint2);
        if (zA1T) {
            canvas.scale(1.0f / f, 1.0f);
            canvas.drawRect(0.0f, f12, rectF4.width() - f13, f11, this.A06);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        canvas.translate(rectF4.left + f10, rectF4.bottom - f10);
        canvas.scale(f, f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.A07, paint2);
        if (zA1T2) {
            canvas.scale(1.0f / f3, 1.0f);
            canvas.drawRect(0.0f, f12, rectF4.height() - f13, f11, this.A06);
        }
        canvas.restoreToCount(iSave4);
        int iSave5 = canvas.save();
        canvas.translate(rectF4.right - f10, rectF4.top + f10);
        canvas.scale(f, f2);
        canvas.rotate(90.0f);
        canvas.drawPath(this.A07, paint2);
        if (zA1T2) {
            canvas.scale(1.0f / f2, 1.0f);
            canvas.drawRect(0.0f, f12, rectF4.height() - f13, f11, this.A06);
        }
        canvas.restoreToCount(iSave5);
        canvas.restoreToCount(iSave);
        super.draw(canvas);
    }

    @Override // p000X.AbstractC36484HVb, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p000X.AbstractC36484HVb, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        float f = this.A01;
        float f2 = this.A00;
        boolean z = this.A09;
        float f3 = f;
        if (z) {
            f3 = (float) (f + ((1.0d - A0B) * f2));
        }
        int iA07 = AbstractC36435HSq.A07(f3);
        if (z) {
            f = (float) (f + ((1.0d - A0B) * f2));
        }
        int iA072 = AbstractC36435HSq.A07(f);
        rect.set(iA072, iA07, iA072, iA07);
        return true;
    }

    @Override // p000X.AbstractC36484HVb, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.A0A = true;
    }

    @Override // p000X.AbstractC36484HVb, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.A05.setAlpha(i);
        this.A06.setAlpha(i);
    }
}
