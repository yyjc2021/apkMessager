package p000X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes11.dex */
public final class TXk implements LineHeightSpan {
    public float A00;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        if (i5 - fontMetricsInt.ascent > 0) {
            int iA04 = AbstractC56225RyY.A04(this.A00);
            int iCeil = (int) Math.ceil(i5 * ((iA04 * 1.0f) / r2));
            fontMetricsInt.descent = iCeil;
            fontMetricsInt.ascent = iCeil - iA04;
        }
    }
}
