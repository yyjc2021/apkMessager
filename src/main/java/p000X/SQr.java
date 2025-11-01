package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.List;

/* loaded from: classes11.dex */
public final class SQr extends SQz {
    public RectF A00;
    public SQg A01;
    public Paint A02;
    public Path A03;
    public Path A04;
    public Path A05;
    public RectF A06;
    public RectF A07;
    public float[] A08;
    public float[] A09;

    public SQr(SQg sQg, TNN tnn, TH2 th2) {
        super(sQg, tnn, th2);
        this.A04 = AbstractC36435HSq.A0W();
        this.A00 = new RectF();
        this.A08 = new float[2];
        this.A03 = AbstractC36435HSq.A0W();
        this.A07 = new RectF();
        this.A05 = AbstractC36435HSq.A0W();
        this.A09 = new float[2];
        this.A06 = new RectF();
        this.A01 = sQg;
        if (((SeZ) this).A00 != null) {
            Paint paint = ((SQz) this).A00;
            paint.setColor(-16777216);
            paint.setTextSize(TUO.A01(10.0f));
            Paint paintA0V = AbstractC36435HSq.A0V(1);
            this.A02 = paintA0V;
            paintA0V.setColor(-7829368);
            this.A02.setStrokeWidth(1.0f);
            AbstractC36435HSq.A1Q(this.A02);
        }
    }

    private float[] A00() {
        float[] fArr = this.A08;
        int length = fArr.length;
        SQg sQg = this.A01;
        int i = sQg.A05 * 2;
        if (length != i) {
            fArr = new float[i];
            this.A08 = fArr;
        }
        for (int i2 = 0; i2 < fArr.length; i2 += 2) {
            fArr[i2 + 1] = sQg.A0B[i2 / 2];
        }
        super.A04.A06(fArr);
        return fArr;
    }

    public void A03() {
        List list = this.A01.A07;
        if (list.size() > 0) {
            float[] fArr = this.A09;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            this.A05.reset();
            if (0 < list.size()) {
                list.get(0);
                throw AnonymousClass001.A0R("isEnabled");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        SQg sQg = this.A01;
        if (((TDM) sQg).A04) {
            float[] fArrA00 = A00();
            Paint paint = ((SQz) this).A00;
            paint.setTypeface(null);
            paint.setTextSize(((TDM) sQg).A00);
            paint.setColor(((TDM) sQg).A03);
            float f3 = ((TDM) sQg).A01;
            float fA02 = (TUO.A02(paint, "A") / 2.5f) + ((TDM) sQg).A02;
            Integer num = sQg.A00;
            Integer num2 = sQg.A01;
            Integer num3 = C0RG.A00;
            if (num != num3) {
                paint.setTextAlign(Paint.Align.LEFT);
                f = ((SeZ) this).A00.A04.right;
            } else {
                if (num2 == num3) {
                    paint.setTextAlign(Paint.Align.RIGHT);
                    f2 = ((SeZ) this).A00.A04.left - f3;
                    i = 0;
                    i2 = sQg.A05;
                    while (i < i2) {
                        canvas.drawText((i < 0 || i >= sQg.A0B.length) ? "" : sQg.A00().Apb(sQg.A0B[i]), f2, fArrA00[(i * 2) + 1] + fA02, paint);
                        i++;
                    }
                }
                paint.setTextAlign(Paint.Align.LEFT);
                f = ((SeZ) this).A00.A04.left;
            }
            f2 = f + f3;
            i = 0;
            i2 = sQg.A05;
            while (i < i2) {
            }
        }
    }

    public void A05(Canvas canvas) {
        SQg sQg = this.A01;
        if (((TDM) sQg).A04 && sQg.A08) {
            Paint paint = super.A01;
            paint.setColor(-7829368);
            paint.setStrokeWidth(1.0f);
            Integer num = sQg.A00;
            Integer num2 = C0RG.A00;
            RectF rectF = ((SeZ) this).A00.A04;
            float f = num == num2 ? rectF.left : rectF.right;
            canvas.drawLine(f, rectF.top, f, rectF.bottom, paint);
        }
    }

    public void A06(Canvas canvas) {
        SQg sQg = this.A01;
        if (((TDM) sQg).A04 && sQg.A09) {
            int iSave = canvas.save();
            RectF rectF = this.A00;
            rectF.set(((SeZ) this).A00.A04);
            rectF.inset(0.0f, -1.0f);
            canvas.clipRect(rectF);
            float[] fArrA00 = A00();
            Paint paint = super.A02;
            AbstractC56226RyZ.A17(paint);
            Path path = this.A04;
            path.reset();
            for (int i = 0; i < fArrA00.length; i += 2) {
                TH2 th2 = ((SeZ) this).A00;
                int i2 = i + 1;
                path.moveTo(th2.A04.left, fArrA00[i2]);
                path.lineTo(th2.A04.right, fArrA00[i2]);
                canvas.drawPath(path, paint);
                path.reset();
            }
            canvas.restoreToCount(iSave);
        }
    }
}
