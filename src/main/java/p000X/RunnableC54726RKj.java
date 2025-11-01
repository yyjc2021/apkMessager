package p000X;

import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.View;
import android.widget.OverScroller;

/* renamed from: X.RKj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54726RKj implements Runnable {
    public static final String __redex_internal_original_name = "AutoAnimationsHelper";
    public float A00;
    public float A01;
    public long A02;
    public long A03;
    public Matrix A04;
    public View A05;
    public OverScroller A06;
    public InterfaceC55525Rjq A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public float[] A0E;
    public float A0F;
    public float A0G;

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        int i;
        int i2;
        if (!this.A09) {
            if (!this.A0D) {
                if (this.A0A) {
                    this.A06.forceFinished(true);
                    this.A01 = 0.0f;
                } else if (this.A0B) {
                    this.A06.forceFinished(true);
                    this.A00 = 0.0f;
                }
                this.A0B = false;
                this.A0A = false;
                this.A0D = true;
            }
            if (this.A06.computeScrollOffset()) {
                float[] fArr = this.A0E;
                fArr[0] = r2.getCurrX();
                fArr[1] = r2.getCurrY();
                Matrix matrix = this.A04;
                if (matrix != null) {
                    matrix.mapPoints(fArr);
                }
                float f = fArr[0];
                float f2 = fArr[1];
                if (this.A0C) {
                    this.A0C = false;
                    this.A0F = f;
                    this.A0G = f2;
                }
                InterfaceC55525Rjq interfaceC55525Rjq = this.A07;
                float f3 = f - this.A0F;
                float f4 = f2 - this.A0G;
                AbstractC51389OsH abstractC51389OsH = (AbstractC51389OsH) interfaceC55525Rjq;
                double d = abstractC51389OsH.A02;
                long j = abstractC51389OsH.A0K;
                float f5 = j;
                abstractC51389OsH.A02 = AbstractC51389OsH.A00(d - (f3 / f5));
                abstractC51389OsH.A03 = abstractC51389OsH.A0B(j, abstractC51389OsH.A03 - (f4 / f5));
                this.A0F = f;
                this.A0G = f2;
                z = true;
            } else {
                z = false;
            }
            double d2 = this.A01;
            if (d2 < -0.01d || d2 > 0.01d) {
                long j2 = this.A03;
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (j2 == 0) {
                    this.A03 = jUptimeMillis;
                    i = 1;
                } else {
                    i = ((int) (jUptimeMillis - j2)) / 10;
                    this.A03 = j2 + (i * 10);
                }
                float fPow = (float) (d2 * Math.pow(0.9150000214576721d, i));
                this.A01 = fPow;
                AbstractC51389OsH abstractC51389OsH2 = (AbstractC51389OsH) this.A07;
                if (AbstractC51389OsH.A0A(abstractC51389OsH2, fPow + 1.0f, abstractC51389OsH2.A08, abstractC51389OsH2.A09)) {
                    z = true;
                } else {
                    this.A01 = 0.0f;
                }
            }
            double d3 = this.A00;
            if (d3 < -0.01d || d3 > 0.01d) {
                long j3 = this.A02;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                if (j3 == 0) {
                    this.A02 = jUptimeMillis2;
                    i2 = 1;
                } else {
                    i2 = ((int) (jUptimeMillis2 - j3)) / 10;
                    this.A02 = j3 + (i2 * 10);
                }
                float fPow2 = (float) (d3 * Math.pow(0.8500000238418579d, i2));
                this.A00 = fPow2;
                AbstractC51389OsH abstractC51389OsH3 = (AbstractC51389OsH) this.A07;
                abstractC51389OsH3.A0D(abstractC51389OsH3.A0B + fPow2, abstractC51389OsH3.A08, abstractC51389OsH3.A09);
            } else if (!z) {
                this.A0D = false;
                this.A08 = false;
            }
            this.A05.invalidate();
            this.A05.postOnAnimation(this);
            return;
        }
        AbstractC51389OsH abstractC51389OsH4 = (AbstractC51389OsH) this.A07;
        abstractC51389OsH4.A0T.A04();
        AbstractC51389OsH.A07(abstractC51389OsH4);
    }
}
