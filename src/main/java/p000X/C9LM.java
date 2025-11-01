package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9LM */
/* loaded from: classes5.dex */
public final class C9LM extends C1H4 {
    public C1GB A00;
    public C29X A01;
    public InterfaceC187048r6 A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C27791Ba.A00(AbstractC480329m.A00(c479229a), 67528);
        C179528cC c179528cC = (C179528cC) AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 68319);
        Integer num = C0RG.A0C;
        EnumC179518cB enumC179518cBA00 = AbstractC179508cA.A00(C8ZE.A01(num), C8ZE.A00(num));
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(AbstractC480329m.A00(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C65w c65wA05 = C1289865v.A05(c41681s6);
        c65wA05.A2Q(fbUserSessionA0M);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
        C29Y c29y = C29X.A02;
        C96O c96oA00 = null;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0u, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190015)), C0RG.A0Y, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190015));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A00);
        c65wA05.A2R(C2H5.A0O(c41681s6, c2h4A0V, c29xA00, enumC49622Gn));
        C1289865v c1289865v = c65wA05.A01;
        c1289865v.A05 = null;
        if (this.A04) {
            C96J c96j = (C96J) C273418w.A0D(c273418wA00);
            boolean z = this.A03;
            EnumC179498c9 enumC179498c9 = EnumC179498c9.A03;
            C24750yX.A0G(enumC179518cBA00, 1);
            c96oA00 = c96j.A00(enumC179518cBA00, enumC179498c9, z, true, true, true, true);
        }
        c1289865v.A06 = c96oA00;
        boolean z2 = this.A03;
        EnumC179498c9 enumC179498c92 = EnumC179498c9.A03;
        C24750yX.A0G(enumC179518cBA00, 1);
        c1289865v.A05 = c179528cC.A00(enumC179518cBA00, enumC179498c92, z2, true, true, true, true);
        c65wA05.A2P(this.A02.BJE());
        AbstractC49322Fi.A00(c65wA05, this.A01);
        return c65wA05.A2N();
    }
}
