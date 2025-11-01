package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;

/* renamed from: X.G8f */
/* loaded from: classes7.dex */
public final class C34128G8f {
    public final C273418w A00 = C273318u.A00(98361);

    public final void A00(Context context, FbUserSession fbUserSession, LifeEvent lifeEvent, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (AbstractC34275GFy.A00(lifeEvent.A00) == AbstractC22357AkI.A1Z(context)) {
            ((C45611zV) C273418w.A0D(this.A00)).A0C(context, AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(AbstractC10760Rg.A0k(C33651cP.A0i, "?a={\"analytics_module\":\"birthday_center\",\"title\":\"Birthdays\",\"hide-search-field\":true,\"custom-qpl-marker-id\":47251457,\"pull-to-refresh-enabled\":true}&p=nt/birthday_center", "&q={\"tracking\":{\"notif_id\":,\"notif_type\":\"birthday_reminder\",\"client\":\"android\"},\"referrer\":\"notifications\"}&b=[]"))), Uri.parse("https://m.facebook.com/events/birthdays"), fbUserSession, C0RG.A0G);
            return;
        }
        String str2 = lifeEvent.A06;
        String str3 = lifeEvent.A05;
        C45611zV c45611zV = (C45611zV) C273418w.A0D(this.A00);
        Integer num = C0RG.A0G;
        Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(C33651cP.A0g, str2, str));
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("https://m.facebook.com/", str3));
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c45611zV.A0C(context, uriA0G, uriA04, fbUserSession, num);
    }
}
