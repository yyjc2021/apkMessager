package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* renamed from: X.Hk4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37186Hk4 extends ReplacementSpan {
    public float A00;

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        C24750yX.A0G(paint, 0);
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        return C09670Ly.A01((fontMetricsInt2.bottom - fontMetricsInt2.ascent) * this.A00);
    }
}
