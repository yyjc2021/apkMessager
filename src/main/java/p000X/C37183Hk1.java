package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ImageSpan;

/* renamed from: X.Hk1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37183Hk1 extends ImageSpan {
    public int A00;

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        AbstractC165617oR.A1U(canvas, 0, paint);
        canvas.save();
        canvas.translate(f + this.A00, (((paint.getFontMetrics().ascent + paint.getFontMetrics().descent) / 2.0f) + i4) - getDrawable().getBounds().exactCenterY());
        getDrawable().draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return getDrawable().getBounds().right + (this.A00 * 2);
    }
}
