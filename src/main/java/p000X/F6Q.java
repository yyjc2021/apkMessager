package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class F6Q extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;

    public static HashMap A00(H47 h47) {
        HashMap mapA0w = AnonymousClass001.A0w();
        for (C35765H1h c35765H1h : h47.newPinnedMessages) {
            mapA0w.put(c35765H1h.messageId, new PinnedMessageMetadata(null, c35765H1h.timestampMS.longValue()));
        }
        Iterator it = h47.removedPinnedMessages.iterator();
        while (it.hasNext()) {
            mapA0w.put(((C35732H0a) it.next()).messageId, null);
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "thread_summary");
        if (threadSummaryA0o != null) {
            HashMap mapA00 = A00((H47) C32393FEv.A00((C32393FEv) c34199GCc.A02, 110));
            FbUserSession fbUserSession = this.A00;
            C101144ns c101144ns = (C101144ns) C1C7.A04(fbUserSession, 100319);
            ThreadKey threadKey = threadSummaryA0o.A0i;
            C101074nl c101074nl = c101144ns.A03;
            C101074nl.A0H(c101074nl.A0A, c101074nl, c101074nl.BJ1(threadKey), mapA00);
            C101074nl.A0H(c101074nl.A0B, c101074nl, c101074nl.BJ2(threadKey), mapA00);
            C34589Gc0.A00(threadKey, ECK.A0c(fbUserSession));
        }
    }
}
