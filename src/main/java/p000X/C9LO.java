package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9LO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LO extends C1H4 {
    public int A00;
    public int A01;
    public CallerContext A02;
    public MigColorScheme A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A00, zA1b ? 1 : 0, Double.doubleToRawLongBits(this.A01)), this.A00, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A04;
        C53G c53gA0P = AbstractC165627oS.A0P();
        c53gA0P.A03(this.A03.Az7());
        AbstractC165607oQ.A1J(c53gA0P, AbstractC165637oT.A05(c2h4A0V, 10.0d));
        C53F c53f = new C53F(c53gA0P);
        C53E c53eA06 = C53C.A06(c2h4A0V.A00);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A2R(c53f);
        c53eA06.A2T(this.A02);
        AbstractC165617oR.A1A(c53eA06);
        c53eA06.A2L("");
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0J);
    }
}
