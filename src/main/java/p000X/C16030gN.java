package p000X;

import android.os.Process;
import android.os.SystemClock;
import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0gN */
/* loaded from: classes.dex */
public final class C16030gN extends AbstractRunnableC16000gK {
    public static final String __redex_internal_original_name = "AppInitScheduler$DependantRunnable";
    public int A00;
    public final int A01;
    public final InterfaceC16080gS A02;
    public final String A03;
    public final boolean A04;
    public final int[] A05;
    public volatile long A06;
    public volatile long A07;
    public volatile Thread A08;
    public volatile boolean A09;
    public final /* synthetic */ C16130gX A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16030gN(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, String str, int[] iArr, int i, int i2, boolean z) {
        super(i2);
        this.A0A = c16130gX;
        this.A02 = interfaceC16080gS;
        this.A01 = i;
        this.A03 = str;
        this.A04 = z;
        this.A05 = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = this.A04;
        if (z) {
            try {
                AbstractC13400bm.A00(-7, -1229856549);
            } catch (IllegalArgumentException | SecurityException unused) {
            }
        }
        try {
            if (AbstractC16190gd.A02) {
                AbstractC24410xi.A00();
            }
            this.A06 = SystemClock.uptimeMillis();
            this.A07 = Process.myTid();
            this.A08 = Thread.currentThread();
            C16130gX c16130gX = this.A0A;
            ReentrantLock reentrantLock = c16130gX.A0C;
            reentrantLock.lock();
            try {
                C0SN c0sn = c16130gX.A00;
                c0sn.add(this);
                reentrantLock.unlock();
                ThreadLocal threadLocal = c16130gX.A05;
                String str = this.A03;
                threadLocal.set(str);
                try {
                    String str2 = c16130gX.A03;
                    C18960nH.A0O(str2, "Running %s%s", str, z ? " [*]" : "");
                    C14460dd c14460ddA00 = c16130gX.A02.A00(AbstractC10760Rg.A0Z("AppInit_", str));
                    try {
                        InterfaceC16080gS interfaceC16080gS = this.A02;
                        int i = this.A01;
                        interfaceC16080gS.BUo(i);
                        c14460ddA00.close();
                        threadLocal.set(null);
                        C18960nH.A0O(str2, "  Finished %s in %dms", str, Long.valueOf(SystemClock.uptimeMillis() - this.A06));
                        reentrantLock.lock();
                        c0sn.remove(this);
                        reentrantLock.unlock();
                        this.A08 = null;
                        ArrayList arrayList = new ArrayList();
                        ReentrantLock reentrantLock2 = c16130gX.A0D;
                        reentrantLock2.lock();
                        try {
                            C0SJ c0sj = c16130gX.A01;
                            Integer numValueOf = Integer.valueOf(i);
                            C16110gV c16110gV = (C16110gV) c0sj.get(numValueOf);
                            if (c16110gV == null) {
                                c16110gV = new C16110gV();
                                c0sj.put(numValueOf, c16110gV);
                            }
                            c16110gV.A01 = true;
                            ArrayList arrayList2 = c16110gV.A00;
                            if (arrayList2 != null) {
                                int size = arrayList2.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    Object obj = arrayList2.get(i2);
                                    C24750yX.A0C(obj);
                                    C16030gN c16030gN = (C16030gN) obj;
                                    c16030gN.A00--;
                                    if (c16030gN.A00 == 0) {
                                        C18960nH.A0O(c16130gX.A04, "  Executing %d:%s", Integer.valueOf(c16030gN.A01), c16030gN.A03);
                                        arrayList.add(c16030gN);
                                    }
                                }
                                c16110gV.A00 = null;
                            }
                            reentrantLock2.unlock();
                            int size2 = arrayList.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                c16130gX.A07.execute((Runnable) arrayList.get(i3));
                            }
                            if (c16130gX.A0A.decrementAndGet() == 0) {
                                C18960nH.A0F(c16130gX.A04, "Pending tasks reached zero, maybe shutting down\u2026");
                                C16130gX.A00(c16130gX);
                            }
                            if (z) {
                                try {
                                    AbstractC13400bm.A00(0, -1229856549);
                                } catch (IllegalArgumentException | SecurityException unused2) {
                                }
                            }
                        } catch (Throwable th) {
                            reentrantLock2.unlock();
                            throw th;
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(c16130gX.A0B, null, str);
                        C18960nH.A0K(c16130gX.A03, "Exception in %s", th2, str);
                        throw th2;
                    } catch (Throwable th3) {
                        threadLocal.set(null);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                reentrantLock.unlock();
                throw th4;
            }
        } catch (Throwable th5) {
            if (z) {
                try {
                    AbstractC13400bm.A00(0, -1229856549);
                } catch (IllegalArgumentException | SecurityException unused3) {
                }
            }
            throw th5;
        }
    }
}
