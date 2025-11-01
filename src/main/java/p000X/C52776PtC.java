package p000X;

import android.graphics.Paint;
import redex.C$StoreFenceHelper;

/* renamed from: X.PtC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52776PtC {
    public R1V A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public void A00() {
        if (this.A01) {
            R1V r1v = this.A00;
            if (r1v.A0X && r1v.A0K != null) {
                if (r1v.A0J == null) {
                    C51618OwO c51618OwO = new C51618OwO(r1v);
                    c51618OwO.A0A = new Paint(1);
                    c51618OwO.A0B = AbstractC36435HSq.A0a();
                    float f = ((AbstractC53782Qb4) c51618OwO).A05;
                    c51618OwO.A06 = 12.0f * f;
                    float f2 = f * 37.0f;
                    c51618OwO.A03 = f2;
                    c51618OwO.A00 = 0.5f * f;
                    c51618OwO.A09 = f * 2.0f;
                    c51618OwO.A05 = 5.0f * f;
                    c51618OwO.A07 = 8.0f * f;
                    c51618OwO.A08 = f * 3.0f;
                    ((AbstractC53782Qb4) c51618OwO).A03 = 5;
                    ((AbstractC53782Qb4) c51618OwO).A02 = 3.0f;
                    c51618OwO.A01 = ((f * 48.0f) - f2) / 2.0f;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r1v.A0J = c51618OwO;
                    r1v.A08(c51618OwO);
                    return;
                }
                return;
            }
        }
        R1V r1v2 = this.A00;
        C51618OwO c51618OwO2 = r1v2.A0J;
        if (c51618OwO2 != null) {
            r1v2.A0V.remove(c51618OwO2);
            r1v2.A0E.invalidate();
            r1v2.A0J = null;
        }
    }
}
