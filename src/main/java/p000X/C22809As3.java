package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.As3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22809As3 extends C1H4 {
    public final C136926bK A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public static final EnumC22631Aot A04 = EnumC22631Aot.TERTIARY;
    public static final EnumC22631Aot A03 = EnumC22631Aot.WHITE_50;

    public C22809As3(FbUserSession fbUserSession, C136926bK c136926bK, MigColorScheme migColorScheme) {
        this.A01 = fbUserSession;
        this.A02 = migColorScheme;
        this.A00 = c136926bK;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA07 = AbstractC22357AkI.A07();
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA07);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0O = AbstractC165637oT.A0O(AbstractC22362AkN.A0Q(null, 16.0d, zA1b ? 1 : 0), num, 36.0d, zA1b ? 1 : 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA0O, num2, 1.0f, 1);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(C61692qy.A01(c29xA002, C0RG.A00, AbstractC22357AkI.A0D(AbstractC480329m.A00(c2h4A0V), 20.0f, C0BV.A01(migColorScheme.BHB()) ? migColorScheme.BHB() : 251658240), 2), num2, "android.widget.Button", zA1b ? 1 : 0), new C29706Dwz(zA1b ? 1 : 0, c2h4A0V, this), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V2.A00, migColorScheme, zA1b ? 1 : 0);
        c2heA0n.A0P();
        c2heA0n.A2h(2132030583);
        c2heA0n.A2n(new C2O6(A04.colorInt, A03.colorInt));
        c2heA0n.A2c();
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0n);
        return AbstractC22354AkF.A0b(C2H5.A0f(c41681s62, c2h4A0V2, c29xA0W), c41681s6, c2h4A0V, c29xA00);
    }
}
