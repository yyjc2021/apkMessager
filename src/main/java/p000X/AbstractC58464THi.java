package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.THi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58464THi {
    public static final TNO A00(InterfaceC60153UAx interfaceC60153UAx) {
        InterfaceC60153UAx interfaceC60153UAxA01 = A01(interfaceC60153UAx);
        long jBEH = interfaceC60153UAxA01.BEH();
        float f = (int) (jBEH >> 32);
        float f2 = (int) (jBEH & KeyPairVersion.UINT32MAX);
        TNO tnoBeX = interfaceC60153UAxA01.BeX(interfaceC60153UAx, true);
        float f3 = tnoBeX.A01;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > f) {
            f3 = f;
        }
        float f4 = tnoBeX.A03;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > f2) {
            f4 = f2;
        }
        float f5 = tnoBeX.A02;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 <= f) {
            f = f5;
        }
        float f6 = tnoBeX.A00;
        float f7 = f6 >= 0.0f ? f6 : 0.0f;
        if (f7 <= f2) {
            f2 = f7;
        }
        if (f3 == f || f4 == f2) {
            return TNO.A04;
        }
        long jA0H = AbstractC56224RyX.A0H(f3) << 32;
        long jA0H2 = AbstractC56224RyX.A0H(f4) & KeyPairVersion.UINT32MAX;
        long jBeh = interfaceC60153UAxA01.Beh(jA0H | jA0H2);
        long jA0H3 = AbstractC56224RyX.A0H(f) << 32;
        long jBeh2 = interfaceC60153UAxA01.Beh(jA0H2 | jA0H3);
        long jA0H4 = AbstractC56224RyX.A0H(f2) & KeyPairVersion.UINT32MAX;
        long jBeh3 = interfaceC60153UAxA01.Beh(jA0H3 | jA0H4);
        long jBeh4 = interfaceC60153UAxA01.Beh(jA0H4 | jA0H);
        float fA01 = AbstractC36439HSu.A01(jBeh);
        float fA012 = AbstractC36439HSu.A01(jBeh2);
        float fA013 = AbstractC36439HSu.A01(jBeh4);
        float fA014 = AbstractC36439HSu.A01(jBeh3);
        float fMin = Math.min(fA01, Math.min(fA012, Math.min(fA013, fA014)));
        float fMax = Math.max(fA01, Math.max(fA012, Math.max(fA013, fA014)));
        float fA04 = AbstractC56224RyX.A04(jBeh, KeyPairVersion.UINT32MAX);
        float fA042 = AbstractC56224RyX.A04(jBeh2, KeyPairVersion.UINT32MAX);
        float fA043 = AbstractC56224RyX.A04(jBeh4, KeyPairVersion.UINT32MAX);
        float fA044 = AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, jBeh3);
        return new TNO(fMin, Math.min(fA04, Math.min(fA042, Math.min(fA043, fA044))), fMax, Math.max(fA04, Math.max(fA042, Math.max(fA043, fA044))));
    }

    public static final InterfaceC60153UAx A01(InterfaceC60153UAx interfaceC60153UAx) {
        InterfaceC60153UAx interfaceC60153UAx2;
        S7C s7c;
        InterfaceC60153UAx interfaceC60153UAxB4U = interfaceC60153UAx.B4U();
        while (true) {
            interfaceC60153UAx2 = interfaceC60153UAx;
            interfaceC60153UAx = interfaceC60153UAxB4U;
            if (interfaceC60153UAxB4U == null) {
                break;
            }
            interfaceC60153UAxB4U = interfaceC60153UAxB4U.B4U();
        }
        if ((interfaceC60153UAx2 instanceof S7C) && (s7c = (S7C) interfaceC60153UAx2) != null) {
            S7C s7c2 = s7c.A08;
            while (true) {
                interfaceC60153UAx2 = s7c;
                s7c = s7c2;
                if (s7c2 == null) {
                    break;
                }
                s7c2 = s7c2.A08;
            }
        }
        return interfaceC60153UAx2;
    }
}
