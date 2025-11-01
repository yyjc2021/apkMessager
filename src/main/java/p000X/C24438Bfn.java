package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bfn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24438Bfn extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, jA06);
        Integer num = C0RG.A1G;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0T = AbstractC165637oT.A0T(null, num, C22663ApP.A01(this, 29));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7h;
        MigColorScheme migColorScheme = this.A02;
        AbstractC22353AkE.A1D(enumC34131dQ, c45761zkA0K, c49312FhA05, migColorScheme.B7P());
        c49312FhA05.A0p(30.0f);
        c49312FhA05.A0a(30.0f);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER_CROP);
        c49312FhA05.A0G();
        AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA05);
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A0G();
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V2, this.A00);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2c();
        c2heA05.A2U();
        c2heA05.A0w(12.0f);
        c2heA05.A2g(1);
        AbstractC165627oS.A1H(c2heA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0T);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA002);
    }
}
