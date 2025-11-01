package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Collection;
import java.util.Deque;
import java.util.concurrent.locks.Lock;

/* renamed from: X.8bH */
/* loaded from: classes5.dex */
public final class C179038bH {
    public final InterfaceC12750aj A00;
    public final C179048bI A01;

    public C179038bH(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = (C179048bI) C1C7.A02(null, fbUserSession, 115224);
        this.A00 = C179058bJ.A00;
    }

    public final HashMultimap A00(Message message) {
        C24750yX.A0G(message, 1);
        ImmutableMultimap immutableMultimap = message.A00().A01;
        HashMultimap hashMultimap = new HashMultimap(immutableMultimap);
        Object obj = this.A00.get();
        C4GG c4ggA0e = C18N.A0e(immutableMultimap.A01.keySet());
        while (c4ggA0e.hasNext()) {
            Collection collectionAWR = hashMultimap.AWR(c4ggA0e.next());
            C24750yX.A0C(collectionAWR);
            if (collectionAWR.remove(obj)) {
                break;
            }
        }
        return hashMultimap;
    }

    public final C4G6 A01(FbUserSession fbUserSession, Message message) {
        C199489bn c199489bn;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(message, 1);
        C179048bI c179048bI = this.A01;
        String str = message.A1f;
        String str2 = null;
        if (str != null) {
            Lock lock = C179048bI.A00(c179048bI, str).readLock();
            lock.lock();
            try {
                Deque deque = (Deque) c179048bI.A00.get(str);
                if (deque != null && (c199489bn = (C199489bn) deque.peekLast()) != null) {
                    str2 = c199489bn.A00;
                }
                if (str2 != null) {
                    HashMultimap hashMultimapA00 = A00(message);
                    if (!str2.equals("")) {
                        hashMultimapA00.Cjv(str2, this.A00.get());
                    }
                    return hashMultimapA00;
                }
            } finally {
                lock.unlock();
            }
        }
        ImmutableMultimap immutableMultimap = message.A00().A01;
        C24750yX.A0C(immutableMultimap);
        return immutableMultimap;
    }
}
