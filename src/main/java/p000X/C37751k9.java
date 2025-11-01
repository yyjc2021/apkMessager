package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.1k9 */
/* loaded from: classes2.dex */
public final class C37751k9 {
    public final C273418w A00;
    public final C273418w A01;
    public final ConcurrentMap A02;

    public C37751k9(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = C273518x.A00(16398);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 16681);
        this.A02 = new ConcurrentHashMap();
        C37761kA c37761kA = (C37761kA) this.A00.A00.get();
        synchronized (c37761kA) {
            c37761kA.A06.add(this);
        }
    }

    public LiveData A00(ThreadKey threadKey, String str) {
        Object objPutIfAbsent;
        C61652qu c61652qu = new C61652qu(str, threadKey != null ? Long.valueOf(threadKey.A01) : null);
        ConcurrentMap concurrentMap = this.A02;
        Object c37791kD = concurrentMap.get(c61652qu);
        if (c37791kD == null && (objPutIfAbsent = concurrentMap.putIfAbsent(c61652qu, (c37791kD = new C37791kD()))) != null) {
            c37791kD = objPutIfAbsent;
        }
        return (LiveData) c37791kD;
    }
}
