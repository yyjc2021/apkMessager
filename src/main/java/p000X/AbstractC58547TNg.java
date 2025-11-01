package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.TNg */
/* loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC58547TNg {
    public static float A00(InterfaceC60178UCi interfaceC60178UCi, long j) {
        if (C58567TSv.A01(j) == 4294967296L) {
            return interfaceC60178UCi.DFA(interfaceC60178UCi.DF4(j));
        }
        throw AnonymousClass001.A0P("Only Sp can convert to Px");
    }

    public static int A01(InterfaceC60178UCi interfaceC60178UCi, float f) {
        float fDFA = interfaceC60178UCi.DFA(f);
        if (Float.isInfinite(fDFA)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fDFA);
    }

    public static long A02(InterfaceC60178UCi interfaceC60178UCi, long j) {
        if (j != 9205357640488583168L) {
            return AbstractC56226RyZ.A0T(interfaceC60178UCi.DFA(AbstractC36439HSu.A01(j)), interfaceC60178UCi.DFA(AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX)));
        }
        return 9205357640488583168L;
    }
}
