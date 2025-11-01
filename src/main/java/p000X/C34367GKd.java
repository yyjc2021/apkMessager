package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.user.model.User;

/* renamed from: X.GKd */
/* loaded from: classes7.dex */
public final class C34367GKd {
    public static final void A00(Context context, Uri uri, FbUserSession fbUserSession, boolean z) {
        C10E c10eA06;
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        boolean zA1X = C18N.A1X(C1CO.A08(), 2342155948384131207L);
        String strA00 = AbstractC22351AkC.A00(548);
        if (zA1X) {
            if (!(context instanceof Activity)) {
                intent.addFlags(268468224);
            }
            C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
            Integer num = C0RG.A08;
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA00);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C24750yX.A0G(num, 1);
            C45611zV.A05(context, intent, uri, uriA04, fbUserSession, c45611zVA0f, num, null);
            return;
        }
        if (z && !(context instanceof Activity)) {
            intent.addFlags(268468224);
        }
        if (GPM.A01(context, intent)) {
            c10eA06 = C09a.A00().A0E();
        } else {
            intent = AbstractC76803hP.A03();
            intent.setAction("android.intent.action.VIEW");
            AbstractC93734aB.A1H(intent, strA00);
            if (z && !(context instanceof Activity)) {
                intent.addFlags(268468224);
            }
            c10eA06 = C09a.A00().A06();
        }
        c10eA06.A0B(context, intent);
    }

    public final void A01(Context context, FbUserSession fbUserSession, User user, Integer num) {
        String str;
        C18P.A1J(context, num);
        String str2 = C33651cP.A0k;
        String str3 = user.A17;
        switch (num.intValue()) {
            case 0:
                str = "MESSENGER_THREAD_SETTINGS";
                break;
            case 1:
                str = "MESSENGER_CONTACT_ROW_MENU";
                break;
            default:
                str = "MESSENGER_THREAD_PENDING_CONNECTIONS_BANNER";
                break;
        }
        A00(context, AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(str2, str3, str)), fbUserSession, false);
    }

    public final void A02(Context context, FbUserSession fbUserSession, Integer num, String str, long j) {
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, context, num, str);
        Long lValueOf = Long.valueOf(j);
        switch (num.intValue()) {
            case 0:
                str2 = "MESSENGER_THREAD_SETTINGS";
                break;
            case 1:
                str2 = "MESSENGER_CONTACT_ROW_MENU";
                break;
            default:
                str2 = "MESSENGER_THREAD_PENDING_CONNECTIONS_BANNER";
                break;
        }
        A00(context, AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(str, lValueOf, str2)), fbUserSession, true);
    }
}
