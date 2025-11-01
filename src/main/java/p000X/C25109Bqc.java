package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqc */
/* loaded from: classes6.dex */
public final class C25109Bqc extends C1H4 {
    public int A00;
    public C0PO A01;
    public MigColorScheme A02;
    public C41668JlR A03;
    public InterfaceC30143EAd A04;
    public String A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public static final long A0B = AbstractC165627oS.A0F();
    public static final long A0A = AbstractC165627oS.A0B();

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long jA04;
        long j;
        long j2;
        long j3;
        C25257BtD c25257BtD;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC93754aD.A0S(num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA0S, num2, 100.0f, 0), num, AbstractC165607oQ.A0f(this.A02.Abf()), 2);
        if (this.A01 != null) {
            jA04 = r1.A03 | 9221401712017801216L;
            j = r1.A00 | 9221401712017801216L;
            j2 = r1.A01 | 9221401712017801216L;
            j3 = 9221401712017801216L | r1.A02;
        } else {
            jA04 = AbstractC165617oR.A04();
            j = jA04;
            j2 = jA04;
            j3 = jA04;
        }
        C26T c26tA0I = null;
        C26T c26tA0B = null;
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA01, AbstractC165607oQ.A0s(C0RG.A1G, 0, j2), 0, jA04), AbstractC165607oQ.A0s(C0RG.A02, 0, j3), 0, j);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!this.A07) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            if (AbstractC22358AkJ.A04(c41681s62.A0C) != 2) {
                C28u c28u = C28u.FLEX_END;
                C29X c29xA0L = AbstractC165637oT.A0L(AbstractC22362AkN.A0L(AbstractC22361AkM.A0M(C61672qw.A00(null, num2, 0.0f, 1), AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1), num, 100.0f, 0), 0.0d, 0), AbstractC165607oQ.A0r(0, A0A), 0, A0B);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSessionA0G, c2h4A0V2.A00);
                c79063luA0f.A2Y(this.A02);
                c79063luA0f.A2V(EnumC45781zm.A04);
                AbstractC22353AkE.A1P(c79063luA0f, c2h4A0V2, 2132020113);
                c79063luA0f.A2S(EnumC34141dR.A16);
                c79063luA0f.A2M(true);
                AbstractC165607oQ.A1M(c79063luA0f);
                AbstractC22356AkH.A1L(c79063luA0f, new C187128rE(46, this, fbUserSessionA0G));
                c79063luA0f.A2E(true);
                c79063luA0f.A2Q();
                c79063luA0f.A2W(EnumC84673wg.A0B);
                AbstractC22353AkE.A1L(c2h4A0V2, c79063luA0f);
                c26tA0I = C2H5.A0I(c41681s62, c2h4A0V2, c29xA0L, c28u);
            }
        }
        c2h4A0V.A00(c26tA0I);
        if (this.A08) {
            c25257BtD = null;
        } else {
            String str = this.A05;
            C41668JlR c41668JlR = this.A03;
            MigColorScheme migColorScheme = this.A02;
            boolean z = this.A09;
            int i = this.A00;
            C29X c29xA0P = AbstractC22363AkO.A0P(null, num2, 1.0f);
            long jA042 = AbstractC165617oR.A04();
            C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(c29xA0P, C0RG.A0I, 0, jA042), AbstractC165607oQ.A0s(C0RG.A08, 0, jA042), num, 100.0f, 0);
            InterfaceC30143EAd interfaceC30143EAd = this.A04;
            AbstractC22360AkL.A0x(1, 2, str, c41668JlR, migColorScheme);
            C24750yX.A0G(interfaceC30143EAd, 6);
            c25257BtD = new C25257BtD();
            c25257BtD.A05 = str;
            c25257BtD.A03 = c41668JlR;
            c25257BtD.A02 = migColorScheme;
            c25257BtD.A06 = z;
            c25257BtD.A00 = i;
            c25257BtD.A04 = interfaceC30143EAd;
            c25257BtD.A01 = c29xA0M;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c2h4A0V.A00(c25257BtD);
        if (this.A08) {
            C29X c29xA0M2 = AbstractC22361AkM.A0M(AbstractC22362AkN.A0L(AbstractC22363AkO.A0P(null, num2, 1.0f), 0.0d, 0), AbstractC165607oQ.A0s(C0RG.A08, 0, AbstractC165627oS.A0B()), num, 100.0f, 0);
            C41681s6 c41681s63 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V3, 0);
            c2heA0p.A2p(this.A02);
            AbstractC165607oQ.A1S(c2heA0p, c2h4A0V3, 2132035676);
            c2heA0p.A2T();
            c2heA0p.A2Z();
            c2heA0p.A2S();
            AbstractC93744aC.A1H(c2h4A0V3, c2heA0p);
            c26tA0B = C2H5.A0B(c41681s63, c2h4A0V3, c29xA0M2);
        }
        return AbstractC165607oQ.A0Y(c26tA0B, c41681s6, c2h4A0V, c29xA0K);
    }
}
