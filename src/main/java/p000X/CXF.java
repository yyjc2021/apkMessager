package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes6.dex */
public final class CXF {
    public FbUserSession A00;
    public C273418w A01;
    public C112695Px A02;
    public Map A03;
    public ReentrantReadWriteLock A04;

    public final void A00(User user) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.A04;
        reentrantReadWriteLock.readLock().lock();
        Map map = this.A03;
        String str = user.A17;
        BTN btn = (BTN) map.get(str);
        reentrantReadWriteLock.readLock().unlock();
        if (btn == null || btn.A00 == null) {
            if (btn == null || !btn.A01) {
                SettableFuture settableFutureA04 = this.A02.A04(this.A00, user, false);
                reentrantReadWriteLock.writeLock().lock();
                try {
                    map.put(str, new BTN(10, (Object) null, true));
                    AnonymousClass001.A1L(reentrantReadWriteLock);
                    C273418w.A0J(this.A01, new C28533DcN(user, this, 21), settableFutureA04);
                } catch (Throwable th) {
                    AnonymousClass001.A1L(reentrantReadWriteLock);
                    throw th;
                }
            }
        }
    }
}
