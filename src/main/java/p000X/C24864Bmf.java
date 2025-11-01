package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bmf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24864Bmf extends C1H4 {
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC25993CMn enumC25993CMnValueOf;
        int i;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c479229a.A06.A0C);
        C4A5 c4a5A03 = C1CO.A03();
        C273418w c273418wA00 = C273518x.A00(163941);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
        String strBGD = mobileConfigUnsafeContext.BGD(72902315321131071L);
        C24750yX.A0C(strBGD);
        try {
            enumC25993CMnValueOf = EnumC25993CMn.valueOf(AbstractC93754aD.A0t(strBGD));
        } catch (IllegalArgumentException unused) {
            enumC25993CMnValueOf = EnumC25993CMn.A03;
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22450Alq(enumC25993CMnValueOf, 8));
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(72339365367514236L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(72339365367579773L);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C59945U1j.A00);
        C2JI.A00(c479229a, new L8D(22, c273418wA00, c1075453gA00, enumC25993CMnValueOf), AbstractC22352AkD.A1a());
        C42049Jua c42049Jua = enumC25993CMnValueOf != EnumC25993CMn.A03 ? new C42049Jua(1, c2jgA00, enumC25993CMnValueOf, c1075453gA00) : null;
        String strA08 = AbstractC480029j.A08(c479229a, 2132026706);
        if (zAc4) {
            int iOrdinal = ((EnumC25993CMn) c2jgA00.A00()).ordinal();
            if (iOrdinal == 0) {
                i = C01903.mai_28dp_action_chip_spin_flip_lottie;
            } else if (iOrdinal == 1) {
                i = C01903.mai_28dp_action_chip_spin_twist_lottie;
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                i = C01903.mai_28dp_ambient_spin_lottie;
            }
            Integer numValueOf = Integer.valueOf(i);
            C29Y c29y = C29X.A02;
            long jA05 = AbstractC22357AkI.A05();
            return new C5LK(c42049Jua, null, AbstractC165637oT.A0U(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA05), 0, jA05), strA08, 0), numValueOf, null, "meta_ai_action_chip", c2jgA00.A00().toString(), 1.0f, -1, true);
        }
        if (!zAc42) {
            return null;
        }
        EnumC25993CMn enumC25993CMn = (EnumC25993CMn) c2jgA00.A00();
        AbstractC93764aE.A0j(1, fbUserSessionA0G, enumC25993CMnValueOf, enumC25993CMn);
        C24453Bg2 c24453Bg2 = new C24453Bg2();
        c24453Bg2.A01 = fbUserSessionA0G;
        c24453Bg2.A03 = enumC25993CMnValueOf;
        c24453Bg2.A02 = enumC25993CMn;
        c24453Bg2.A00 = c42049Jua;
        c24453Bg2.A04 = strA08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24453Bg2;
    }
}
