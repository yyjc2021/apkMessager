package p000X;

import android.graphics.Paint;

/* loaded from: classes11.dex */
public final class SQg extends SQj {
    public Integer A00;
    public Integer A01;

    public SQg() {
        Integer num = C0RG.A00;
        this.A01 = num;
        this.A00 = num;
        ((TDM) this).A02 = 0.0f;
    }

    public float A03(Paint paint) {
        paint.setTextSize(((TDM) this).A00);
        String strA01 = A01();
        int i = TUO.A00;
        return Math.max(0.0f, Math.min(((int) paint.measureText(strA01)) + (((TDM) this).A01 * 2.0f), Float.POSITIVE_INFINITY));
    }
}
