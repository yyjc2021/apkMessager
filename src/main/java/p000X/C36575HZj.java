package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.HZj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36575HZj extends Drawable implements C4E4 {
    public final float A01;
    public final int A02;
    public final int A05;
    public final int A06;
    public final float A07;
    public final float A00 = 2.0f;
    public final Paint A03 = AbstractC36437HSs.A0T();
    public final Path A04 = AbstractC36435HSq.A0W();

    public C36575HZj(MigColorScheme migColorScheme, float f, float f2, int i) {
        this.A01 = f;
        this.A07 = f2;
        this.A05 = i;
        this.A06 = migColorScheme.AbF();
        this.A02 = migColorScheme.AbD();
    }

    @Override // p000X.C4BZ
    /* renamed from: BX4 */
    public boolean isEquivalentTo(C4E4 c4e4) {
        C24750yX.A0G(c4e4, 0);
        if (c4e4 instanceof C36575HZj) {
            return C24750yX.areEqual(((C36575HZj) c4e4).A04, this.A04);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Paint paint = this.A03;
        int i = this.A05;
        AbstractC36437HSs.A18(i, paint);
        if (!canvas.isHardwareAccelerated()) {
            paint.setShadowLayer(10.0f, 0.0f, 4.0f, this.A06);
            Path path = this.A04;
            canvas.drawPath(path, paint);
            paint.setShadowLayer(20.0f, 0.0f, 1.0f, this.A02);
            canvas.drawPath(path, paint);
            return;
        }
        if (i != 0) {
            canvas.drawPath(this.A04, paint);
        }
        int i2 = 0;
        do {
            float f = this.A07;
            float f2 = i2;
            float f3 = 0.5f * f * f2;
            AbstractC36435HSq.A1Q(paint);
            paint.setColor(this.A02);
            AbstractC36435HSq.A1P(0.1f - (f2 * 0.03f), 255.0f, paint);
            paint.setStrokeWidth((f * 2.0f) + f3);
            canvas.save();
            canvas.translate(f3 + 0.0f, f3 + 1.0f);
            canvas.drawPath(this.A04, paint);
            canvas.restore();
            i2++;
        } while (i2 < 3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        RectF rectF = new RectF(copyBounds());
        float fWidth = rectF.width();
        float fWidth2 = rectF.width();
        float f = this.A00;
        rectF.inset(AbstractC36436HSr.A00(fWidth, fWidth2 / f), AbstractC36436HSr.A00(rectF.height(), rectF.height() / f));
        Path path = this.A04;
        path.reset();
        RectF rectF2 = new RectF(rectF);
        float f2 = this.A01;
        path.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
