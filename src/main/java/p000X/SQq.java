package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes11.dex */
public final class SQq extends SQz {
    public Path A00;
    public Path A01;
    public RectF A02;
    public RectF A03;
    public SQf A04;
    public float[] A05;
    public float[] A06;

    public static void A00(Canvas canvas, SQq sQq, SR2 sr2, float f) {
        SQf sQf = sQq.A04;
        int i = sQf.A05 * 2;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2 += 2) {
            fArr[i2] = sQf.A0B[i2 / 2];
        }
        ((SQz) sQq).A04.A06(fArr);
        for (int i3 = 0; i3 < fArr.length; i3 += 2) {
            float f2 = fArr[i3];
            TH2 th2 = ((SeZ) sQq).A00;
            if (th2.A01(f2) && th2.A02(f2)) {
                String strApb = sQf.A00().Apb(sQf.A0B[i3 / 2]);
                Paint paint = ((SQz) sQq).A00;
                Paint.FontMetrics fontMetrics = TUO.A03;
                float fontMetrics2 = paint.getFontMetrics(fontMetrics);
                paint.getTextBounds(strApb, 0, strApb.length(), TUO.A05);
                float fWidth = 0.0f - r1.left;
                float f3 = (-fontMetrics.ascent) + 0.0f;
                Paint.Align textAlign = paint.getTextAlign();
                paint.setTextAlign(Paint.Align.LEFT);
                if (sr2.A00 != 0.0f || sr2.A01 != 0.0f) {
                    fWidth -= r1.width() * sr2.A00;
                    f3 -= fontMetrics2 * sr2.A01;
                }
                canvas.drawText(strApb, fWidth + f2, f3 + f, paint);
                paint.setTextAlign(textAlign);
            }
        }
    }

    @Override // p000X.SQz
    public void A02(float f, float f2) {
        super.A02(f, f2);
        SQf sQf = this.A04;
        String strA01 = sQf.A01();
        Paint paint = ((SQz) this).A00;
        paint.setTypeface(null);
        paint.setTextSize(((TDM) sQf).A00);
        SR1 sr1A03 = TUO.A03(paint, strA01);
        float f3 = sr1A03.A01;
        float fA02 = TUO.A02(paint, "Q");
        double d = 0.0f * 0.017453292f;
        float fCos = (float) Math.cos(d);
        float fAbs = Math.abs(fCos * f3);
        float fSin = (float) Math.sin(d);
        float fAbs2 = fAbs + Math.abs(fSin * fA02);
        float fAbs3 = Math.abs(f3 * fSin) + Math.abs(fA02 * fCos);
        C58534TMe c58534TMe = SR1.A02;
        SR1 sr1 = (SR1) c58534TMe.A02();
        sr1.A01 = fAbs2;
        sr1.A00 = fAbs3;
        sQf.A00 = Math.round(fAbs3);
        c58534TMe.A03(sr1);
        c58534TMe.A03(sr1A03);
    }
}
