package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.SjW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57244SjW {
    public long A00;
    public EnumC56735STs A01;

    public final long A00(C57329SlT c57329SlT, float f) {
        float fAbs;
        long jA0H;
        int iFloatToRawIntBits;
        long jA02 = C58570TUn.A02(this.A00, C58570TUn.A01(c57329SlT.A04, c57329SlT.A05));
        this.A00 = jA02;
        EnumC56735STs enumC56735STs = this.A01;
        if (enumC56735STs == null) {
            fAbs = (float) AbstractC56224RyX.A00(AbstractC36440HSv.A00(jA02), AbstractC56224RyX.A03(jA02));
        } else {
            fAbs = Math.abs(Float.intBitsToFloat((int) (enumC56735STs == EnumC56735STs.A02 ? jA02 >> 32 : jA02 & KeyPairVersion.UINT32MAX)));
        }
        if (fAbs < f) {
            return 9205357640488583168L;
        }
        if (enumC56735STs == null) {
            float fA00 = (float) AbstractC56224RyX.A00(AbstractC36440HSv.A00(jA02), AbstractC56224RyX.A03(jA02));
            return C58570TUn.A01(jA02, C58570TUn.A00(f, AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(jA02) / fA00, AbstractC56224RyX.A04(jA02, KeyPairVersion.UINT32MAX) / fA00)));
        }
        EnumC56735STs enumC56735STs2 = EnumC56735STs.A02;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (enumC56735STs == enumC56735STs2 ? jA02 >> 32 : jA02 & KeyPairVersion.UINT32MAX));
        float fSignum = fIntBitsToFloat - (Math.signum(fIntBitsToFloat) * f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (enumC56735STs == enumC56735STs2 ? jA02 & KeyPairVersion.UINT32MAX : jA02 >> 32));
        if (enumC56735STs == enumC56735STs2) {
            jA0H = AbstractC56224RyX.A0H(fSignum);
            iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat2);
        } else {
            jA0H = AbstractC56224RyX.A0H(fIntBitsToFloat2);
            iFloatToRawIntBits = Float.floatToRawIntBits(fSignum);
        }
        return (jA0H << 32) | (KeyPairVersion.UINT32MAX & iFloatToRawIntBits);
    }
}
