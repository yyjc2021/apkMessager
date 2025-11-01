package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.D8f */
/* loaded from: classes6.dex */
public final class C27825D8f {
    public static final String A00() {
        String str;
        User userA0Y = C18P.A0Y();
        return (userA0Y == null || (str = userA0Y.A1S) == null) ? "" : str;
    }

    public static final String A01(FbUserSession fbUserSession, String str) {
        C24750yX.A0I(str, fbUserSession);
        User userA0Y = C18P.A0Y();
        if (C18N.A1X(C1CO.A03(), 72342470628877106L)) {
            return str;
        }
        String str2 = userA0Y.A1S;
        if (str2 == null || str2.length() == 0) {
            str2 = userA0Y.A17;
        }
        return C24750yX.A03(AbstractC22356AkH.A0A(AbstractC22364AkP.A07().appendPath(str2), "fallback", str));
    }

    public final String A02(String str, String str2) {
        Uri.Builder builderAppendPath = AbstractC22364AkP.A07().appendPath((!str2.equals("qr_link_share") || A00().length() == 0) ? C18P.A0Y().A17 : A00());
        if (str != null && str.length() != 0) {
            builderAppendPath.appendQueryParameter("hash", str);
        }
        if (str2.length() == 0) {
            str2 = "qr";
        }
        builderAppendPath.appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, str2);
        return C24750yX.A03(builderAppendPath.build());
    }
}
