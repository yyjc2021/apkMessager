package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BsV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25218BsV extends C1H4 {
    public static final long A07 = AbstractC165617oR.A06();
    public static final long A08 = AbstractC165627oS.A0B();
    public FbUserSession A00;
    public C176248Ks A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    private final C79043ls A05(InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme) {
        return new C79043ls(EnumC34141dR.A16, C2JK.SIZE_32, AbstractC165607oQ.A0b(new C22538AnI(6, interfaceC881248q, this)), null, null, C29V.A09, null, EnumC45781zm.A0J, EnumC79033lr.A04, null, migColorScheme, "", true);
    }

    private final C79043ls A06(InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme) {
        if (!this.A05) {
            return null;
        }
        EnumC34141dR enumC34141dR = EnumC34141dR.A2S;
        C2JK c2jk = C2JK.SIZE_32;
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132021000);
        return new C79043ls(enumC34141dR, c2jk, AbstractC165607oQ.A0b(new C22538AnI(7, interfaceC881248q, this)), null, null, C29V.A09, null, EnumC45781zm.A0J, EnumC79033lr.A04, null, migColorScheme, strA08, true);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s6, 66204);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67894);
        if (this.A03 && this.A06) {
            MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0Q);
            c29931LmA0L.get();
            C29Y c29y = C29X.A02;
            long j = A08;
            C29X c29xA00 = C61672qw.A00(C61682qx.A00(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, j), 0, j), C0RG.A00, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190002)), C0RG.A01, 1.0f, 1);
            boolean z = this.A04;
            C29X c29xA01 = C61692qy.A01(C61692qy.A01(AbstractC120875mq.A00(c29xA00, z ? 0.0f : 1.0f), C0RG.A0F, Boolean.valueOf(!z), 2), C0RG.A04, new C22819AsD(this, 33), 2);
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V2.A00(A05(c2h4A0V2, migColorSchemeA0j));
            AbstractC165627oS.A1G(A06(c2h4A0V2, migColorSchemeA0j), c41681s62, c2h4A0V2, c2h4A0V);
            return C2H5.A0N(c41681s6, c2h4A0V, c29xA01, enumC49622Gn);
        }
        MigColorScheme migColorSchemeA0j2 = AbstractC22354AkF.A0j(c271918dA0Q);
        c29931LmA0L.get();
        C29Y c29y2 = C29X.A02;
        C29X c29xA002 = C61672qw.A00(AbstractC22361AkM.A0Q(C0RG.A06, 0, A07), C0RG.A01, 1.0f, 1);
        boolean z2 = this.A04;
        C29X c29xA012 = C61692qy.A01(C61692qy.A01(AbstractC120875mq.A00(c29xA002, z2 ? 0.0f : 1.0f), C0RG.A0F, Boolean.valueOf(!z2), 2), C0RG.A04, new C22819AsD(this, 32), 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V4.A00, migColorSchemeA0j2, 0);
        String str = this.A02;
        if (str == null) {
            str = "";
        }
        AbstractC22358AkJ.A1S(c2heA0n, str);
        AbstractC165627oS.A1G(c2heA0n.A2N(), c41681s63, c2h4A0V4, c2h4A0V3);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V5.A00(A06(c2h4A0V5, migColorSchemeA0j2));
        AbstractC22359AkK.A1H(A05(c2h4A0V5, migColorSchemeA0j2), c41681s63, c2h4A0V5, c2h4A0V3);
        return C2H5.A0X(c41681s6, c2h4A0V3, c29xA012);
    }
}
