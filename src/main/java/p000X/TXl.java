package p000X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes11.dex */
public final class TXl implements LineHeightSpan {
    public int A03;
    public int A05;
    public final float A06;
    public final float A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final int A0B;
    public int A02 = Integer.MIN_VALUE;
    public int A00 = Integer.MIN_VALUE;
    public int A01 = Integer.MIN_VALUE;
    public int A04 = Integer.MIN_VALUE;

    public TXl(float f, float f2, int i, boolean z, boolean z2, boolean z3) {
        this.A06 = f;
        this.A0B = i;
        this.A09 = z;
        this.A0A = z2;
        this.A07 = f2;
        this.A08 = z3;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            throw AnonymousClass001.A0P("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        int i6 = fontMetricsInt.descent;
        int i7 = fontMetricsInt.ascent;
        int i8 = i6 - i7;
        if (i8 > 0) {
            boolean zA1P = AnonymousClass001.A1P(i, 0);
            boolean z = i2 == this.A0B;
            if (zA1P && z && this.A09 && this.A0A) {
                return;
            }
            int i9 = this.A02;
            if (i9 == Integer.MIN_VALUE) {
                int iA04 = AbstractC56225RyY.A04(this.A06);
                int i10 = iA04 - i8;
                if (!this.A08 || i10 > 0) {
                    float fAbs = this.A07;
                    if (fAbs == -1.0f) {
                        fAbs = Math.abs(i7) / i8;
                    }
                    float f = i10;
                    int iA042 = i6 + AbstractC56225RyY.A04(i10 <= 0 ? f * fAbs : f * (1.0f - fAbs));
                    this.A01 = iA042;
                    i9 = iA042 - iA04;
                    this.A00 = i9;
                    if (this.A09) {
                        i9 = i7;
                    }
                    this.A02 = i9;
                    if (this.A0A) {
                        iA042 = i6;
                    }
                    this.A04 = iA042;
                    this.A03 = i7 - i9;
                    i5 = iA042 - i6;
                } else {
                    this.A00 = i7;
                    this.A01 = i6;
                    this.A02 = i7;
                    i9 = i7;
                    this.A04 = i6;
                    i5 = 0;
                    this.A03 = 0;
                }
                this.A05 = i5;
            }
            if (!zA1P) {
                i9 = this.A00;
            }
            fontMetricsInt.ascent = i9;
            fontMetricsInt.descent = z ? this.A04 : this.A01;
        }
    }
}
