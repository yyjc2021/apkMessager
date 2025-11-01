package p000X;

import android.graphics.Paint;
import android.text.style.ImageSpan;

/* renamed from: X.Hjy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37180Hjy extends ImageSpan {
    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        C24750yX.A0G(paint, 0);
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        getDrawable().setBounds(0, fontMetricsInt2.ascent, C09670Ly.A01((fontMetricsInt2.bottom - fontMetricsInt2.ascent) * (getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight())), fontMetricsInt2.bottom);
        return super.getSize(paint, charSequence, i, i2, fontMetricsInt);
    }
}
