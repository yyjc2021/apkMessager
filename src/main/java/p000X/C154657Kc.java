package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154657Kc extends C1H4 {
    public FbUserSession A00;
    public C110015Ds A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, Double.doubleToRawLongBits(2.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2t(zA1b);
        C110015Ds c110015Ds = this.A01;
        c2heA05.A2q(c110015Ds.A01);
        c2heA05.A2W();
        c2heA05.A2n(c110015Ds.A00 == C0RG.A01 ? C29V.A06 : C29V.A0B);
        c2heA05.A2g(1);
        c2heA05.A2R();
        c2heA05.A0Y(1.0f);
        c2heA05.A0Z(1.0f);
        c2heA05.A0w(0.0f);
        c2heA05.A2p(AbstractC93754aD.A0Z(c41681s62.A0C, 66204));
        c2heA05.A2M(zA1b);
        c2heA05.A0I();
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        return C2H5.A0W(c41681s6, c2h4A00, c29xA00);
    }
}
