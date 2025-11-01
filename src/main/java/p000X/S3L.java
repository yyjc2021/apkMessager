package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* loaded from: classes11.dex */
public final class S3L extends ReplacementSpan {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public boolean A07;
    public int A08;
    public Paint.FontMetricsInt A09;

    public final int A00() {
        if (this.A07) {
            return this.A08;
        }
        throw AnonymousClass001.A0P("PlaceholderSpan is not laid out yet.");
    }

    public final Paint.FontMetricsInt A01() {
        Paint.FontMetricsInt fontMetricsInt = this.A09;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        C24750yX.A0O("fontMetrics");
        throw C0RU.createAndThrow();
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float f;
        float f2;
        int iA00;
        int iA002;
        this.A07 = true;
        float textSize = paint.getTextSize();
        this.A09 = paint.getFontMetricsInt();
        if (A01().descent <= A01().ascent) {
            throw AnonymousClass001.A0L("Invalid fontMetrics: line height can not be negative.");
        }
        int i3 = this.A06;
        if (i3 != 0) {
            if (i3 == 1) {
                f = this.A02 * textSize;
            }
            throw AnonymousClass001.A0L("Unsupported unit.");
        }
        f = this.A02 * this.A01;
        this.A05 = AbstractC56225RyY.A04(f);
        int i4 = this.A03;
        if (i4 != 0) {
            if (i4 == 1) {
                f2 = this.A00 * textSize;
            }
            throw AnonymousClass001.A0L("Unsupported unit.");
        }
        f2 = this.A00 * this.A01;
        this.A08 = AbstractC56225RyY.A04(f2);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = A01().ascent;
            fontMetricsInt.descent = A01().descent;
            fontMetricsInt.leading = A01().leading;
            switch (this.A04) {
                case 0:
                    if (fontMetricsInt.ascent > (-A00())) {
                        iA00 = -A00();
                        fontMetricsInt.ascent = iA00;
                        break;
                    }
                    break;
                case 1:
                case 4:
                    iA002 = fontMetricsInt.ascent;
                    if (iA002 + A00() > fontMetricsInt.descent) {
                        fontMetricsInt.descent = iA002 + A00();
                        break;
                    }
                    break;
                case 2:
                case 5:
                    int i5 = fontMetricsInt.ascent;
                    int i6 = fontMetricsInt.descent;
                    if (i5 > i6 - A00()) {
                        iA00 = i6 - A00();
                        fontMetricsInt.ascent = iA00;
                        break;
                    }
                    break;
                case 3:
                default:
                    int i7 = fontMetricsInt.descent;
                    int i8 = fontMetricsInt.ascent;
                    int i9 = i7 - i8;
                    if (i9 < A00()) {
                        iA002 = i8 - ((A00() - i9) / 2);
                        fontMetricsInt.ascent = iA002;
                        fontMetricsInt.descent = iA002 + A00();
                        break;
                    }
                    break;
            }
            fontMetricsInt.top = Math.min(A01().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(A01().bottom, fontMetricsInt.descent);
        }
        if (this.A07) {
            return this.A05;
        }
        throw AnonymousClass001.A0P("PlaceholderSpan is not laid out yet.");
    }
}
