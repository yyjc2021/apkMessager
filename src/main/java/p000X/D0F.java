package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0F {
    public static CxN A00(Context context, Fragment fragment, FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, long j) {
        AbstractC22363AkO.A1U(context, fragment, migColorScheme, fbUserSession);
        C24750yX.A0G(str, 6);
        CxN cxN = new CxN();
        cxN.A01 = context;
        cxN.A02 = fragment;
        cxN.A08 = migColorScheme;
        cxN.A03 = fbUserSession;
        cxN.A00 = j;
        cxN.A09 = str;
        cxN.A05 = C273318u.A01(context, 83078);
        cxN.A07 = C273518x.A00(83060);
        cxN.A04 = AbstractC22354AkF.A0O();
        cxN.A06 = C273318u.A01(context, 67082);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cxN;
    }
}
