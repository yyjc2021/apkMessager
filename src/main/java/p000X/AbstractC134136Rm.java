package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC134136Rm {
    public static final EnumC134146Rn A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C118965iu c118965iu = (C118965iu) AbstractC272018e.A05(131613);
        ThreadKey threadKey = threadSummary.A0i;
        return threadKey.A15() ? c118965iu.A00(fbUserSession, threadKey.A01) : c118965iu.A01(fbUserSession, threadKey.A0w());
    }
}
