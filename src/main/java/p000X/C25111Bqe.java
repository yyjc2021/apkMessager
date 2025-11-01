package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bqe */
/* loaded from: classes6.dex */
public final class C25111Bqe extends C1H4 {
    public final Function0 A00;
    public final Function0 A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final FbUserSession A05;
    public final MigColorScheme A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;

    public C25111Bqe(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, String str2, String str3, Function0 function0, Function0 function02, boolean z) {
        C18Q.A0W(fbUserSession, str, str2);
        this.A05 = fbUserSession;
        this.A09 = str;
        this.A07 = str2;
        this.A00 = function0;
        this.A01 = function02;
        this.A08 = str3;
        this.A06 = migColorScheme;
        this.A0A = z;
        this.A02 = 48;
        this.A04 = 6;
        this.A03 = 16;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0u, zA1b ? 1 : 0, AbstractC22352AkD.A05(this.A02));
        long jA05 = AbstractC22352AkD.A05(this.A04);
        long jA052 = AbstractC22352AkD.A05(this.A03);
        C29X c29xA002 = C61682qx.A00(AbstractC165637oT.A0P(AbstractC22362AkN.A0W(c29xA00, AbstractC165607oQ.A0r(zA1b ? 1 : 0, jA052), zA1b ? 1 : 0, jA05), C0RG.A00, zA1b ? 1 : 0), C0RG.A0G, zA1b ? 1 : 0, jA052);
        C41681s6 c41681s6 = c479229a.A06;
        C79063lu c79063luA05 = C79053lt.A05(c41681s6);
        c79063luA05.A2R(this.A05);
        c79063luA05.A2S(EnumC34141dR.A1t);
        c79063luA05.A2L(this.A08);
        c79063luA05.A2Q();
        MigColorScheme migColorScheme = this.A06;
        c79063luA05.A2Y(migColorScheme);
        c79063luA05.A2X(EnumC79033lr.A04);
        AbstractC22356AkH.A1L(c79063luA05, new C22399Akz(this, 17));
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA003 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V3.A00, migColorScheme, zA1b ? 1 : 0);
        c2heA0n.A2Z();
        c2heA0n.A2V();
        c2heA0n.A2S();
        c2heA0n.A1o(c28u);
        c2heA0n.A2q(this.A09);
        AbstractC93744aC.A1H(c2h4A0V3, c2heA0n);
        AbstractC22353AkE.A1L(c2h4A0V3, c79063luA05);
        AbstractC165627oS.A1I(C2H5.A0V(c41681s63, c2h4A0V3), c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        if (this.A0A) {
            C29X c29xA0U = AbstractC22360AkL.A0U(null, C0RG.A0C, 1);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A0V4.A00);
            c22934Au6A05.A2R(migColorScheme);
            c22934Au6A05.A2T(this.A07);
            AbstractC165627oS.A1I(C22934Au6.A06(c22934Au6A05, this, 2), c41681s62, c2h4A0V4, c2h4A0V, c29xA0U);
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA002);
    }
}
