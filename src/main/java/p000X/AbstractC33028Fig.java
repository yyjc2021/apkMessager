package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.Fig, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33028Fig {
    public static final SettableFuture A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        long jA0w;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        C52742Wq c52742Wq = (C52742Wq) C1C7.A02(null, fbUserSession, 65699);
        C48272Au c48272Au = (C48272Au) C272118f.A01(68574);
        if (C2TH.A04(threadSummary)) {
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            jA0w = threadKey.A04;
        } else {
            ThreadKey threadKey2 = threadSummary.A0i;
            if ((threadKey2 != null ? threadKey2.A06 : null) != C2M9.A0C) {
                threadKey2 = threadSummary.A0g;
                if (threadKey2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            } else if (threadKey2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            jA0w = threadKey2.A0w();
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        try {
            C24750yX.A0F(c52742Wq.A01(new ECr(settableFutureA0f, 14), c48272Au.A00("353464328990974"), jA0w));
            return settableFutureA0f;
        } catch (InterruptedException e) {
            e = e;
            str = "InterruptedException while fetching community size.";
            C18960nH.A0Q("ChannelInviteUtils", e, str);
            return settableFutureA0f;
        } catch (ExecutionException e2) {
            e = e2;
            str = "ExecutionException while fetching community size.";
            C18960nH.A0Q("ChannelInviteUtils", e, str);
            return settableFutureA0f;
        }
    }
}
