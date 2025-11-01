package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.List;

/* renamed from: X.Hl2 */
/* loaded from: classes8.dex */
public final class C37236Hl2 extends View {
    public static final Property A0D;
    public static final Property A0E;
    public static final Interpolator A0F = new DecelerateInterpolator(5.0f);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public Paint A07;
    public Paint A08;
    public RectF A09;
    public ClipDrawable A0A;
    public Drawable A0B;
    public List A0C;

    static {
        Class cls = Float.TYPE;
        A0D = new C37203HkL(cls, 9);
        A0E = new C37203HkL(cls, 10);
    }

    private final void A00(Canvas canvas, ClipDrawable clipDrawable, Drawable drawable, EnumC39886IwV enumC39886IwV, float f, float f2, float f3, float f4) {
        float f5;
        if (drawable == null || clipDrawable == null) {
            return;
        }
        float f6 = f4 - (this.A05 / 2.0f);
        RectF rectF = this.A09;
        AbstractC36438HSt.A15(rectF, f2, f6, f3);
        int i = (int) (f6 - (this.A05 * 1.5f));
        if (i > 0) {
            float f7 = i;
            drawable.setBounds((int) (f2 - f7), (int) (f3 - f7), (int) (f2 + f7), (int) (f3 + f7));
            clipDrawable.setBounds(drawable.getBounds());
            if (enumC39886IwV == EnumC39886IwV.A05) {
                f5 = 90.0f;
            } else if (enumC39886IwV == EnumC39886IwV.A04) {
                f5 = 180.0f;
            } else {
                f5 = 0.0f;
                if (enumC39886IwV == EnumC39886IwV.A02) {
                    f5 = 270.0f;
                }
            }
            int iSave = canvas.save();
            canvas.rotate(f5, rectF.centerX(), rectF.centerY());
            drawable.draw(canvas);
            clipDrawable.setLevel((int) (10000.0f * (f >= 0.97f ? 1.0f : f / 0.97f)));
            clipDrawable.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        C24750yX.A0G(canvas, 0);
        List list = this.A0C;
        if (list.isEmpty() || (i = this.A06) < 0 || i >= list.size()) {
            return;
        }
        float fA04 = AbstractC36435HSq.A04(this) / 2.0f;
        float fA02 = AbstractC36436HSr.A02(this);
        float f = this.A00;
        float f2 = this.A03;
        float fA00 = AbstractC36435HSq.A00(f, 0.0f, 1.0f - f2);
        float fA002 = AbstractC36435HSq.A00(f, this.A02, f2);
        Paint paint = this.A07;
        float strokeWidth = fA00 + fA002 + paint.getStrokeWidth() + this.A01;
        float f3 = this.A03;
        float f4 = fA04 - (strokeWidth * f3);
        float interpolation = this.A05 * A0F.getInterpolation(1.0f - f3);
        paint.setStrokeWidth(interpolation);
        Paint paint2 = this.A08;
        paint2.setStrokeWidth(interpolation + 1.0f);
        canvas.drawCircle(f4, fA02, fA00, paint);
        float f5 = this.A04;
        if (f5 >= 0.97f) {
            RectF rectF = this.A09;
            AbstractC36438HSt.A15(rectF, f4, fA00, fA02);
            canvas.drawArc(rectF, 0.0f, ((f5 - 0.97f) / 0.029999971f) * 360.0f, false, paint2);
        }
        A00(canvas, this.A0A, this.A0B, (EnumC39886IwV) list.get(this.A06), this.A04, f4, fA02, fA00);
        paint.setStrokeWidth(this.A05);
        float strokeWidth2 = f4 + fA00 + this.A01 + paint.getStrokeWidth() + fA002;
        if (this.A06 < AbstractC22353AkE.A05(list, 1)) {
            canvas.drawCircle(strokeWidth2, fA02, fA002, paint);
            A00(canvas, this.A0A, this.A0B, (EnumC39886IwV) list.get(this.A06 + 1), 0.0f, strokeWidth2, fA02, fA002);
            strokeWidth2 = strokeWidth2 + fA002 + this.A01 + paint.getStrokeWidth() + this.A02;
        }
        int size = list.size();
        for (int i2 = this.A06 + 2; i2 < size; i2++) {
            canvas.drawCircle(strokeWidth2, fA02, this.A02, paint);
            strokeWidth2 = strokeWidth2 + (this.A02 * 2.0f) + this.A01 + paint.getStrokeWidth();
        }
    }
}
