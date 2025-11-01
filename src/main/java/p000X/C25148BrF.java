package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BrF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25148BrF extends C1H4 {
    public MigColorScheme A00;
    public Function0 A01;

    private final C2H9 A05(InterfaceC881248q interfaceC881248q, String str) {
        C2HE c2heA0X = AbstractC22364AkP.A0X(interfaceC881248q);
        AbstractC22364AkP.A17(this.A00, c2heA0X, str);
        c2heA0X.A10(30.0f);
        AbstractC165617oR.A1D(c2heA0X, EnumC45451zD.A04);
        return c2heA0X.A2N();
    }

    public static void A06(C2H4 c2h4, C25148BrF c25148BrF, int i) {
        c2h4.A00(c25148BrF.A05(c2h4, AbstractC480029j.A08(c2h4, i)));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        AbstractC22357AkI.A1L(this.A00, c93934aXA05, false);
        c93934aXA05.A2b(true);
        AbstractC22354AkF.A1W(c93934aXA05, c2h4A0V, 2132022473);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA05, C28258DSe.A00);
        A06(c2h4A0V, this, 2132031058);
        A06(c2h4A0V, this, 2132031059);
        A06(c2h4A0V, this, 2132031060);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031062);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2p(this.A00);
        AbstractC22358AkJ.A1U(c2heA05, strA08);
        c2heA05.A10(30.0f);
        AbstractC165617oR.A1D(c2heA05, EnumC45451zD.A03);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        A06(c2h4A0V, this, 2132031055);
        A06(c2h4A0V, this, 2132031056);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        MigColorScheme migColorScheme = this.A00;
        c2heA052.A2p(migColorScheme);
        AbstractC165607oQ.A1S(c2heA052, c2h4A0V, 2132031057);
        c2heA052.A2Z();
        c2heA052.A2U();
        c2heA052.A10(30.0f);
        AbstractC165617oR.A1D(c2heA052, EnumC45451zD.A04);
        c2heA052.A0x(100.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA052);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031061);
        return AbstractC165617oR.A0H(new C25098BqR(null, C29V.A0B, DSI.A01(this, 17), EnumC94054aj.A02, migColorScheme, strA082, "See profile button", null, null, true), c41681s6A0N, c2h4A0V);
    }
}
