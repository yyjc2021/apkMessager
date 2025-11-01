package p000X;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.style.ReplacementSpan;

/* renamed from: X.Hk3 */
/* loaded from: classes8.dex */
public final class C37185Hk3 extends ReplacementSpan {
    public int A00;

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        C24750yX.A0I(canvas, charSequence);
        C24750yX.A0G(paint, 8);
        if (charSequence.length() != 0) {
            canvas.drawText(charSequence, i, i2, f, i4, paint);
            Paint paintA0U = AbstractC36435HSq.A0U();
            AbstractC36437HSs.A17(this.A00, paintA0U);
            paintA0U.setStrokeWidth(4.0f);
            float[] fArrA1Y = AbstractC36435HSq.A1Y();
            // fill-array-data instruction
            fArrA1Y[0] = 8.0f;
            fArrA1Y[1] = 8.0f;
            paintA0U.setPathEffect(new DashPathEffect(fArrA1Y, 0.0f));
            paint.getFontMetricsInt();
            float fRound = Math.round(paint.measureText(charSequence, i, i2));
            Path pathA0W = AbstractC36435HSq.A0W();
            float f2 = i4 + 8;
            pathA0W.moveTo(f, f2);
            pathA0W.lineTo(fRound + f, f2);
            canvas.drawPath(pathA0W, paintA0U);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        C24750yX.A0I(paint, charSequence);
        return Math.round(paint.measureText(charSequence, i, i2));
    }
}
