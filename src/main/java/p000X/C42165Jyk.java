package p000X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* renamed from: X.Jyk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42165Jyk implements LineHeightSpan {
    public int A00;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        C18O.A1N(charSequence, 0, fontMetricsInt);
        if (i2 <= i || i2 >= charSequence.length() || i2 - 1 < 0 || i5 >= charSequence.length()) {
            return;
        }
        char cCharAt = charSequence.charAt(i5);
        if (Character.valueOf(cCharAt) == null || cCharAt != '\n') {
            return;
        }
        int i6 = fontMetricsInt.descent;
        int i7 = this.A00;
        fontMetricsInt.descent = i6 + i7;
        fontMetricsInt.bottom += i7;
    }
}
