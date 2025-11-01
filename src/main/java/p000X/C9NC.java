package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.9NC */
/* loaded from: classes5.dex */
public final class C9NC extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("BreadcrumbViewSpec");
    public static final C53F A05;
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public InterfaceC21986Adj A02;
    public C181488gO A03;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53V.A05;
        A05 = new C53F(c53gA0E);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0t;
        Uri uriA04;
        C24750yX.A0G(c479229a, 0);
        C58462jc c58462jcA00 = C8ZG.A00(this.A03.A03);
        if (c58462jcA00 == null || (strA0t = c58462jcA00.A0t(1402361833)) == null || strA0t.length() == 0) {
            return null;
        }
        String strA0t2 = c58462jcA00.A0t(2137629029);
        if (strA0t2 == null || strA0t2.length() == 0) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(strA0t2);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        C29Y c29y = C29X.A02;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        EnumC84603wV enumC84603wV = EnumC84603wV.A02;
        Integer num = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A00, AbstractC165607oQ.A0f(interfaceC187048r6.AcU(enumC84603wV, num)), 2);
        Integer num2 = C0RG.A0N;
        C29X c29xA0N = AbstractC165637oT.A0N(C61692qy.A01(AbstractC165637oT.A0P(c29xA01, num2, 0), C0RG.A1G, new ED7(14, c479229a, this), 2), AbstractC165607oQ.A0t(num, "android.widget.Button", 0), num2, strA0t, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(36.0d);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0Y, 0, jDoubleToRawLongBits), C0RG.A0u, 0, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA06 = C53C.A06(c2h4A0V2.A00);
        c53eA06.A2T(A04);
        c53eA06.A2P(uriA04);
        c53eA06.A2R(A05);
        c53eA06.A0p(24.0f);
        c53eA06.A0a(24.0f);
        c53eA06.A1s(AnonymousClass277.ALL, 6.0f);
        c53eA06.A0D();
        c2h4A0V2.A00(c53eA06.A00);
        c2h4A0V.A00(C2H5.A0G(c41681s62, c2h4A0V2, c29xA00));
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2Z();
        c2heA05.A2V();
        c2heA05.A2q(strA0t);
        c2heA05.A2v(true);
        c2heA05.A0v(10.0f);
        c2heA05.A0t(12.0f);
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0N);
    }
}
