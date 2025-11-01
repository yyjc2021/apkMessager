package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class I20 extends CWD {
    public float A00;
    public float A01;
    public float A02;
    public Boolean A03;

    @Override // p000X.CWD
    public void A00(Canvas canvas, Paint paint) {
        C24750yX.A0G(paint, 1);
        Boolean bool = this.A03;
        if (bool == null) {
            canvas.drawCircle(this.A00, this.A01, this.A02, paint);
            return;
        }
        boolean zIsAntiAlias = paint.isAntiAlias();
        paint.setAntiAlias(bool.booleanValue());
        canvas.drawCircle(this.A00, this.A01, this.A02, paint);
        paint.setAntiAlias(zIsAntiAlias);
    }
}
