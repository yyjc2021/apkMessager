package p000X;

import android.content.Context;
import android.os.Process;
import com.facebook.inject.FbInjector;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2jR */
/* loaded from: classes2.dex */
public final class C58352jR {
    public final Map A00;
    public final boolean A01;
    public final boolean A02;
    public final C58362jS A03;
    public final Object A04;

    public C58352jR(boolean z) {
        this.A04 = new Object();
        this.A03 = new C58362jS();
        this.A00 = new HashMap(8);
        this.A01 = z;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0G(contextA00, 0);
        this.A02 = C16320gt.A01(contextA00).A8i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0043, code lost:
    
        r2 = r3.A03;
        r1 = android.os.Process.getThreadPriority(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0049, code lost:
    
        if (r1 <= r6) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x004d, code lost:
    
        if (r1 == r3.A00) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x004f, code lost:
    
        r3.A02 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0051, code lost:
    
        p000X.AbstractC13400bm.A01(r2, r6, 1340386566);
        r3.A00 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0060, code lost:
    
        r4.lock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0063, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        Map map;
        int iMyTid = Process.myTid();
        int threadPriority = Process.getThreadPriority(iMyTid);
        Object obj = this.A04;
        synchronized (obj) {
            Thread threadCurrentThread = Thread.currentThread();
            map = this.A00;
            C58372jT c58372jT = (C58372jT) map.get(threadCurrentThread);
            if (c58372jT != null) {
                c58372jT.A01++;
            } else {
                map.put(threadCurrentThread, new C58372jT(iMyTid, threadPriority, this.A01));
            }
        }
        while (true) {
            C58362jS c58362jS = this.A03;
            if (!c58362jS.tryLock()) {
                synchronized (obj) {
                    Thread owner = c58362jS.getOwner();
                    if (owner != null && (r3 = (C58372jT) map.get(owner)) != null) {
                        break;
                    }
                }
            } else {
                return;
            }
        }
    }

    public void A01() {
        C58362jS c58362jS = this.A03;
        if (!c58362jS.isHeldByCurrentThread()) {
            throw AnonymousClass001.A0P("Cannot unlock since this thread does not hold a lock currently");
        }
        synchronized (this.A04) {
            Thread threadCurrentThread = Thread.currentThread();
            Map map = this.A00;
            C58372jT c58372jT = (C58372jT) map.get(threadCurrentThread);
            if (c58372jT != null) {
                int i = c58372jT.A01 - 1;
                c58372jT.A01 = i;
                if (i == (!c58372jT.A04 ? 1 : 0)) {
                    map.remove(threadCurrentThread);
                }
                int i2 = c58372jT.A03;
                int threadPriority = Process.getThreadPriority(i2);
                if (c58372jT.A00 == threadPriority && (!this.A02 || threadPriority != c58372jT.A02)) {
                    AbstractC13400bm.A01(i2, c58372jT.A02, -1619289896);
                }
            }
            c58362jS.unlock();
        }
    }

    public C58352jR() {
        this(false);
    }
}
