package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;

/* renamed from: X.9yX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209769yX {
    public static final String A00(FbUserSession fbUserSession) {
        B6B b6b;
        Context context;
        Resources resources;
        Configuration configuration;
        C40601pw c40601pw = (C40601pw) C1C7.A05(fbUserSession, 68132);
        C176878Pi c176878Pi = (C176878Pi) C1C7.A05(fbUserSession, 68446);
        C49W c49w = (C49W) C1C7.A05(fbUserSession, 65713);
        C8BY c8by = (C8BY) C1C7.A05(fbUserSession, 66419);
        if (c40601pw.A05()) {
            return "vch";
        }
        if (!c8by.A0v()) {
            return ((C40531pn) c49w).A0J ? "status_bar" : "background";
        }
        C4Z1 c4z1 = c176878Pi.A00;
        if (c4z1 == null || (b6b = ((InCallActivity) c4z1).A07) == null || (context = b6b.getContext()) == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return "full_screen_unknown_orientation";
        }
        int i = configuration.orientation;
        return Integer.valueOf(i) != null ? i == 2 ? "full_screen_landscape" : i == 1 ? "full_screen_portrait" : "full_screen_unknown_orientation" : "full_screen_unknown_orientation";
    }
}
