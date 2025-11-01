package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EwN */
/* loaded from: classes7.dex */
public final class C31957EwN extends C1H4 {
    public static final long A03 = Double.doubleToRawLongBits(20.0d);
    public long A00;
    public FbUserSession A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0S(null, new C61672qw(num, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0), num, new C22370AkW(this, 12));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, A03);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C41681s6 c41681s63 = c2h4A002.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s63, zA1b);
        c2heA0o.A2Q();
        c2heA0o.A2h(2132017903);
        c2heA0o.A2Y();
        c2heA0o.A2V();
        AbstractC22358AkJ.A1H(c2h4A002, this.A02, c2heA0o);
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s63, zA1b);
        c2heA0o2.A2Q();
        AbstractC93744aC.A1E(c2heA0o2, EnumC45451zD.A05);
        c2heA0o2.A2h(2132017902);
        c2heA0o2.A2Z();
        c2heA0o2.A2V();
        AbstractC22358AkJ.A1H(c2h4A002, this.A02, c2heA0o2);
        c2h4A00.A00(C2H5.A0B(c41681s62, c2h4A002, c29xA00));
        return C2H5.A0Z(c41681s6, c2h4A00, c29xA0Y);
    }
}
