package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bsk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25233Bsk extends C1H4 {
    public final C273418w A00;
    public final BSX A01;
    public final C23897BQa A02;
    public final EnumC25998CMs A03;
    public final MigColorScheme A04;
    public final Function0 A05;
    public final Function0 A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function0 A09;
    public final Function0 A0A;
    public final Function0 A0B;
    public final Function1 A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final FbUserSession A0G;
    public final ThreadKey A0H;

    public C25233Bsk(FbUserSession fbUserSession, BSX bsx, C23897BQa c23897BQa, EnumC25998CMs enumC25998CMs, ThreadKey threadKey, MigColorScheme migColorScheme, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function1 function1, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0G = fbUserSession;
        this.A04 = migColorScheme;
        this.A0H = threadKey;
        this.A01 = bsx;
        this.A0E = z;
        this.A0D = z2;
        this.A0F = z3;
        this.A03 = enumC25998CMs;
        this.A02 = c23897BQa;
        this.A06 = function0;
        this.A0B = function02;
        this.A09 = function03;
        this.A05 = function04;
        this.A0C = function1;
        this.A07 = function05;
        this.A08 = function06;
        this.A0A = function07;
        this.A00 = AbstractC165607oQ.A0M();
    }

    private final C22593AoC A05(InterfaceC881248q interfaceC881248q, Function1 function1) {
        C22594AoD c22594AoDA05 = C22593AoC.A05(interfaceC881248q.AgU());
        C22594AoD.A07(c22594AoDA05, this.A04);
        c22594AoDA05.A2P();
        c22594AoDA05.A2R(10.0f);
        return C22594AoD.A06(c22594AoDA05, (C1GB) function1.invoke(interfaceC881248q));
    }

    public static final C26T A06(InterfaceC881248q interfaceC881248q, C25233Bsk c25233Bsk, String str, String str2) {
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0)), num, C28u.CENTER, 1);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        long jA05 = AbstractC165617oR.A05();
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A0H, 0, jA05);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        MigColorScheme migColorScheme = c25233Bsk.A04;
        c2heA05.A2p(migColorScheme);
        AbstractC22358AkJ.A1Q(c2heA05, str);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s62, c2h4A0V2, migColorScheme, c2heA05, 0);
        AbstractC22358AkJ.A1P(c2heA0Y, str2);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        AbstractC49322Fi.A00(c2heA0Y, C61682qx.A00(C61692qy.A01(null, num2, c2gd, 1), num2, 1, jA05));
        AbstractC165627oS.A1H(c2heA0Y.A2N(), c41681s6, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA01);
    }

    private final boolean A07() {
        BSX bsx = this.A01;
        if (bsx == null || this.A0H == null || bsx.A03 == null || bsx.A01 == null) {
            return false;
        }
        return (this.A0E && C18O.A1Y(bsx.A00, false)) || this.A0D;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0096 A[PHI: r11
      0x0096: PHI (r11v4 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:7:0x0094, B:5:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String str;
        Integer num;
        C26T c26tA0F;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A04;
        int iBHB = migColorScheme.BHB();
        Integer num2 = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num2, AbstractC165607oQ.A0f(iBHB), 2);
        AnonymousClass271 anonymousClass271A0K = null;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, c61692qyA0t), num2, 100.0f, zA1b ? 1 : 0);
        Integer num3 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61672qw.A00(c29xA00, num3, 100.0f, zA1b ? 1 : 0), num3, true, 2), C0RG.A0u, true, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, C28261DSh.A00(this, 18), null, AbstractC480029j.A08(c2h4A0V, 2132018365), null, zA1b ? 1 : 0, true, zA1b, zA1b, true));
        C29X c29xA002 = C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0G = AbstractC22362AkN.A0G(AbstractC22363AkO.A0J(c29xA002, enumC45451zD, zA1b ? 1 : 0), AbstractC22352AkD.A00(enumC45451zD), zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        BSX bsx = this.A01;
        if (bsx == null || (str = bsx.A06) == null) {
            str = "";
            num = num2;
            if (bsx != null) {
                num = num3;
            }
        }
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1r;
        c2h4A0V2.A00(new C25081BqA(null, enumC34131dQ, AbstractC22362AkN.A0O(C61672qw.A00(null, num3, 1.0f, 1), AbstractC22353AkE.A00(), zA1b ? 1 : 0), migColorScheme, num, num2, str, C29683Dwc.A01(this, 7), Integer.MAX_VALUE));
        EnumC25998CMs enumC25998CMs = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, enumC25998CMs != null ? enumC25998CMs.A01() : 2132018368);
        Integer num4 = num2;
        if (enumC25998CMs != null) {
            num4 = num3;
        }
        AbstractC165627oS.A1H(new C25081BqA(null, enumC34131dQ, C61672qw.A00(null, num3, 1.0f, 1), migColorScheme, num4, num2, strA08, C29683Dwc.A01(this, 8), Integer.MAX_VALUE), c41681s62, c2h4A0V2, c2h4A0V, c29xA0G);
        C23897BQa c23897BQa = this.A02;
        c2h4A0V.A00((c23897BQa == null || !c23897BQa.A0B || bsx == null || !C24750yX.areEqual(bsx.A00, true)) ? null : A05(c2h4A0V, C22403Al3.A02(this, this.A0G, 33)));
        FbUserSession fbUserSession = this.A0G;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        AbstractC22359AkK.A1H(A05(c2h4A0V3, C22403Al3.A02(this, fbUserSession, 32)), c41681s62, c2h4A0V3, c2h4A0V);
        if (A07()) {
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132034308);
            C29X c29xA003 = C61682qx.A00(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A07, zA1b ? 1 : 0, AbstractC165627oS.A0G()), zA1b ? 1 : 0, AbstractC22358AkJ.A07()), C0RG.A04, zA1b ? 1 : 0, AbstractC165627oS.A0E());
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            C2HE c2heA0h = AbstractC22359AkK.A0h(c2h4A0V4.A00, migColorScheme, strA082, zA1b ? 1 : 0);
            c2heA0h.A2o(C29T.A0E);
            c2heA0h.A2V();
            AbstractC93744aC.A1H(c2h4A0V4, c2heA0h);
            c26tA0F = C2H5.A0F(c41681s62, c2h4A0V4, c29xA003);
        } else {
            c26tA0F = null;
        }
        c2h4A0V.A00(c26tA0F);
        if (A07()) {
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
            anonymousClass271A0K = AbstractC22355AkG.A0K(A05(c2h4A0V5, C29962E3d.A00(this, 7)), c41681s62, c2h4A0V5);
        }
        return AbstractC165607oQ.A0Y(anonymousClass271A0K, c41681s6, c2h4A0V, c29xA01);
    }
}
