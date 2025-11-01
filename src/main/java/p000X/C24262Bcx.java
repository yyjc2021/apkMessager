package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bcx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24262Bcx extends C1H4 {
    public long A00;
    public MigColorScheme A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C2H9 c2h9A2N = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A01;
        C29X c29xA0I = AbstractC22362AkN.A0I(C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0), 24.0d, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, zA1b);
        c2heA0o.A2q(D4E.A01.A00(C41681s6.A00(c41681s62), this.A00));
        MigColorScheme migColorScheme = this.A01;
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2o(C29T.A0A);
        c2heA0o.A2S();
        c2heA0o.A2V();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        AbstractC165617oR.A1J(c2heA0o, EnumC45451zD.A03, anonymousClass277);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o);
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), num2, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s63, zA1b);
        c2heA0o2.A2h(2132031123);
        c2heA0o2.A2p(migColorScheme);
        c2heA0o2.A2Y();
        c2heA0o2.A2V();
        c2heA0o2.A2S();
        C18O.A13(c2heA0o2, EnumC45451zD.A04, anonymousClass277);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0o2);
        if (this.A02) {
            C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s63, zA1b);
            c2heA0o3.A2h(2132031120);
            c2heA0o3.A2p(migColorScheme);
            c2heA0o3.A2Z();
            c2heA0o3.A2S();
            c2heA0o3.A2V();
            c2h9A2N = c2heA0o3.A2N();
        }
        AbstractC22358AkJ.A1C(c2h9A2N, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0I);
    }
}
