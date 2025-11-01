package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25041BpW extends C1H4 {
    public final FbUserSession A00;
    public final C23958BSv A01;
    public final MigColorScheme A02;
    public final InterfaceC36401HRb A03;
    public final Function0 A04;
    public final boolean A05;
    public final C29X A06;

    public C25041BpW(FbUserSession fbUserSession, C23958BSv c23958BSv, C29X c29x, MigColorScheme migColorScheme, InterfaceC36401HRb interfaceC36401HRb, Function0 function0, boolean z) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A05 = z;
        this.A04 = function0;
        this.A03 = interfaceC36401HRb;
        this.A01 = c23958BSv;
        this.A06 = c29x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53C c53cA0F;
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A06;
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0a = AbstractC22362AkN.A0a(c29x, c61692qyA0t, num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        c93934aXA0f.A2b(false);
        c93934aXA0f.A2X("");
        c93934aXA0f.A2V(this.A03);
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(c93934aXA0f.A2N(), c41681s62, c2h4A0V);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num2, 1.0f, 1);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s63 = c2h4A0P.A00;
        AnonymousClass050 anonymousClass050 = c41681s63.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s63);
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s64 = anonymousClass655A0Y.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s64);
        if (this.A05) {
            BSa bSa = (BSa) this.A01.A03;
            C45441zC c45441zC = new C45441zC(C18O.A0Z());
            C24965BoI c24965BoI = new C24965BoI();
            c24965BoI.A02 = migColorScheme;
            c24965BoI.A01 = bSa;
            c24965BoI.A00 = c45441zC;
            c24965BoI.A03 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53cA0F = c24965BoI;
        } else {
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
            c53eA0L.A2S(new C5M2(AbstractC480029j.A07(c2h4A0V2, C01892.f3532xc74d1ead)));
            c53eA0L.A0V(1.9f);
            c53cA0F = AbstractC22352AkD.A0F(c53eA0L);
        }
        c2h4A0V2.A00(c53cA0F);
        AnonymousClass655.A00(C2H5.A0a(c41681s64, c2h4A0V2, c29xA002), anonymousClass655A0Y, null, false);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s64, migColorScheme, 0);
        C23958BSv c23958BSv = this.A01;
        AbstractC22358AkJ.A1S(c2heA0n, c23958BSv.A05);
        c2heA0n.A0y(12.0f);
        c2heA0n.A0x(5.0f);
        c2heA0n.A10(12.0f);
        c2heA0n.A2S();
        AnonymousClass655.A00(c2heA0n.A2N(), anonymousClass655A0Y, null, false);
        Number number = (Number) c23958BSv.A04;
        if (number != null) {
            C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s64, migColorScheme, 0);
            AbstractC22358AkJ.A1P(c2heA0n2, AbstractC480029j.A08(anonymousClass655A0Y, number.intValue()));
            c2heA0n2.A0x(8.0f);
            c2heA0n2.A10(12.0f);
            c2heA0n2.A2S();
            AnonymousClass655.A00(c2heA0n2.A2N(), anonymousClass655A0Y, null, false);
        }
        Iterator itA10 = AbstractC22353AkE.A10(c23958BSv.A02);
        while (itA10.hasNext()) {
            C51286OpT c51286OpT = (C51286OpT) itA10.next();
            FbUserSession fbUserSession = this.A00;
            AbstractC22360AkL.A0x(1, 2, fbUserSession, c51286OpT, migColorScheme);
            C24172BbV c24172BbV = new C24172BbV();
            c24172BbV.A00 = fbUserSession;
            c24172BbV.A01 = c51286OpT;
            c24172BbV.A02 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24172BbV, anonymousClass655A0Y, null, false);
        }
        c2h4A0P.A00(new C120995n2(c4fk, null, null, null, null, c29xA00, null, AnonymousClass657.A06(c41681s63, c77983jn, AbstractC165617oR.A02(c2h4A0P, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        C29X c29xA003 = C61672qw.A00(null, num, 100.0f, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        boolean z2 = !c23958BSv.A06;
        DSI dsiA01 = DSI.A01(this, 24);
        String strA08 = AbstractC480029j.A08(c2h4A0V3, c23958BSv.A00);
        C29X c29xA0U = AbstractC22360AkL.A0U(AbstractC165637oT.A0R(null, C0RG.A0F, 2, z2), num2, 1);
        C29V c29v = C29V.A0B;
        C2HE c2heA0n3 = AbstractC165607oQ.A0n(AbstractC22352AkD.A0M(new C25098BqR(c29xA0U, c29v, dsiA01, EnumC94054aj.A02, migColorScheme, strA08, null, null, null, z2), c2h4A0V3), migColorScheme, 0);
        c2heA0n3.A2q((SpannableString) c23958BSv.A01);
        c2heA0n3.A2Z();
        c2heA0n3.A2n(c29v);
        c2heA0n3.A0y(2.0f);
        c2heA0n3.A0x(8.0f);
        c2heA0n3.A10(12.0f);
        c2heA0n3.A2S();
        AbstractC22361AkM.A1E(c41681s63, c2h4A0V3, c2h4A0P, c29xA003, c2heA0n3);
        return AbstractC165607oQ.A0Y(C2H5.A03(c41681s62, c2h4A0P), c41681s6, c2h4A0V, c29xA0a);
    }
}
