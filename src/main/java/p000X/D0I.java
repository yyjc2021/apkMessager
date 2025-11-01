package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public abstract class D0I {
    public static final SpannableString A00(Resources resources, FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, String str2, String str3, String str4) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(migColorScheme, 5);
        CG3 cg3 = new CG3(fbUserSession, str2);
        cg3.A02 = true;
        cg3.A03 = false;
        ((C99o) cg3).A00 = migColorScheme.AwF();
        C0DK c0dk = new C0DK(resources);
        c0dk.A03(str);
        return AbstractC22359AkK.A0D(c0dk, cg3, str3, str4);
    }

    public static final void A01(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C271918d c271918dA00 = C271918d.A00(66261);
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                ((C187228rQ) c271918dA00.get()).A04(context, uriA04, fbUserSession, EnumC93794aH.A1U);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
