package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bkw */
/* loaded from: classes6.dex */
public final class C24757Bkw extends C1H4 {
    public float A00;
    public float A01;
    public Uri A02;
    public FbUserSession A03;
    public CallerContext A04;
    public C53F A05;
    public MigColorScheme A06;
    public Function0 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0Z;
        C24750yX.A0G(c479229a, 0);
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, jA06);
        Integer num = C0RG.A03;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        Integer num2 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(c29xA002, num2, 1.0f, 1);
        Integer num3 = C0RG.A0C;
        C29X c29xA004 = C61672qw.A00(c29xA003, num3, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        MigColorScheme migColorScheme = this.A06;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        c2heA05.A2Z();
        c2heA05.A2V();
        c2heA05.A2h(2132020500);
        c2heA05.A2H(true);
        C2H9 c2h9A2N = c2heA05.A2N();
        C22824AsI c22824AsIA06 = C22824AsI.A06(c41681s62, migColorScheme);
        c22824AsIA06.A2Q(2132020501);
        c22824AsIA06.A0a(48.0f);
        AbstractC22361AkM.A1D(c22824AsIA06, null, C0RG.A1G, C29968E3j.A00(this, 9), 2);
        C22825AsJ c22825AsJA2N = c22824AsIA06.A2N();
        C28u c28u = C28u.CENTER;
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num2, num3, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        float f = this.A01;
        C53C c53cA0G = null;
        C29X c29xA005 = C61682qx.A00(null, C0RG.A0j, 0, AbstractC22352AkD.A04(f));
        float f2 = this.A00;
        C29X c29xA006 = C61682qx.A00(c29xA005, C0RG.A15, 0, AbstractC22352AkD.A04(f2));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        Uri uriA01 = C0C4.A01(new AnonymousClass154(), this.A02.toString());
        if (uriA01 != null) {
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V3);
            c53eA0L.A1o(c28u);
            c53eA0L.A0e(f);
            c53eA0L.A0c(f2);
            c53eA0L.A0N();
            c53eA0L.A2R(this.A05);
            c53eA0L.A2P(uriA01);
            c53cA0G = AbstractC22355AkG.A0G(c53eA0L, this.A04);
        }
        c2h4A0V3.A00(c53cA0G);
        AbstractC22358AkJ.A1B(C2H5.A0c(c41681s6, c2h4A0V3, c29xA006), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Q);
        if (this.A08) {
            anonymousClass271A0Z = null;
        } else {
            anonymousClass271A0Z = C2H5.A0Z(c41681s62, AbstractC22360AkL.A0O(c2h9A2N, c41681s62), C61682qx.A00(AbstractC22362AkN.A0J(AbstractC165647oU.A0Q(null, num2, num3, 0.0f, 1), 8.0d, 0), num, 0, AbstractC22358AkJ.A08()));
        }
        c2h4A0V.A00(anonymousClass271A0Z);
        AbstractC165627oS.A1H(c22825AsJA2N, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, AbstractC165647oU.A0Q(null, num2, num3, 0.0f, 1));
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA004);
    }
}
