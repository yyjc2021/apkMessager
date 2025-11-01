package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* renamed from: X.OwK, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51614OwK extends AbstractC53782Qb4 {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public Bitmap A09;

    @Override // p000X.AbstractC53782Qb4
    public void A08(Canvas canvas) {
        canvas.save();
        float f = super.A08.A0F.A00.A0E.A0B;
        if (f < 0.0f) {
            f += 360.0f;
        }
        canvas.rotate(f, this.A01, this.A02);
        Bitmap bitmap = this.A09;
        float f2 = this.A01;
        float f3 = this.A03;
        canvas.drawBitmap(bitmap, f2 - f3, this.A02 - f3, (Paint) null);
        canvas.restore();
    }
}
