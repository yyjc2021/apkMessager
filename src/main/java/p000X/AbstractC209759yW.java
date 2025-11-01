package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.9yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC209759yW {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C2MO c2moAdv;
        C24750yX.A0G(fbUserSession, 1);
        String string = null;
        if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
            return false;
        }
        if (threadSummary != null && (c2moAdv = threadSummary.Adv()) != null) {
            string = c2moAdv.toString();
        }
        return A01(string);
    }

    public static final boolean A01(String str) {
        if (EnumHelper.A00(str, C2MO.A0B) == C2MO.A04) {
            return C18N.A1X(C22937Au9.A01((C22937Au9) C272118f.A01(82551)), 36319171167927318L);
        }
        return false;
    }
}
