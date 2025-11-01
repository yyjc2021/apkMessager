package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

@Deprecated
/* renamed from: X.5uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125105uf extends Drawable {
    public final Paint A00;
    public final StaticLayout A01;
    public final Integer A02;

    public C125105uf(Integer num, String str, int i, int i2, int i3) {
        Paint paint = new Paint();
        this.A00 = paint;
        this.A02 = num;
        paint.setAntiAlias(true);
        paint.setColor(i3);
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        C24750yX.A0C(Resources.getSystem());
        textPaint.setTextSize(AbstractC81593qX.A06(r0, i));
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textPaint.setColor(i2);
        this.A01 = new StaticLayout(str, textPaint, (int) textPaint.measureText(str), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iHeight = bounds.height();
        int iWidth = bounds.width();
        int iHeight2 = this.A02 == null ? bounds.height() / 2 : AbstractC81593qX.A02(r0.intValue());
        StaticLayout staticLayout = this.A01;
        int height = (iHeight - staticLayout.getHeight()) / 2;
        int width = (iWidth - staticLayout.getWidth()) / 2;
        float f = iHeight2;
        canvas.drawRoundRect(new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom), f, f, this.A00);
        canvas.save();
        canvas.translate(bounds.left + width, bounds.top + height);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int width = this.A01.getWidth() + 16;
        if (width <= i5) {
            super.setBounds(i, i2, i3, i4);
        } else {
            int i6 = (width - i5) / 2;
            super.setBounds(i - i6, i2, i3 + i6, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.setColorFilter(colorFilter);
    }
}
