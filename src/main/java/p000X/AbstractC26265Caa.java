package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.Caa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26265Caa {
    public static final void A00(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (str != null) {
            C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
            Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe("ai_character_profile_switch?profile_id=%s", str));
            Uri uri = Uri.parse(StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/profile.php?id=%s&v=info", str));
            C24750yX.A0C(uri);
            c45611zVA0f.A0C(context, uriA0G, uri, fbUserSession, C0RG.A0P);
        }
    }
}
