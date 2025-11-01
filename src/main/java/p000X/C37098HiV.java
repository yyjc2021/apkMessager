package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.HiV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37098HiV extends Drawable {
    public int A04;
    public boolean A05;
    public int A06;
    public final Paint A07 = AbstractC36437HSs.A0T();
    public final Path A08 = AbstractC36435HSq.A0W();
    public final RectF A09 = AbstractC36435HSq.A0a();
    public int A00 = Integer.MIN_VALUE;
    public int A02 = -2147450625;
    public int A03 = 10;
    public int A01 = 20;

    private final void A00(Canvas canvas, int i) {
        Paint paint = this.A07;
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        Path path = this.A08;
        path.reset();
        path.setFillType(Path.FillType.EVEN_ODD);
        RectF rectF = this.A09;
        float fMin = (float) Math.min(this.A04, this.A01 / 2);
        path.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    private final void A01(Canvas canvas, int i, int i2) {
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        int iWidth = rectA0J.width();
        int i3 = this.A03;
        int i4 = ((iWidth - (i3 * 2)) * i) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        this.A09.set(rectA0J.left + i3, (rectA0J.bottom - i3) - this.A01, r1 + i4, r5 + r0);
        A00(canvas, i2);
    }

    private final void A02(Canvas canvas, int i, int i2) {
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        int iHeight = rectA0J.height();
        int i3 = this.A03;
        int i4 = ((iHeight - (i3 * 2)) * i) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        this.A09.set(rectA0J.left + i3, rectA0J.top + i3, r1 + this.A01, r5 + i4);
        A00(canvas, i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        boolean z = this.A05;
        int i = this.A00;
        if (z) {
            A02(canvas, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, i);
            A02(canvas, this.A06, this.A02);
        } else {
            A01(canvas, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, i);
            A01(canvas, this.A06, this.A02);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int color = this.A07.getColor() >>> 24;
        if (color != 0) {
            return color != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        C24750yX.A0G(rect, 0);
        int i = this.A03;
        rect.set(i, i, i, i);
        return this.A03 != 0;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        this.A06 = i;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A07.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A07.setColorFilter(colorFilter);
    }
}
