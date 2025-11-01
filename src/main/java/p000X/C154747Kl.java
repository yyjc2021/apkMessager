package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.7Kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154747Kl extends C1H4 {
    public int A00;
    public InterfaceC90634Ku A01;
    public FbUserSession A02;
    public C1GB A03;
    public MigColorScheme A04;
    public CharSequence A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61682qx.A00(new C29X(null, new C61672qw(num, 100.0f, zA1b ? 1 : 0)), C0RG.A0u, zA1b ? 1 : 0, Double.doubleToRawLongBits(48.0d)), C0RG.A1O, zA1b ? 1 : 0, Double.doubleToRawLongBits(6.0d)), num, true, zA1b ? 1 : 0), C0RG.A08, true, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2p(this.A04);
        c2heA05.A2q(this.A05);
        c2heA05.A2b();
        c2heA05.A2V();
        c2heA05.A2g(this.A00);
        c2heA05.A01.A0E = this.A01;
        c2heA05.A0K();
        C28u c28u = C28u.CENTER;
        c2heA05.A1o(c28u);
        c2heA05.A0u(EnumC45451zD.A03.A00());
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        C1GB c1gb = this.A03;
        if (c1gb != null) {
            C29X c29xA00 = C61672qw.A00(C61692qy.A01(C61672qw.A00(null, C0RG.A0N, 34.0f, zA1b ? 1 : 0), num, c28u, 1), C0RG.A0C, 0.0f, 1);
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            c2h4A002.A00(c1gb);
            c2h4A00.A00(C2H5.A0F(c41681s62, c2h4A002, c29xA00));
        }
        return C2H5.A0Y(c41681s6, c2h4A00, c29xA01);
    }
}
