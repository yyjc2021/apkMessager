package p000X;

import java.net.Proxy;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes10.dex */
public final class QOO {
    public static final Executor A06;
    public int A00;
    public long A01;
    public Runnable A02;
    public Deque A03;
    public C53423QGq A04;
    public boolean A05;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = AbstractC54088QoN.A07;
        A06 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new RYM("OkHttp ConnectionPool", true));
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0006, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0006, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0006, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0077, code lost:
    
        if (r12.A04 != p000X.C55040RYd.A00) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x007d, code lost:
    
        if (r3.A02(r4) == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x007f, code lost:
    
        r12.A07.A01(r2, r3.A08.A01);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(List list, C52883Pv5 c52883Pv5, QSD qsd, boolean z) {
        for (C55484Rie c55484Rie : this.A03) {
            if (!z || c55484Rie.A0C != null) {
                if (c55484Rie.A07.size() < c55484Rie.A00 && !c55484Rie.A0F && c55484Rie.A0A.A02.A00(c52883Pv5)) {
                    C54056QnG c54056QnG = c52883Pv5.A09;
                    String str = c54056QnG.A02;
                    if (!str.equals(c55484Rie.A0A.A02.A09.A02)) {
                        if (c55484Rie.A0C != null && list != null) {
                            int size = list.size();
                            int i = 0;
                            while (true) {
                                if (i < size) {
                                    C52861Puh c52861Puh = (C52861Puh) list.get(i);
                                    Proxy.Type type = c52861Puh.A01.type();
                                    Proxy.Type type2 = Proxy.Type.DIRECT;
                                    if (type == type2) {
                                        C52861Puh c52861Puh2 = c55484Rie.A0A;
                                        if (c52861Puh2.A01.type() == type2 && c52861Puh2.A00.equals(c52861Puh.A00)) {
                                            break;
                                        }
                                    }
                                    try {
                                        i++;
                                    } catch (SSLPeerUnverifiedException unused) {
                                    }
                                }
                            }
                        }
                    }
                    qsd.A06(c55484Rie);
                    return true;
                }
            }
        }
        return false;
    }
}
