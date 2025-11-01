package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24794BlX extends C1H4 {
    public FbUserSession A00;
    public BTM A01;
    public BTM A02;
    public C41681s6 A03;
    public EAX A04;
    public C1083956z A05;
    public MigColorScheme A06;
    public UserKey A07;
    public String A08;
    public InterfaceC60216UDy A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        long jA09 = AbstractC22357AkI.A09();
        Integer num2 = C0RG.A0u;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, zA1b ? 1 : 0, jA09);
        long jA05 = AbstractC22357AkI.A05();
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA00, AbstractC165607oQ.A0r(zA1b ? 1 : 0, AbstractC22363AkO.A03()), zA1b ? 1 : 0, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C29X c29xA002 = C61672qw.A00(null, C0RG.A0C, 0.0f, 1);
        Integer num3 = C0RG.A01;
        C29X c29xA0O = AbstractC165637oT.A0O(C61672qw.A00(c29xA002, num3, 100.0f, zA1b ? 1 : 0), num, 90.0d, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(this.A07);
        MigColorScheme migColorScheme = this.A06;
        C53292Zf c53292Zf = AbstractC53282Ze.A0B;
        C24750yX.A0D(c53292Zf);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22597AoG.A00(this, 27));
        ImmutableList immutableListM410of = ImmutableList.m410of();
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        c2h4A0V2.A00(new C33Q(fbUserSession, c49332FjA0b, null, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListA0y, immutableListM410of, zA1b ? 1 : 0, zA1b, zA1b));
        c2h4A0V.A00(C2H5.A0f(c41681s62, c2h4A0V2, c29xA0O));
        C29X c29xA003 = C61672qw.A00(null, num3, 1.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C1083956z c1083956z = this.A05;
        InterfaceC60216UDy interfaceC60216UDy = this.A09;
        String str = this.A08;
        MigColorScheme migColorScheme2 = this.A06;
        C29X c29xA004 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        Integer num4 = C0RG.A02;
        C29X c29xA005 = C61682qx.A00(c29xA004, num4, 1, jA05);
        C28u c28u = C28u.FLEX_START;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C29T c29t = C29T.A0C;
        C29V c29v = C29V.A09;
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C5CR c5crA05 = C5CQ.A05(c41681s64);
        c5crA05.A2P(fbUserSession);
        c5crA05.A2Q(c1083956z);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        int iCsG = migColorScheme2.CsG(c29v);
        c5crA05.A2R(new C5CG(AbstractC22360AkL.A0E(c2h4A0V4, c29t), alignment, AbstractC49822Hj.A03(c29t).textSizeSp, iCsG, 1, true));
        c5crA05.A1o(c28u);
        c2h4A0V4.A00(c5crA05.A2N());
        C29T c29t2 = C29T.A02;
        C1GB c1gbA0J = null;
        if (str != null) {
            C29X c29xA006 = C61682qx.A00(null, num4, 1, jA05);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            if (interfaceC60216UDy != null && !interfaceC60216UDy.isEmpty()) {
                C24750yX.A0G(fbUserSession, 1);
                C24256Bcr c24256Bcr = new C24256Bcr();
                c24256Bcr.A00 = fbUserSession;
                c24256Bcr.A01 = migColorScheme2;
                c24256Bcr.A02 = interfaceC60216UDy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V5.A00(c24256Bcr);
            }
            C5CT c5ctA05 = C5CS.A05(c41681s63);
            c5ctA05.A2P(fbUserSession);
            c5ctA05.A2Q(AnonymousClass570.A00(str));
            int iCsG2 = migColorScheme2.CsG(c29v);
            c5ctA05.A2R(new C5CH(AbstractC22360AkL.A0E(c2h4A0V5, c29t2), AbstractC49822Hj.A03(c29t2).textSizeSp, iCsG2, true, zA1b));
            c1gbA0J = AbstractC165617oR.A0J(c5ctA05.A2N(), c41681s64, c2h4A0V5, c29xA006);
        }
        c2h4A0V4.A00(c1gbA0J);
        c2h4A0V3.A00(C2H5.A09(c41681s63, c2h4A0V4, c29xA005));
        BTM btm = this.A01;
        BTM btm2 = this.A02;
        EAX eax = this.A04;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0M = AbstractC22361AkM.A0M(AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(num4, 1, jA0B), zA1b ? 1 : 0, jA0B), AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, AbstractC22358AkJ.A07()), num, 100.0f, zA1b ? 1 : 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_EVENLY;
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s63);
        if (C24750yX.areEqual(btm.A00, true)) {
            C29X c29xA0T = AbstractC165637oT.A0T(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num3, 100.0f, zA1b ? 1 : 0), num3, 1.0f, 1), C0RG.A08, btm.A02);
            String str2 = btm.A03;
            String str3 = btm.A01;
            c2h4A0V6.A00(new C25096BqP(null, AbstractC165607oQ.A0b(C29974E3p.A00(this, eax, 30)), c29xA0T, EnumC112645Ps.A03, EnumC94054aj.A02, this.A06, str2, str3, true));
        }
        if (C24750yX.areEqual(btm2.A00, true)) {
            C29X c29xA0T2 = AbstractC165637oT.A0T(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num3, 100.0f, zA1b ? 1 : 0), num3, 1.0f, 1), C0RG.A08, btm2.A02);
            String str4 = btm2.A03;
            String str5 = btm2.A01;
            MigColorScheme migColorScheme3 = this.A06;
            c2h4A0V6.A00(new C25097BqQ(null, AbstractC165607oQ.A0b(C29974E3p.A00(this, eax, 31)), c29xA0T2, EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme3, str4, str5, true));
        }
        AbstractC22358AkJ.A1E(C2H5.A0o(c41681s63, c2h4A0V6, c29xA0M, enumC49622Gn), c41681s62, c2h4A0V3, c2h4A0V, c29xA003);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0L);
    }
}
