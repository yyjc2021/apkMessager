package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;

/* renamed from: X.PtL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52785PtL {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public String A04;
    public boolean A05;

    public final void A00(Context context, Canvas canvas, Paint paint, TextPaint textPaint, int i, boolean z, boolean z2) {
        float f;
        AbstractC93754aD.A1K(context, textPaint);
        C24750yX.A0G(paint, 4);
        textPaint.setAlpha(i);
        textPaint.setTextSize(this.A01);
        canvas.save();
        canvas.translate(this.A02, this.A03);
        textPaint.setTextAlign(this.A05 ? Paint.Align.RIGHT : Paint.Align.LEFT);
        if (z2) {
            String str = this.A04;
            int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 15.0f);
            float fMeasureText = z ? textPaint.measureText(" ") : 0.0f;
            Path pathA0W = AbstractC36435HSq.A0W();
            pathA0W.moveTo(20.0f, 0.0f);
            pathA0W.lineTo(40.0f + textPaint.measureText(str) + fMeasureText, 0.0f);
            float f2 = iA04;
            pathA0W.lineTo(20.0f + textPaint.measureText(str) + fMeasureText, this.A00 + f2);
            AbstractC36440HSv.A0o(canvas, paint, pathA0W, 0.0f, this.A00 + f2);
            f = 20.0f;
        } else {
            f = 0.0f;
        }
        canvas.drawText(this.A04, f, this.A00, textPaint);
        canvas.restore();
    }
}
