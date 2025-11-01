package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public final class QX1 {
    public static final List A05 = AbstractC16250gj.A1H(596717960, 977677482);
    public C1P1 A00;
    public QuickPerformanceLogger A01;
    public HashMap A02;
    public ConcurrentHashMap A03;
    public ReentrantLock A04;

    public static final void A00(QX1 qx1, String str, String str2, long j) {
        C24750yX.A0I(str, str2);
        qx1.A02.get(str);
        C23950BSn c23950BSn = new C23950BSn("video", str, str2, j, 3);
        ReentrantLock reentrantLock = qx1.A04;
        reentrantLock.lock();
        try {
            qx1.A00.A04(c23950BSn);
        } finally {
            reentrantLock.unlock();
        }
    }
}
