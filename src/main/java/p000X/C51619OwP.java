package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.location.Location;

/* renamed from: X.OwP */
/* loaded from: classes10.dex */
public final class C51619OwP extends AbstractC53782Qb4 implements InterfaceC55620Rlh {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public Paint A07;
    public Path A08;
    public C53550QNp A09;
    public C54018QmA A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public boolean A0E;

    @Override // p000X.AbstractC53782Qb4
    public void A08(Canvas canvas) {
        Location location = super.A08.A0L.A01;
        if (location != null) {
            float fA01 = AbstractC50864Ofz.A01(this.A00, location.getAccuracy(), this.A01);
            Paint paint = this.A07;
            paint.setColor(-12888163);
            paint.setAlpha((int) ((1.0f - this.A0C) * 255.0f));
            C53938QjL c53938QjL = super.A0B;
            c53938QjL.A06(this.A09);
            double dA01 = C53938QjL.A01(location.getLongitude());
            double dA00 = C53938QjL.A00(location.getLatitude());
            float[] fArr = super.A0C;
            c53938QjL.A07(fArr, dA01 + ((int) Math.ceil(r7.A01 - dA01)), dA00);
            float f = fArr[0];
            float f2 = fArr[1];
            canvas.drawCircle(f, f2, fA01 * this.A0C, paint);
            paint.setColor(-3355444);
            float f3 = this.A05;
            canvas.drawCircle(f, f2, f3, paint);
            paint.setColor(-1);
            canvas.drawCircle(f, f2, this.A06, paint);
            paint.setColor(-12888163);
            paint.setAlpha((int) (this.A0B * 255.0f));
            canvas.drawCircle(f, f2, this.A0B * this.A04, paint);
            if (location.hasBearing()) {
                canvas.save();
                float f4 = c53938QjL.A00.A0E.A0B;
                if (f4 < 0.0f) {
                    f4 += 360.0f;
                }
                canvas.rotate(f4 + location.getBearing(), f, f2);
                float f5 = this.A03;
                float f6 = f5 / 2.0f;
                float f7 = f - f6;
                float f8 = f2 - f3;
                Path path = this.A08;
                path.reset();
                path.moveTo(f7, f8);
                float f9 = this.A02;
                path.lineTo(f6 + f7, f8 - f9);
                path.lineTo(f5 + f7, f8);
                path.lineTo((f5 * 0.5f) + f7, f8 - (f9 * 0.25f));
                AbstractC36440HSv.A0o(canvas, paint, path, f7, f8);
                canvas.restore();
            }
        }
    }

    @Override // p000X.InterfaceC55620Rlh
    public void BpD(C54018QmA c54018QmA) {
        float f = c54018QmA.A00;
        this.A0C = f;
        if (f < this.A0D) {
            this.A0E = !this.A0E;
        }
        this.A0B = 1.0f - (this.A0E ? (1.0f - f) * 0.25f : 0.25f * f);
        this.A0D = f;
        A03();
    }
}
