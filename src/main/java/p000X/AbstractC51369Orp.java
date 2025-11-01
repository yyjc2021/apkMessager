package p000X;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* renamed from: X.Orp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51369Orp extends ReplacementSpan {
    public float A00;
    public Paint.FontMetricsInt A01;
    public C53700QYb A02;
    public short A03;

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.A01;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fA0D = AbstractC36435HSq.A0D(fontMetricsInt2.descent, fontMetricsInt2.ascent) * 1.0f;
        C53700QYb c53700QYb = this.A02;
        this.A00 = fA0D / (C53700QYb.A00(c53700QYb).A02(14) != 0 ? r0.A04.getShort(r2 + r0.A00) : (short) 0);
        C51404Osb c51404OsbA00 = C53700QYb.A00(c53700QYb);
        int iA02 = c51404OsbA00.A02(14);
        if (iA02 != 0) {
            c51404OsbA00.A04.getShort(iA02 + c51404OsbA00.A00);
        }
        short s = (short) ((C53700QYb.A00(c53700QYb).A02(12) != 0 ? r4.A04.getShort(r2 + r4.A00) : (short) 0) * this.A00);
        this.A03 = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
