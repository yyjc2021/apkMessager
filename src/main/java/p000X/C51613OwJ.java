package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.List;

/* renamed from: X.OwJ */
/* loaded from: classes10.dex */
public final class C51613OwJ extends AbstractC53782Qb4 {
    public float A00;
    public int A01;
    public Paint A02;
    public RectF A03;
    public C53550QNp A04;
    public C53550QNp A05;
    public C53550QNp A06;
    public List A07;
    public double[] A08;

    @Override // p000X.AbstractC53782Qb4
    public void A08(Canvas canvas) {
        int length = this.A08.length;
        if (length >= 4) {
            C53550QNp c53550QNp = this.A04;
            float[] fArr = this.A0C;
            if (A07(c53550QNp, fArr)) {
                float f = fArr[0];
                float f2 = fArr[1];
                C53938QjL c53938QjL = this.A0B;
                C53550QNp c53550QNp2 = this.A05;
                c53938QjL.A06(c53550QNp2);
                boolean zA1U = AbstractC93754aD.A1U(this.A01, 255);
                boolean zA1P = AnonymousClass001.A1P(length, 4);
                if (zA1U && !zA1P) {
                    this.A02.setAlpha(255);
                    C53550QNp c53550QNp3 = this.A06;
                    double d = c53550QNp.A03;
                    double d2 = d;
                    c53550QNp3.A03 = d;
                    double d3 = c53550QNp.A00;
                    c53550QNp3.A00 = d3;
                    double d4 = c53550QNp.A01 + f;
                    c53550QNp3.A01 = d4;
                    double d5 = c53550QNp.A02 + f2;
                    c53550QNp3.A02 = d5;
                    double d6 = c53550QNp2.A02;
                    if (d4 < d6) {
                        double d7 = c53550QNp2.A01;
                        if (d7 < d5) {
                            double d8 = c53550QNp2.A00;
                            if (d2 < d8) {
                                double d9 = c53550QNp2.A03;
                                if (d9 < d3) {
                                    if (d4 < d7) {
                                        c53550QNp3.A01 = d7;
                                        d4 = d7;
                                    }
                                    if (d2 < d9) {
                                        c53550QNp3.A03 = d9;
                                        d2 = d9;
                                    }
                                    if (d5 > d6) {
                                        c53550QNp3.A02 = d6;
                                    }
                                    if (d3 > d8) {
                                        c53550QNp3.A00 = d8;
                                    }
                                }
                            }
                        }
                    }
                    c53938QjL.A07(fArr, d4, d2);
                    RectF rectF = this.A03;
                    float f3 = fArr[0];
                    float f4 = fArr[1];
                    rectF.set(f3, f4, f3, f4);
                    c53938QjL.A07(fArr, c53550QNp3.A01, c53550QNp3.A00);
                    rectF.union(fArr[0], fArr[1]);
                    c53938QjL.A07(fArr, c53550QNp3.A02, c53550QNp3.A03);
                    rectF.union(fArr[0], fArr[1]);
                    c53938QjL.A07(fArr, c53550QNp3.A02, c53550QNp3.A00);
                    rectF.union(fArr[0], fArr[1]);
                    float f5 = rectF.left;
                    float f6 = this.A00;
                    rectF.left = f5 - f6;
                    rectF.top -= f6;
                    rectF.right += f6;
                    rectF.bottom += f6;
                    canvas.saveLayerAlpha(rectF, this.A01, 31);
                }
                Paint paint = this.A02;
                paint.setAlpha(zA1P ? this.A01 : 255);
                while (f <= f2) {
                    int length2 = this.A08.length;
                    for (int i = 0; i < length2; i += 4) {
                        double[] dArr = this.A08;
                        double d10 = f;
                        c53938QjL.A07(fArr, dArr[i] + d10, dArr[i + 1]);
                        float f7 = fArr[0];
                        float f8 = fArr[1];
                        double[] dArr2 = this.A08;
                        c53938QjL.A07(fArr, dArr2[i + 2] + d10, dArr2[i + 3]);
                        canvas.drawLine(f7, f8, fArr[0], fArr[1], paint);
                    }
                    f += 1.0f;
                }
                if (!zA1U || zA1P) {
                    return;
                }
                canvas.restore();
            }
        }
    }
}
