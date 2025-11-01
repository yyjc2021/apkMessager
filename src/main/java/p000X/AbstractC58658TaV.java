package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import redex.C$StoreFenceHelper;

/* renamed from: X.TaV */
/* loaded from: classes11.dex */
public abstract class AbstractC58658TaV implements InterfaceC60085U7f {
    public U7S A00;
    public U7S A01;
    public U7S A02;
    public U7S A03;

    @Override // p000X.InterfaceC60085U7f
    public final AbstractC57225SjC ALI(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, long j) {
        float fDFB = this.A03.DFB(interfaceC60178UCi, j);
        float fDFB2 = this.A02.DFB(interfaceC60178UCi, j);
        float fDFB3 = this.A00.DFB(interfaceC60178UCi, j);
        float fDFB4 = this.A01.DFB(interfaceC60178UCi, j);
        float fMin = Math.min(AbstractC56224RyX.A04(j >> 32, 2147483647L), AbstractC56224RyX.A04(j, 2147483647L));
        float f = fDFB + fDFB4;
        if (f > fMin) {
            float f2 = fMin / f;
            fDFB *= f2;
            fDFB4 *= f2;
        }
        float f3 = fDFB2 + fDFB3;
        if (f3 > fMin) {
            float f4 = fMin / f3;
            fDFB2 *= f4;
            fDFB3 *= f4;
        }
        if (fDFB < 0.0f || fDFB2 < 0.0f || fDFB3 < 0.0f || fDFB4 < 0.0f) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Corner size in Px can't be negative(topStart = ");
            sbA0k.append(fDFB);
            sbA0k.append(", topEnd = ");
            sbA0k.append(fDFB2);
            sbA0k.append(", bottomEnd = ");
            sbA0k.append(fDFB3);
            sbA0k.append(", bottomStart = ");
            sbA0k.append(fDFB4);
            throw AnonymousClass001.A0M(")!", sbA0k);
        }
        if (fDFB + fDFB2 + fDFB3 + fDFB4 == 0.0f) {
            TNO tnoA00 = AbstractC57389SmT.A00(0L, j);
            S6R s6r = new S6R();
            s6r.A00 = tnoA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return s6r;
        }
        TNO tnoA002 = AbstractC57389SmT.A00(0L, j);
        EnumC56738STv enumC56738STv2 = EnumC56738STv.A02;
        float f5 = fDFB2;
        if (enumC56738STv == enumC56738STv2) {
            f5 = fDFB;
        }
        long jA0H = AbstractC56224RyX.A0H(f5);
        long j2 = (jA0H << 32) | (jA0H & KeyPairVersion.UINT32MAX);
        if (enumC56738STv == enumC56738STv2) {
            fDFB = fDFB2;
        }
        long jA0H2 = AbstractC56224RyX.A0H(fDFB);
        long j3 = (jA0H2 & KeyPairVersion.UINT32MAX) | (jA0H2 << 32);
        float f6 = fDFB4;
        if (enumC56738STv == enumC56738STv2) {
            f6 = fDFB3;
        }
        long jA0H3 = AbstractC56224RyX.A0H(f6);
        long j4 = (jA0H3 << 32) | (jA0H3 & KeyPairVersion.UINT32MAX);
        if (enumC56738STv == enumC56738STv2) {
            fDFB3 = fDFB4;
        }
        long jA0H4 = AbstractC56224RyX.A0H(fDFB3);
        long j5 = (KeyPairVersion.UINT32MAX & jA0H4) | (jA0H4 << 32);
        float f7 = tnoA002.A01;
        float f8 = tnoA002.A03;
        float f9 = tnoA002.A02;
        float f10 = tnoA002.A00;
        TN6 tn6 = new TN6();
        tn6.A01 = f7;
        tn6.A03 = f8;
        tn6.A02 = f9;
        tn6.A00 = f10;
        tn6.A06 = j2;
        tn6.A07 = j3;
        tn6.A05 = j4;
        tn6.A04 = j5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new S6S(tn6);
    }
}
