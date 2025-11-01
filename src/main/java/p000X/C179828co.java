package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.gson.JsonObject;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.8co */
/* loaded from: classes5.dex */
public final class C179828co {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ConcurrentLinkedQueue A03;

    public C179828co(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = C273518x.A00(131160);
        this.A01 = C273518x.A00(65727);
        this.A03 = new ConcurrentLinkedQueue();
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68365);
    }

    public static final void A00(C179828co c179828co, String str) {
        ConcurrentLinkedQueue concurrentLinkedQueue = c179828co.A03;
        synchronized (concurrentLinkedQueue) {
            concurrentLinkedQueue.add(str);
            if (concurrentLinkedQueue.size() > 50) {
                concurrentLinkedQueue.remove();
            }
        }
    }

    public final void A01(ThreadKey threadKey, String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("event", "forceUpdateMessageListUI");
        jsonObject.addProperty("reason", str);
        jsonObject.addProperty("thread_key", threadKey != null ? threadKey.toString() : null);
        jsonObject.addProperty("timestampMS", Long.valueOf(((InterfaceC17960lN) this.A00.A00.get()).now()));
        String string = jsonObject.toString();
        C24750yX.A0C(string);
        A00(this, string);
    }
}
