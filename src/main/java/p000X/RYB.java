package p000X;

import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class RYB implements Callable {

    /* renamed from: $t */
    public final int f3224$t;
    public final float A00;
    public final Object A01;

    public RYB(R8H r8h, float f) {
        this.f3224$t = 0;
        this.A01 = r8h;
        this.A00 = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c2  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        int iA06;
        C54040Qmo c54040Qmo;
        float fA05;
        C54040Qmo c54040Qmo2;
        switch (this.f3224$t) {
            case 0:
                R8H r8h = (R8H) this.A01;
                float f = this.A00;
                if (!r8h.isConnected() || !r8h.A0f) {
                    return 0;
                }
                int iA09 = AbstractC50864Ofz.A09(QYE.A0o, r8h.Ae1());
                int iMin = Math.min(Math.max(0, (int) (0.0f + (f * (iA09 - 0.0f)))), iA09);
                r8h.A0D.A00(iMin);
                return Integer.valueOf(iMin);
            case 1:
                R8G r8g = (R8G) this.A01;
                float f2 = this.A00;
                if (r8g.isConnected()) {
                    C52849PuT c52849PuT = r8g.A0V.A06;
                    c52849PuT.A01("Can only check if the prepared on the Optic thread");
                    if (!c52849PuT.A01 || (c54040Qmo = r8g.A0A) == null) {
                        iA06 = 0;
                    } else {
                        if (c54040Qmo.A08 != null) {
                            if (C54040Qmo.A03(c54040Qmo, C54040Qmo.A00(0.0f + (f2 * ((r1 - r2) - 0.0f)), c54040Qmo.A0B ? c54040Qmo.A03 : 0, c54040Qmo.A02, -1.0f, 1.0f), false)) {
                                R8G.A01(r8g);
                            }
                        }
                        iA06 = r8g.A0A.A06();
                    }
                }
                return Integer.valueOf(iA06);
            default:
                R8G r8g2 = (R8G) this.A01;
                float f3 = this.A00;
                if (r8g2.isConnected()) {
                    C52849PuT c52849PuT2 = r8g2.A0V.A06;
                    c52849PuT2.A01("Can only check if the prepared on the Optic thread");
                    if (!c52849PuT2.A01 || (c54040Qmo2 = r8g2.A0A) == null) {
                        fA05 = -1.0f;
                    } else {
                        if (C54040Qmo.A03(c54040Qmo2, f3, false)) {
                            R8G.A01(r8g2);
                        }
                        fA05 = r8g2.A0A.A05();
                    }
                }
                return Float.valueOf(fA05);
        }
    }

    public RYB(R8G r8g, float f, int i) {
        this.f3224$t = i;
        this.A01 = r8g;
        this.A00 = f;
    }
}
