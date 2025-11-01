package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* renamed from: X.Hk6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37188Hk6 extends ReplacementSpan {
    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        AbstractC165617oR.A1U(canvas, 0, paint);
        float f2 = i4;
        canvas.drawText(charSequence == null ? "" : charSequence, i, i2, f, f2, paint);
        float fMeasureText = paint.measureText(charSequence, i, i2);
        float fAscent = f2 + (paint.ascent() / 3.0f);
        float strokeWidth = paint.getStrokeWidth();
        paint.setStrokeWidth(10.0f);
        canvas.drawLine(f - 30.0f, fAscent, f + fMeasureText + 30.0f, fAscent, paint);
        paint.setStrokeWidth(strokeWidth);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        C24750yX.A0G(paint, 0);
        return (int) paint.measureText(charSequence, i, i2);
    }
}
