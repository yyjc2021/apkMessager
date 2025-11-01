package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ApL */
/* loaded from: classes6.dex */
public final class C22659ApL extends C1H4 {
    public final Drawable A00;
    public final FbUserSession A01;
    public final InterfaceC84623wX A02;
    public final InterfaceC60151UAv A03;
    public final InterfaceC90054Ia A04;
    public final String A05;
    public final String A06;

    public C22659ApL(Drawable drawable, FbUserSession fbUserSession, InterfaceC84623wX interfaceC84623wX, InterfaceC60151UAv interfaceC60151UAv, InterfaceC90054Ia interfaceC90054Ia, String str, String str2) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A05 = str;
        this.A00 = drawable;
        this.A06 = str2;
        this.A03 = interfaceC60151UAv;
        this.A04 = interfaceC90054Ia;
        this.A02 = interfaceC84623wX;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ((C1c5) C272118f.A01(66025)).A00();
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A0R();
        AbstractC165617oR.A1A(c53eA06);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(this.A02);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A1Q(this.A00);
        c53eA06.A2Q(this.A03);
        AbstractC22354AkF.A1F(c53eA06, "MontageViewerImageComponent");
        String str = this.A05;
        if (str != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c53eA06.A2P(uriA04);
        }
        InterfaceC90054Ia interfaceC90054Ia = this.A04;
        if (interfaceC90054Ia != null) {
            c53eA06.A00.A06 = interfaceC90054Ia;
        }
        String str2 = this.A06;
        if (str2 != null && str != null) {
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uriA042, null);
            Uri uriA043 = null;
            try {
                uriA043 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused3) {
            }
            c53eA06.A2S(C5LL.A03(interfaceC162197iLA01, C5LL.A01(uriA043, null)));
        }
        return AbstractC165617oR.A0E(c53eA06);
    }
}
