package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GSU {
    public final C273418w A00 = C273318u.A00(100605);
    public final C273418w A01 = C273318u.A00(100604);
    public final C273418w A02 = C273318u.A00(100608);

    public static final GBl A00(GSU gsu) {
        return (GBl) C273418w.A0D(gsu.A01);
    }

    public static Long A01(FbUserSession fbUserSession, ThreadKey threadKey, GSU gsu) {
        return Long.valueOf(A00(gsu).A00(fbUserSession, threadKey).mValue);
    }

    public static String A02(AbstractC09640Lv abstractC09640Lv, ThreadKey threadKey) {
        abstractC09640Lv.A07("id", A03(threadKey));
        return "id";
    }

    public static final String A03(ThreadKey threadKey) {
        if (threadKey == null) {
            return "";
        }
        if (threadKey.A15()) {
            return "-1";
        }
        String strA0g = C18O.A0g(threadKey);
        return strA0g == null ? "" : strA0g;
    }

    public static final void A04(GSU gsu) {
        C273418w.A0G(gsu.A02);
    }
}
