package p000X;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.style.LineHeightSpan;

/* renamed from: X.Jyl */
/* loaded from: classes8.dex */
public final class C42166Jyl implements LineHeightSpan {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Integer A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iIntValue;
        C18O.A1N(charSequence, 0, fontMetricsInt);
        if (this.A01 == Integer.MAX_VALUE || this.A03 == Integer.MAX_VALUE || this.A04 == Integer.MAX_VALUE || this.A02 == Integer.MAX_VALUE) {
            this.A01 = fontMetricsInt.ascent;
            this.A03 = fontMetricsInt.descent;
            this.A04 = fontMetricsInt.top;
            this.A02 = fontMetricsInt.bottom;
        }
        Spanned spanned = (Spanned) charSequence;
        int spanStart = spanned.getSpanStart(this);
        int spanEnd = spanned.getSpanEnd(this);
        boolean zA1Z = AbstractC36437HSs.A1Z(i, spanStart);
        boolean zA1U = C18O.A1U(i2, spanEnd);
        if (this.A08 != null) {
            int i11 = (this.A0B || !zA1Z) ? 0 : this.A05;
            int i12 = (i2 >= charSequence.length() || charSequence.charAt(i2 + (-1)) != '\n' || this.A0A) ? 0 : this.A00;
            Integer num = this.A08;
            if (num == null || (iIntValue = num.intValue()) <= 0) {
                fontMetricsInt.ascent = this.A01 - i11;
                i10 = this.A03 + i12;
            } else {
                int i13 = (iIntValue - (this.A03 - this.A01)) / 2;
                fontMetricsInt.ascent = (int) ((r2 - (i11 + i13)) * 1.0f);
                i10 = (int) ((r3 + i13 + i12) * 1.0f);
            }
            fontMetricsInt.descent = i10;
            return;
        }
        if (zA1Z) {
            int i14 = fontMetricsInt.ascent;
            boolean z = this.A0B;
            if (z) {
                i8 = this.A07;
            } else {
                i8 = this.A05;
                if (i8 == 0) {
                    i8 = this.A06;
                }
            }
            fontMetricsInt.ascent = i14 - i8;
            int i15 = fontMetricsInt.top;
            if (z) {
                i9 = this.A07;
            } else {
                i9 = this.A05;
                if (i9 == 0) {
                    i9 = this.A06;
                }
            }
            fontMetricsInt.top = i15 - i9;
        } else {
            fontMetricsInt.ascent = this.A01;
            fontMetricsInt.descent = this.A03;
        }
        if (zA1U) {
            int i16 = fontMetricsInt.descent;
            boolean z2 = this.A09;
            if (z2) {
                i6 = this.A07;
            } else {
                i6 = this.A00;
                if (i6 == 0) {
                    i6 = this.A06;
                }
            }
            fontMetricsInt.descent = i16 + i6;
            int i17 = fontMetricsInt.bottom;
            if (z2) {
                i7 = this.A07;
            } else {
                i7 = this.A00;
                if (i7 == 0) {
                    i7 = this.A06;
                }
            }
            i5 = i17 + i7;
        } else {
            fontMetricsInt.descent = this.A03;
            i5 = this.A02;
        }
        fontMetricsInt.bottom = i5;
    }
}
