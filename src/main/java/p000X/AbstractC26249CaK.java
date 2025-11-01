package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.CaK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26249CaK {
    public static final void A00(Context context, FbUserSession fbUserSession, String str, String str2, String str3) {
        String str4;
        AbstractC93754aD.A1K(context, fbUserSession);
        C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
        if (str3 == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String str5 = C33651cP.A1C;
            if (str != null) {
                sbA0k.append(str5);
                sbA0k.append("ai_character_drafts?persona_id=");
                sbA0k.append(str);
                sbA0k.append("&entry_point=msgr_ai_character_content_settings&profile_id=");
                sbA0k.append(str2);
                str4 = "&?force_aic_app_switch=1";
            } else {
                sbA0k.append(str5);
                str4 = "ai_character_drafts?entry_point=ai_character_content_settings";
            }
            str3 = AnonymousClass001.A0e(str4, sbA0k);
        }
        Uri uriA0G = AbstractC93734aB.A0G(str3);
        Uri uri = Uri.parse(StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/profile.php?id=%s&v=info", str2));
        C24750yX.A0C(uri);
        c45611zVA0f.A0C(context, uriA0G, uri, fbUserSession, C0RG.A0Q);
    }
}
