package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.endtoend.EndToEnd;

/* loaded from: classes7.dex */
public final class GEJ {
    public static boolean A00(Context context, Intent intent) {
        Intent intent2;
        C061604x c061604x = new C061604x();
        c061604x.A01();
        c061604x.A04("FACEBOOK_REACT_NATIVE_MODULE");
        c061604x.A04("FACEBOOK_NOTIFICATION_MODULE");
        c061604x.A04("FACEBOOK_PAGES_URI_MODULE");
        c061604x.A04("FACEBOOK_NT_URI_MODULE");
        c061604x.A04("FACEBOOK_PROFILE_PROMPT_MODULE");
        c061604x.A04("FACEBOOK_PROFILE_SWITCH_MODULE");
        c061604x.A04("FACEBOOK_BLOKS_URI_BRIDGE_MODULE");
        c061604x.A04("FACEBOOK_SHOPS_BLOKS_BRIDGE_MODULE");
        c061604x.A04("FACEBOOK_PAY_URI_MODULE");
        c061604x.A04(AbstractC76793hO.A00(296));
        c061604x.A04("FACEBOOK_BOOKMARK_MODULE");
        c061604x.A04("FACEBOOK_CLOSE_FRIENDS_LIST_MANAGEMENT_URI");
        c061604x.A04("MESSENGER_QP_PLATFORM_BLOKS_MESSENGER_REQUEST");
        c061604x.A04("FACEBOOK_QUICKSILVER_MODULE");
        c061604x.A04("FACEBOOK_GAMING_DMA");
        c061604x.A04("FACEBOOK_SEARCH_MODULE");
        c061604x.A04("FACEBOOK_EBM_CONTAINER");
        c061604x.A04("MESSENGER_BLOKS_URI_MODULE");
        c061604x.A04("FACEBOOK_WAIST_BLOKS_URI");
        C061704y c061704yA00 = c061604x.A00();
        if (!c061704yA00.A04(context, intent, null)) {
            C061604x c061604x2 = new C061604x();
            c061604x2.A01();
            if ((!c061604x2.A00().A04(context, intent, null) || !intent.hasExtra("extra_source_intent") || (intent2 = (Intent) intent.getParcelableExtra("extra_source_intent")) == null || !c061704yA00.A04(context, intent2, null)) && !EndToEnd.isRunningEndToEndTest()) {
                return false;
            }
        }
        return true;
    }
}
