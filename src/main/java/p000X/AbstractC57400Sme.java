package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Sme */
/* loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC57400Sme {
    public static /* synthetic */ void A00(AbstractC57097Sdo abstractC57097Sdo, InterfaceC60177UCh interfaceC60177UCh, float f, int i, long j, long j2) {
        AbstractC57097Sdo abstractC57097Sdo2 = abstractC57097Sdo;
        float f2 = f;
        long jA0S = j2;
        if ((i & 4) != 0) {
            long jBEG = interfaceC60177UCh.BEG();
            jA0S = AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(jBEG) - AbstractC36439HSu.A01(0L), AbstractC56224RyX.A04(jBEG, KeyPairVersion.UINT32MAX) - Float.intBitsToFloat(0));
        }
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        C56430S6d c56430S6d = C56430S6d.A00;
        if ((i & 32) != 0) {
            abstractC57097Sdo2 = null;
        }
        interfaceC60177UCh.APo(abstractC57097Sdo2, c56430S6d, f2, j, 0L, jA0S);
    }
}
