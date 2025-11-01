package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Biq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24627Biq extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0H, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A05, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A02;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2v(zA1b);
        AbstractC22358AkJ.A1Q(c2heA05, this.A04);
        c2heA05.A2H(true);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s63, c2h4A0V2, migColorScheme, c2heA05, zA1b ? 1 : 0);
        c2heA0Y.A2v(zA1b);
        c2heA0Y.A2q(this.A03);
        c2heA0Y.A2W();
        c2heA0Y.A2U();
        c2heA0Y.A2H(true);
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V2, c2h4A0V, c29xA002, c2heA0Y);
        C23982BWe c23982BWeA05 = C25381Bvh.A05(c41681s62);
        c23982BWeA05.A0L();
        boolean z = this.A05;
        C25381Bvh c25381Bvh = c23982BWeA05.A01;
        c25381Bvh.A02 = z;
        c25381Bvh.A01 = this.A01;
        c23982BWeA05.A0D();
        c2h4A0V.A00(c23982BWeA05.A01);
        return C2H5.A0X(c41681s6, c2h4A0V, c29xA00);
    }
}
