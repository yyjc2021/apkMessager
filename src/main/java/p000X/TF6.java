package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* loaded from: classes11.dex */
public final class TF6 {
    public long A00;
    public final Paint A01;
    public final TD5 A02;
    public final TG4 A03;
    public final TFF A04;

    public TF6(Paint paint, TD5 td5, long j) {
        C18P.A1I(td5, paint);
        this.A02 = td5;
        this.A01 = paint;
        this.A00 = j;
        TFF tff = new TFF();
        tff.A05 = 0.0f;
        tff.A06 = 0.0f;
        tff.A02 = 0.0f;
        tff.A03 = 1.0f;
        tff.A04 = 1.0f;
        tff.A00 = 0.0f;
        tff.A01 = 0.0f;
        this.A04 = tff;
        TG4 tg4 = new TG4();
        tg4.A00 = 0.0f;
        tg4.A01 = 0.0f;
        tg4.A08 = 0.0f;
        tg4.A09 = 0.0f;
        tg4.A07 = 0.0f;
        tg4.A04 = 0.0f;
        tg4.A05 = 0.0f;
        tg4.A06 = 0.0f;
        tg4.A03 = -3.4028235E38f;
        tg4.A02 = Float.MAX_VALUE;
        this.A03 = tg4;
    }

    public final void A00(Canvas canvas) {
        int iSave = canvas.save();
        try {
            this.A04.A00(canvas);
            TD5 td5 = this.A02;
            Paint paint = this.A01;
            long j = this.A00;
            C57146Sgy c57146Sgy = td5.A02;
            Rect rect = td5.A01;
            C24750yX.A0G(rect, 1);
            int i = c57146Sgy.A00;
            c57146Sgy.A01.APW(canvas, paint, rect, c57146Sgy.A02[(int) (((j % i) / i) * r1.length)]);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
