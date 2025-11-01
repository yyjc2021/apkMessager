package p000X;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.style.LineHeightSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* renamed from: X.Iot, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39429Iot extends C39430Iou implements LineHeightSpan {
    public final int A00;
    public final int A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39429Iot(DisplayMetrics displayMetrics, JX6 jx6, Integer num, int i, int i2, int i3, int i4, boolean z) {
        super(displayMetrics, jx6, num, i, i3);
        C24750yX.A0G(num, 2);
        this.A01 = i2;
        this.A02 = z;
        this.A00 = i4;
        float fApplyDimension = TypedValue.applyDimension(2, 22.0f, displayMetrics) * (i + 1);
        float f = ((C39430Iou) this).A01 + ((C39430Iou) this).A02;
        ((AbstractC42158Jyd) this).A00 = fApplyDimension < f ? f : fApplyDimension;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        C18O.A1N(charSequence, 0, fontMetricsInt);
        Spanned spanned = (Spanned) charSequence;
        spanned.getSpanStart(this);
        boolean zA1U = C18O.A1U(i2, spanned.getSpanEnd(this));
        if (this.A02) {
            int i6 = fontMetricsInt.descent;
            int i7 = fontMetricsInt.ascent;
            int i8 = i6 - i7;
            int i9 = this.A01;
            if (i8 > i9) {
                float f = i9 / i8;
                fontMetricsInt.ascent = (int) (i7 * f);
                i5 = (int) (i6 * f);
                fontMetricsInt.descent = i5;
            } else {
                int i10 = i9 - i8;
                i5 = i6 + (i10 / 2);
                fontMetricsInt.descent = i5;
                fontMetricsInt.ascent = i7 - (i10 / 2);
            }
            if (zA1U) {
                int i11 = this.A00;
                fontMetricsInt.descent = i5 + i11;
                fontMetricsInt.bottom += i11;
            }
        }
    }
}
