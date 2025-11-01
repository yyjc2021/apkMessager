package p000X;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MWK {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052 A[PHI: r2
      0x0052: PHI (r2v3 java.util.List) = (r2v2 java.util.List), (r2v4 java.util.List) binds: [B:15:0x0038, B:17:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        List list;
        if (this instanceof MCI) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
            return;
        }
        if (this instanceof MCJ) {
            MCJ mcj = (MCJ) this;
            if (th2 == th) {
                throw new IllegalArgumentException("Self suppression is not allowed.", th2);
            }
            C47994Mrk c47994Mrk = mcj.A00;
            ReferenceQueue referenceQueue = c47994Mrk.A00;
            while (true) {
                Reference referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    break;
                } else {
                    c47994Mrk.A01.remove(referencePoll);
                }
            }
            C50292OKn c50292OKn = new C50292OKn(th, null);
            int iIdentityHashCode = System.identityHashCode(th);
            c50292OKn.A00 = iIdentityHashCode;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ConcurrentHashMap concurrentHashMap = c47994Mrk.A01;
            List vector = (List) concurrentHashMap.get(c50292OKn);
            if (vector == null) {
                vector = new Vector(2);
                C50292OKn c50292OKn2 = new C50292OKn(th, referenceQueue);
                c50292OKn2.A00 = iIdentityHashCode;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list = (List) concurrentHashMap.putIfAbsent(c50292OKn2, vector);
                if (list == null) {
                    list = vector;
                }
            }
            list.add(th2);
        }
    }
}
