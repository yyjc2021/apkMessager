package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196249Mt extends C1H4 {
    public final InterfaceC21951AdA A00;
    public final MigColorScheme A01;
    public final FbUserSession A02;

    public C196249Mt(FbUserSession fbUserSession, InterfaceC21951AdA interfaceC21951AdA, MigColorScheme migColorScheme) {
        C18Q.A0W(fbUserSession, migColorScheme, interfaceC21951AdA);
        this.A02 = fbUserSession;
        this.A01 = migColorScheme;
        this.A00 = interfaceC21951AdA;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, AbstractC93734aB.A1b(c479229a) ? 1 : 0, Double.doubleToRawLongBits(AbstractC165607oQ.A02(EnumC45451zD.A07)));
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA0T = AbstractC165637oT.A0T(c29xA00, C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()));
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA0T, num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long j = C25178Brj.A08;
        c2h4A0V.A00(new C25178Brj(A8B.A00(this, 12), EnumC34131dQ.A6G, migColorScheme, num, num, AbstractC480029j.A08(c2h4A0V, 2132023815), AbstractC480029j.A08(c2h4A0V, 2132023817)));
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA002);
    }
}
