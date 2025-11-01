package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.Hi4 */
/* loaded from: classes8.dex */
public final class C37071Hi4 extends Drawable {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public Paint A04;
    public Paint A05;
    public Path A06;
    public Path A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path;
        Path path2;
        C24750yX.A0G(canvas, 0);
        if (this.A08 || this.A0A) {
            getBounds().exactCenterX();
            getBounds().exactCenterY();
            float f = this.A00 - (this.A0A ? this.A01 : 0);
            RectF rectF = new RectF(getBounds());
            rectF.inset(f, f);
            RectF rectF2 = new RectF(getBounds());
            this.A06.reset();
            path = this.A06;
            path.addOval(rectF2, Path.Direction.CW);
            path.addOval(rectF, Path.Direction.CCW);
        } else {
            path = this.A06;
        }
        this.A06 = path;
        canvas.drawPath(path, this.A04);
        int level = getLevel() / 100;
        if (this.A09 || this.A0A) {
            float f2 = (level * 360.0f) / 100.0f;
            float fExactCenterX = getBounds().exactCenterX();
            float fExactCenterY = getBounds().exactCenterY();
            float f3 = this.A00 - (this.A0A ? this.A01 : 0);
            float f4 = f3 / 2.0f;
            float f5 = fExactCenterX - f3;
            RectF rectF3 = new RectF(getBounds());
            rectF3.inset(f3, f3);
            RectF rectF4 = new RectF(getBounds());
            this.A07.reset();
            path2 = this.A07;
            if (f2 >= 360.0f || f2 <= -360.0f) {
                path2.addOval(rectF4, Path.Direction.CW);
                path2.addOval(rectF3, Path.Direction.CCW);
            } else {
                path2.setFillType(Path.FillType.WINDING);
                float f6 = fExactCenterY - f5;
                path2.moveTo(fExactCenterX, f6);
                path2.arcTo(AbstractC36435HSq.A0b(fExactCenterX - f4, fExactCenterY - (f3 + f5), fExactCenterX + f4, f6), 90.0f, 180.0f, false);
                path2.arcTo(rectF4, 270.0f, f2, false);
                double radians = Math.toRadians((360.0d * (level / 100.0d)) - 90.0d);
                int i = getBounds().right - getBounds().left;
                float fCos = (float) Math.cos(radians);
                float f7 = i;
                float f8 = this.A00 / 2.0f;
                float f9 = (((f7 * fCos) + f7) / 2.0f) - (fCos * f8);
                float fSin = (float) Math.sin(radians);
                PointF pointFA0X = AbstractC36435HSq.A0X(f9, (((f7 * fSin) + f7) / 2.0f) - (fSin * f8));
                float f10 = pointFA0X.x;
                float f11 = pointFA0X.y;
                RectF rectFA0b = AbstractC36435HSq.A0b(f10 - f4, f11 - f4, f10 + f4, f11 + f4);
                float f12 = f2 - 90.0f;
                path2.arcTo(rectFA0b, f12, 180.0f, false);
                path2.arcTo(rectF3, f12, -f2, false);
                path2.close();
            }
            this.A09 = false;
        } else {
            path2 = this.A07;
        }
        this.A07 = path2;
        canvas.drawPath(path2, this.A05);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "parent deprecated too", replaceWith = @ReplaceWith(expression = "PixelFormat", imports = {}))
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        Paint paint = this.A05;
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        int i = this.A02;
        paint.setShader(new SweepGradient(fExactCenterX, fExactCenterY, new int[]{i, this.A03, i}, new float[]{0.0f, 0.5f, 1.0f}));
        this.A09 = true;
        this.A08 = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        super.onLevelChange(i);
        this.A09 = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
