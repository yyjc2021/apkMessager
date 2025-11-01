package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.net.URISyntaxException;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.NMp */
/* loaded from: classes9.dex */
public abstract class AbstractC48714NMp {
    public static List A00;

    static {
        LinkedList linkedListA11 = C18N.A11();
        A00 = linkedListA11;
        linkedListA11.add(new LVG());
        linkedListA11.add(new LVF());
        linkedListA11.add(new C49126Nh9());
    }

    public static Intent A00(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Intent intentA00 = AbstractC23600vQ.A00(str);
            intentA00.addFlags(268435456);
            intentA00.addCategory(AbstractC93724aA.A00(122));
            intentA00.setComponent(null);
            intentA00.setSelector(null);
            return intentA00;
        } catch (URISyntaxException e) {
            C18960nH.A0J("BrowserContextHelper", "url passed in is invalid", e);
            return null;
        }
    }

    public static void A01(Intent intent, String str) {
        if (str == null) {
            return;
        }
        try {
            Uri uriA04 = C0C4.A04(str);
            String scheme = uriA04.getScheme();
            String authority = uriA04.getAuthority();
            if (scheme == null || authority == null) {
                return;
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("Referer", AbstractC10760Rg.A0k(scheme, "://", authority));
            intent.putExtra("com.android.browser.headers", bundleA0G);
        } catch (NullPointerException unused) {
        }
    }

    public static boolean A02(Context context, Intent intent) {
        if (context == null) {
            return false;
        }
        try {
            A01(intent, MNM.A00);
            AbstractC10200Or.A01(context, intent);
            return true;
        } catch (ActivityNotFoundException e) {
            C18960nH.A0J("BrowserContextHelper", "Failed to launch activity", e);
            return false;
        }
    }
}
