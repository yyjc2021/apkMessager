package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;

/* loaded from: classes6.dex */
public final class D4C {
    public static final D4C A00 = new D4C();
    public static final PrivacyContext A01;

    static {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        A01 = privacyContextNewPrivacyContextWithTransportKeyNative;
    }

    public final void A00(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, E99 e99, boolean z) {
        PrivacyContext privacyContext;
        String str;
        String str2;
        String str3;
        C24750yX.A0G(fbUserSession, 1);
        if (c0x0 != null && e99 != null) {
            e99.Bjf(fbUserSession, c0x0);
        }
        if (z) {
            if (C18N.A1X(C1CO.A08(), 36323023756611330L)) {
                AbstractC22359AkK.A0g(context).A02(view, view, AbstractC93754aD.A0Y(context), C18N.A0t(context, 2132035304), -1);
            }
            privacyContext = A01;
            str = "msgr_view_once";
            str2 = "user_event";
            str3 = "toggle_on_from_media_picker";
        } else {
            privacyContext = A01;
            str = "msgr_view_once";
            str2 = "user_event";
            str3 = "toggle_off_from_media_picker";
        }
        D29.A00(privacyContext, str, str2, str3);
    }
}
