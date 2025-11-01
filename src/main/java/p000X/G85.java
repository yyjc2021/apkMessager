package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class G85 {
    public C33809Fw5 A00;

    public final boolean A00(Intent intent, int i, int i2) {
        C33809Fw5 c33809Fw5;
        Uri data = intent != null ? intent.getData() : null;
        if (i != 4113 || i2 != -1 || data == null || (c33809Fw5 = this.A00) == null) {
            return false;
        }
        F4T f4t = c33809Fw5.A00;
        C34423GQp c34423GQp = f4t.A02;
        C24750yX.A0F(c34423GQp);
        String strA03 = C24750yX.A03(data);
        C34164GAe c34164GAe = c34423GQp.A00;
        if (c34164GAe != null) {
            C34423GQp c34423GQp2 = c34164GAe.A03;
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA03);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c34164GAe.A00(C34423GQp.A00(uriA04, c34423GQp2), strA03, "custom");
        }
        C34423GQp c34423GQp3 = f4t.A02;
        C24750yX.A0F(c34423GQp3);
        FbUserSession fbUserSession = f4t.A01;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        c34423GQp3.A05(fbUserSession, C24750yX.A03(data));
        f4t.A1d();
        return true;
    }
}
