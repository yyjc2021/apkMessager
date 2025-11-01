package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1CA */
/* loaded from: classes2.dex */
public final class C1CA {
    public static volatile long A00 = -1;
    public static C1CC A01;
    public static C4CX A02;
    public static volatile InterfaceC17960lN A06;
    public static final ConcurrentHashMap A05 = new ConcurrentHashMap();
    public static final ConcurrentHashMap A04 = new ConcurrentHashMap();
    public static final Object A03 = new Object();

    /* JADX WARN: Removed duplicated region for block: B:42:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ConcurrentHashMap A00(ViewerContext viewerContext, String str) {
        ConcurrentHashMap concurrentHashMap;
        A01();
        if (A06 == null) {
            A06 = A01.A01;
        }
        long j = A00;
        if (j > 0) {
            long jNow = A06.now();
            if (viewerContext == ViewerContext.A01) {
                concurrentHashMap = A04;
                if (!concurrentHashMap.containsKey(str) || jNow >= j) {
                    concurrentHashMap = A05;
                }
            }
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(str);
        if (concurrentHashMap2 != null) {
            return concurrentHashMap2;
        }
        concurrentHashMap.putIfAbsent(str, new ConcurrentHashMap());
        Object obj = concurrentHashMap.get(str);
        if (obj != null) {
            return (ConcurrentHashMap) obj;
        }
        C0OO.A00(obj);
        throw C0RU.createAndThrow();
    }

    public static void A01() {
        if (A01 == null) {
            synchronized (A03) {
                if (A01 == null) {
                    A01 = new C1CC();
                }
            }
        }
    }
}
