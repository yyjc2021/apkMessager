package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.DynamicDrawableSpan;
import android.text.style.ImageSpan;

/* renamed from: X.Hjz */
/* loaded from: classes8.dex */
public final class C37181Hjz extends ImageSpan {
    public int A00;
    public Paint A01;

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        AbstractC165617oR.A1U(canvas, 0, paint);
        int iSave = canvas.save();
        try {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int iA0C = i4 - getDrawable().getBounds().bottom;
            int i6 = ((DynamicDrawableSpan) this).mVerticalAlignment;
            if (i6 == 0) {
                iA0C += fontMetricsInt.bottom;
            } else if (i6 == 2) {
                int i7 = fontMetricsInt.top;
                int i8 = fontMetricsInt.bottom;
                iA0C = (((i7 - i8) / 2) + (i4 + i8)) - (AbstractC36437HSs.A0C(getDrawable()) / 2);
            }
            canvas.translate(f, iA0C + this.A00);
            getDrawable().setColorFilter(this.A01.getColorFilter());
            getDrawable().draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
