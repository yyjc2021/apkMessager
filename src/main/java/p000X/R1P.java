package p000X;

import android.graphics.PointF;
import java.io.EOFException;

/* loaded from: classes10.dex */
public final class R1P implements InterfaceC161937hv {
    public static final R1P A00 = new R1P();
    public static final C111905Mh A01 = C111905Mh.A01("t", "f", MDp.__redex_internal_original_name, "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // p000X.InterfaceC161937hv
    public /* bridge */ /* synthetic */ Object CgR(C7BF c7bf, float f) throws NumberFormatException, EOFException {
        Integer num = C0RG.A0C;
        c7bf.A0J();
        String strA0G = null;
        Integer num2 = num;
        String strA0G2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fA0B = 0.0f;
        int iA0C = 0;
        float fA0B2 = 0.0f;
        float fA0B3 = 0.0f;
        int iA01 = 0;
        int iA012 = 0;
        float fA0B4 = 0.0f;
        boolean zA0R = true;
        while (c7bf.A0Q()) {
            switch (c7bf.A0D(A01)) {
                case 0:
                    strA0G = c7bf.A0G();
                    continue;
                case 1:
                    strA0G2 = c7bf.A0G();
                    continue;
                case 2:
                    fA0B = (float) c7bf.A0B();
                    continue;
                case 3:
                    int iA0C2 = c7bf.A0C();
                    if (iA0C2 > 2 || iA0C2 < 0) {
                        num2 = num;
                        continue;
                    } else {
                        num2 = C0RG.A00(3)[iA0C2];
                    }
                    break;
                case 4:
                    iA0C = c7bf.A0C();
                    continue;
                case 5:
                    fA0B2 = (float) c7bf.A0B();
                    continue;
                case 6:
                    fA0B3 = (float) c7bf.A0B();
                    continue;
                case 7:
                    iA01 = AbstractC112055Mw.A01(c7bf);
                    continue;
                case 8:
                    iA012 = AbstractC112055Mw.A01(c7bf);
                    continue;
                case 9:
                    fA0B4 = (float) c7bf.A0B();
                    continue;
                case 10:
                    zA0R = c7bf.A0R();
                    continue;
                case 11:
                    c7bf.A0I();
                    pointF = new PointF(((float) c7bf.A0B()) * f, ((float) c7bf.A0B()) * f);
                    break;
                case 12:
                    c7bf.A0I();
                    pointF2 = new PointF(((float) c7bf.A0B()) * f, ((float) c7bf.A0B()) * f);
                    break;
                default:
                    c7bf.A0M();
                    c7bf.A0N();
                    continue;
            }
            c7bf.A0K();
        }
        c7bf.A0L();
        C53565QOh c53565QOh = new C53565QOh();
        c53565QOh.A0B = strA0G;
        c53565QOh.A0A = strA0G2;
        c53565QOh.A02 = fA0B;
        c53565QOh.A09 = num2;
        c53565QOh.A06 = iA0C;
        c53565QOh.A01 = fA0B2;
        c53565QOh.A00 = fA0B3;
        c53565QOh.A04 = iA01;
        c53565QOh.A05 = iA012;
        c53565QOh.A03 = fA0B4;
        c53565QOh.A0C = zA0R;
        c53565QOh.A07 = pointF;
        c53565QOh.A08 = pointF2;
        return c53565QOh;
    }
}
