package p000X;

import android.graphics.Paint;
import android.graphics.RectF;

/* loaded from: classes11.dex */
public abstract class SQz extends SeZ {
    public Paint A00;
    public Paint A01;
    public Paint A02;
    public SQj A03;
    public TNN A04;
    public Paint A05;

    public SQz(SQj sQj, TNN tnn, TH2 th2) {
        super.A00 = th2;
        this.A04 = tnn;
        this.A03 = sQj;
        if (th2 != null) {
            this.A00 = AbstractC36435HSq.A0V(1);
            Paint paint = new Paint();
            this.A02 = paint;
            paint.setColor(-7829368);
            this.A02.setStrokeWidth(1.0f);
            AbstractC36435HSq.A1Q(this.A02);
            this.A02.setAlpha(90);
            Paint paint2 = new Paint();
            this.A01 = paint2;
            paint2.setColor(-16777216);
            this.A01.setStrokeWidth(1.0f);
            Paint paint3 = this.A01;
            Paint.Style style = Paint.Style.STROKE;
            paint3.setStyle(style);
            Paint paintA0V = AbstractC36435HSq.A0V(1);
            this.A05 = paintA0V;
            paintA0V.setStyle(style);
        }
    }

    public void A01(float f, float f2) {
        if (this instanceof SQq) {
            SQq sQq = (SQq) this;
            TH2 th2 = ((SeZ) sQq).A00;
            if (th2.A04.width() > 10.0f && th2.A02 > 1.0f) {
                TNN tnn = ((SQz) sQq).A04;
                RectF rectF = th2.A04;
                SR0 sr0A02 = tnn.A02(rectF.left, rectF.top);
                SR0 sr0A022 = tnn.A02(rectF.right, rectF.top);
                f = (float) sr0A02.A00;
                f2 = (float) sr0A022.A00;
                C58534TMe c58534TMe = SR0.A02;
                c58534TMe.A03(sr0A02);
                c58534TMe.A03(sr0A022);
            }
            sQq.A02(f, f2);
            return;
        }
        TH2 th22 = super.A00;
        if (th22 != null && th22.A04.width() > 10.0f && th22.A03 > 1.0f) {
            TNN tnn2 = this.A04;
            RectF rectF2 = th22.A04;
            SR0 sr0A023 = tnn2.A02(rectF2.left, rectF2.top);
            SR0 sr0A024 = tnn2.A02(rectF2.left, rectF2.bottom);
            f = (float) sr0A024.A01;
            f2 = (float) sr0A023.A01;
            C58534TMe c58534TMe2 = SR0.A02;
            c58534TMe2.A03(sr0A023);
            c58534TMe2.A03(sr0A024);
        }
        A02(f, f2);
    }

    public void A02(float f, float f2) {
        double dFloor;
        SQj sQj = this.A03;
        double dA01 = AbstractC165607oQ.A01(f2, f);
        if (dA01 <= 0.0d || Double.isInfinite(dA01)) {
            sQj.A0B = new float[0];
            sQj.A05 = 0;
            return;
        }
        double dA00 = TUO.A00(dA01 / 6.0d);
        if (sQj.A0A) {
            double d = sQj.A03;
            if (dA00 < d) {
                dA00 = d;
            }
        }
        double dA002 = TUO.A00(Math.pow(10.0d, (int) Math.log10(dA00)));
        if (((int) (dA00 / dA002)) > 5) {
            dA00 = Math.floor(dA002 * 10.0d);
        }
        int i = 0;
        double dCeil = dA00 != 0.0d ? Math.ceil(f / dA00) * dA00 : 0.0d;
        if (dA00 == 0.0d) {
            dFloor = 0.0d;
        } else {
            dFloor = Math.floor(f2 / dA00) * dA00;
            if (dFloor != Double.POSITIVE_INFINITY) {
                double d2 = dFloor + 0.0d;
                dFloor = Double.longBitsToDouble(Double.doubleToRawLongBits(d2) + (d2 >= 0.0d ? 1L : -1L));
            }
        }
        if (dA00 != 0.0d) {
            for (double d3 = dCeil; d3 <= dFloor; d3 += dA00) {
                i++;
            }
        }
        sQj.A05 = i;
        float[] fArr = sQj.A0B;
        if (fArr.length < i) {
            fArr = new float[i];
            sQj.A0B = fArr;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (dCeil == 0.0d) {
                dCeil = 0.0d;
            }
            fArr[i2] = (float) dCeil;
            dCeil += dA00;
        }
        sQj.A04 = dA00 < 1.0d ? (int) Math.ceil(-Math.log10(dA00)) : 0;
    }
}
