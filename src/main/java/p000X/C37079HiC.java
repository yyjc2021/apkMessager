package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37079HiC extends Drawable {
    public static final float[] A07;
    public static final int[] A08;
    public static final int[] A09;
    public static final int[] A0A;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public Paint A04;
    public RectF A05;
    public boolean A06;

    static {
        int iA00 = AbstractC36835He4.A00(-6278145, 0.1f);
        A09 = new int[]{iA00, AbstractC36835He4.A00(-15173646, 0.1f), AbstractC36835He4.A00(-14298266, 0.1f), AbstractC36835He4.A00(-668109, 0.1f), AbstractC36835He4.A00(-37796, 0.1f), iA00};
        int iA002 = AbstractC36835He4.A00(-7982634, 0.2f);
        A08 = new int[]{iA002, AbstractC36835He4.A00(-15111988, 0.2f), AbstractC36835He4.A00(-14438052, 0.2f), AbstractC36835He4.A00(-3494861, 0.2f), AbstractC36835He4.A00(-2990252, 0.2f), iA002};
        A07 = new float[]{0.0f, 0.15428571f, 0.46666667f, 0.6027778f, 0.69166666f, 1.0f};
        A0A = new int[]{16777215, 16777215, AbstractC36835He4.A00(-16777216, 0.3f), AbstractC36835He4.A00(-16777216, 0.2f), 16777215};
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        int iSave = canvas.save();
        canvas.rotate(94.0f, this.A00, this.A01);
        canvas.drawCircle(this.A00, this.A01, this.A02, this.A04);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        RectF rectF = this.A05;
        float f = rect.left;
        float f2 = this.A03;
        AbstractC36439HSu.A15(rect, rectF, f2, f + f2);
        this.A00 = rectF.centerX();
        this.A01 = rectF.centerY();
        this.A02 = AbstractC36435HSq.A01(rect.width());
        SweepGradient sweepGradient = new SweepGradient(this.A00, this.A01, this.A06 ? A08 : A09, A07);
        float f3 = this.A02;
        if (f3 > 0.0f) {
            float f4 = this.A03 / f3;
            float f5 = 1.0f - f4;
            float f6 = (f4 * 0.25f) + f5;
            if (f6 > 1.0f) {
                AbstractC36971HgL.A02("CDSCircularShadowDrawable", AbstractC10760Rg.A0U("Gradient quarter fraction cannot be greater than 1, value is: ", f6));
                return;
            }
            float[] fArr = {0.0f, 0.0f, f5, f6, 1.0f};
            AbstractC36436HSr.A1X(fArr, 0.0f, f5);
            this.A04.setShader(new ComposeShader(new RadialGradient(this.A00, this.A01, f3, A0A, fArr, Shader.TileMode.CLAMP), sweepGradient, PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A04.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A04.setColorFilter(colorFilter);
    }
}
