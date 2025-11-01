package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.BjT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24666BjT extends C1H4 {
    public float A00;
    public FbUserSession A01;
    public CallerContext A02;
    public C53F A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A05;
        if (str == null || str.length() == 0) {
            BZJ bzjA05 = C25379Bvf.A05(c479229a.A06);
            bzjA05.A2R(EnumC25909CJh.A02);
            C27773D3j.A00(bzjA05, 0);
            bzjA05.A0G();
            float f = this.A00;
            bzjA05.A0p(f);
            bzjA05.A0a(f);
            C25379Bvf c25379BvfA2N = bzjA05.A2N();
            C24750yX.A0C(c25379BvfA2N);
            return c25379BvfA2N;
        }
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        float f2 = this.A00;
        long jA04 = AbstractC22352AkD.A04(f2);
        C53C c53cA0G = null;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0j, 0, jA04), C0RG.A15, 0, jA04);
        String str2 = this.A04;
        if (str2 != null) {
            c29xA00 = AbstractC165637oT.A0U(c29xA00, str2, 0);
        }
        C29X c29xA0T = AbstractC165637oT.A0T(c29xA00, C0RG.A0D, this.A06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str3 = this.A05;
        if (str3 != null) {
            Uri uriA01 = C0C4.A01(new AnonymousClass154(), str3);
            if (uriA01 != null) {
                C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
                c53eA0L.A1o(c28u);
                c53eA0L.A0e(f2);
                c53eA0L.A0c(f2);
                c53eA0L.A0N();
                c53eA0L.A2R(this.A03);
                c53eA0L.A2P(uriA01);
                c53cA0G = AbstractC22355AkG.A0G(c53eA0L, this.A02);
            }
            c2h4A0V.A00(c53cA0G);
        }
        return C2H5.A0c(c41681s6, c2h4A0V, c29xA0T);
    }
}
