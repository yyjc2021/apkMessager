package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

@Deprecated
/* renamed from: X.Ikx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39268Ikx extends AbstractC37191Hk9 {
    public int A00;
    public int A01;
    public Resources A02;
    public Drawable A03;
    public Drawable A04;
    public TextPaint A05;

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        canvas.save();
        int i6 = i5 - this.A04.getBounds().bottom;
        canvas.translate(f, i6);
        super.A02.offsetTo((int) f, i6);
        this.A04.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
            int i3 = fontMetricsInt.top;
            int i4 = this.A01;
            int i5 = i3 - i4;
            fontMetricsInt.top = i5;
            int i6 = fontMetricsInt.bottom + i4;
            fontMetricsInt.bottom = i6;
            fontMetricsInt.ascent = i5;
            fontMetricsInt.descent = i6;
        }
        return AbstractC22355AkG.A01(this.A04);
    }
}
