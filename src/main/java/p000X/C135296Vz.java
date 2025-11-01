package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;

/* renamed from: X.6Vz */
/* loaded from: classes4.dex */
public final class C135296Vz {
    public final C273418w A00 = C273318u.A00(68277);

    public static final String A00(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey) {
        C1072752b c1072752b = (C1072752b) C1C7.A05(fbUserSession, 49244);
        switch (enumC113335Tj.ordinal()) {
            case 0:
                return c1072752b.A02(threadKey) == null ? "unknown_thread_type" : "one_on_one_thread";
            case 1:
                return "page_thread";
            case 3:
                return ECE.A00(164);
            case 14:
                return "tincan_disappearing";
            case 17:
                return threadKey.A1L() ? "group_thread_message_request" : "one_on_one_thread_message_request";
            case 19:
                return threadKey.A1L() ? "group_thread_filtered_request" : "one_on_one_thread_filtered_request";
            case 47:
                return "montage_thread";
            default:
                return enumC113335Tj.serverLocation;
        }
    }

    public final boolean A01(FbUserSession fbUserSession, String str) {
        UserKey userKeyA0a = C18N.A0a(str);
        C273418w.A0G(this.A00);
        return C5UL.A00(fbUserSession, userKeyA0a);
    }
}
