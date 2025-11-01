package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.9Mi */
/* loaded from: classes5.dex */
public final class C196139Mi extends C1H4 {
    public FbUserSession A00;
    public C29X A01;

    public static void A05(C2JG c2jg, C2HE c2he, C49D c49d) {
        c2he.A2q(((EnumC198209Ya) c2jg.A00()).value);
        c2he.A2T();
        c2he.A1Q(AbstractC50172Iv.A05(0.0f, c49d.BAl().A03(((EnumC198209Ya) c2jg.A00()).bgColor)));
        c2he.A2c();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AXZ.A00);
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(AbstractC480329m.A00(c479229a), 66203);
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0H()), C0RG.A00, AbstractC480029j.A07(c479229a, C01872._name_removed__res_0x7f180036));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(72.0d);
        Integer num = C0RG.A0C;
        C29X c29xA00 = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(C61682qx.A00(c29xA0T, num, 0, jDoubleToRawLongBits), num, new C22732Aqe(10, c479229a, this, c2jgA00)), C0RG.A0N, new C22732Aqe(11, c479229a, this, c2jgA00)).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        c2heA0n.A2q(((EnumC198209Ya) c2jgA00.A00()).value);
        c2heA0n.A2T();
        c2heA0n.A2c();
        c2heA0n.A1Q(AbstractC50172Iv.A05(0.0f, c2h4A0V.BAl().A03(((EnumC198209Ya) c2jgA00.A00()).bgColor)));
        c2heA0n.A0z(2.0f);
        c2heA0n.A13(0.0f);
        c2heA0n.A1v(AnonymousClass277.END, 0.0f);
        c2heA0n.A0R();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        A05(c2jgA00, c2heA0n2, c2h4A0V);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n2);
        C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        A05(c2jgA00, c2heA0n3, c2h4A0V);
        c2heA0n3.A0z(2.0f);
        c2heA0n3.A1v(AnonymousClass277.START, 0.0f);
        c2heA0n3.A12(0.0f);
        c2heA0n3.A0R();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n3);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
