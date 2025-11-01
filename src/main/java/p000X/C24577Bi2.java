package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bi2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24577Bi2 extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public Function0 A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A01;
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0a = AbstractC22362AkN.A0a(c29x, c61692qyA0t, num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        AbstractC22357AkI.A1L(this.A02, c93934aXA05, false);
        c93934aXA05.A2b(false);
        c93934aXA05.A2X("");
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA05, this.A03);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num2, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C24070BZr c24070BZrA05 = C22537AnH.A05(c41681s64);
        c24070BZrA05.A2O(C01925.ai_character_profiles_feed_visual_assets_fb_aiprofiles_animated);
        c24070BZrA05.A0p(250.0f);
        c24070BZrA05.A0a(250.0f);
        C24070BZr.A07(c24070BZrA05, 2);
        c24070BZrA05.A29("hello_world_123");
        C2HE c2heA0e = AbstractC22353AkE.A0e(C24070BZr.A06(c24070BZrA05), c41681s64, c2h4A0V3, 0);
        MigColorScheme migColorScheme = this.A02;
        c2heA0e.A2p(migColorScheme);
        AbstractC165607oQ.A1S(c2heA0e, c2h4A0V3, 2132018236);
        c2heA0e.A2X();
        c2heA0e.A2U();
        c2heA0e.A0y(12.0f);
        c2heA0e.A0x(5.0f);
        c2heA0e.A10(12.0f);
        c2heA0e.A2S();
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s64, c2h4A0V3, migColorScheme, c2heA0e, 0);
        AbstractC165607oQ.A1S(c2heA0Y, c2h4A0V3, 2132018235);
        c2heA0Y.A2Z();
        C29V c29v = C29V.A0B;
        c2heA0Y.A2n(c29v);
        c2heA0Y.A0x(8.0f);
        c2heA0Y.A10(12.0f);
        c2heA0Y.A2S();
        AbstractC22358AkJ.A1C(c2heA0Y.A2N(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132018233);
        MigColorScheme migColorScheme2 = this.A02;
        c2h4A0V4.A00(new C25098BqR(null, c29v, DSI.A01(this, 25), EnumC94054aj.A02, migColorScheme2, AbstractC480029j.A08(c2h4A0V4, 2132018233), strA08, null, null, true));
        C29X c29xA0J = AbstractC22363AkO.A0J(null, EnumC45451zD.A03, 0);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c2h4A0V5.A00);
        c22765ArHA05.A2R(migColorScheme2);
        c22765ArHA05.A2P(2132018234);
        c22765ArHA05.A2L(AbstractC480029j.A08(c2h4A0V5, 2132018234));
        AbstractC165627oS.A1I(C22765ArH.A06(DFG.A00(this, 14), c22765ArHA05), c41681s65, c2h4A0V5, c2h4A0V4, c29xA0J);
        AbstractC165627oS.A1I(C2H5.A0F(c41681s63, c2h4A0V4, c29xA0P), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0a);
    }
}
