package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BnR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24912BnR extends C1H4 {
    public FbUserSession A00;
    public C26933Clw A01;
    public MigColorScheme A02;

    private final C25292Btt A05(FbUserSession fbUserSession, EnumC34131dQ enumC34131dQ, C41681s6 c41681s6, String str) {
        MigColorScheme migColorScheme = this.A02;
        C57C c57cA02 = AbstractC27822D5y.A02(enumC34131dQ, migColorScheme, "", 0);
        DAl dAlA01 = DAl.A01();
        dAlA01.A03 = c57cA02;
        dAlA01.A08(str);
        C25292Btt c25292BttA00 = C1086558m.A00(fbUserSession, c41681s6, DAl.A02(dAlA01, migColorScheme));
        C24750yX.A0C(c25292BttA00);
        return c25292BttA00;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        String strA0P = c41681s6A0I.A0P(2132021917);
        String strA0P2 = c41681s6A0I.A0P(2132019850);
        String strA0P3 = c41681s6A0I.A0P(2132031603);
        C29Y c29y = C29X.A02;
        C29965E3g c29965E3gA00 = C29965E3g.A00(this, 33);
        Integer num = C0RG.A1G;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c29965E3gA00, 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        FbUserSession fbUserSession = this.A00;
        AnonymousClass271 anonymousClass271A0J = AbstractC165617oR.A0J(A05(fbUserSession, EnumC34131dQ.A5V, c2h4A0V.A00, strA0P), c41681s6A0I, c2h4A0V, c29xA0d);
        C29X c29xA01 = C61692qy.A01(null, num, C29965E3g.A00(this, 32), 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0I);
        AnonymousClass271 anonymousClass271A0J2 = AbstractC165617oR.A0J(A05(fbUserSession, EnumC34131dQ.A5G, c2h4A0V2.A00, strA0P2), c41681s6A0I, c2h4A0V2, c29xA01);
        C29X c29xA012 = C61692qy.A01(null, num, C29965E3g.A00(this, 34), 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6A0I);
        AnonymousClass271 anonymousClass271A0J3 = AbstractC165617oR.A0J(A05(fbUserSession, EnumC34131dQ.A7h, c2h4A0V3.A00, strA0P3), c41681s6A0I, c2h4A0V3, c29xA012);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(anonymousClass271A0J, c41681s6A0I);
        c2h4A0O.A00(anonymousClass271A0J2);
        return AbstractC165617oR.A0H(anonymousClass271A0J3, c41681s6A0I, c2h4A0O);
    }
}
