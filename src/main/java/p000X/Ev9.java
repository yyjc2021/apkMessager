package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class Ev9 extends C1H4 {
    public FbUserSession A00;
    public User A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String strA06 = this.A01.A06();
        Uri uriA04 = null;
        if (strA06 != null) {
            try {
                uriA04 = C0C4.A04(strA06);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C53E c53eA06 = C53C.A06(c2h4A00.A00);
        c53eA06.A2P(uriA04);
        c53eA06.A0L();
        AbstractC165617oR.A1A(c53eA06);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A0A = new BPD(40, 1.0f, 1291845632);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A0D();
        c2h4A00.A00(c53eA06.A00);
        return C2H5.A02(c41681s6, c2h4A00);
    }
}
