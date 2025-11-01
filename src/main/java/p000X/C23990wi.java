package p000X;

import com.facebook.profilo.provider.memory.MemoryAllocationProvider;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* renamed from: X.0wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23990wi extends Thread {
    public static final String __redex_internal_original_name = "DeallocationMonitor$ReferenceQueueThread";
    public ReferenceQueue A00;
    public volatile boolean A01;
    public final /* synthetic */ C24010wk A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23990wi(C24010wk c24010wk, ReferenceQueue referenceQueue, int i) {
        super(AbstractC10760Rg.A0V("RefQThread-", i));
        this.A02 = c24010wk;
        this.A01 = true;
        this.A00 = referenceQueue;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a A[PHI: r7
      0x002a: PHI (r7v3 int) = (r7v2 int), (r7v5 int) binds: [B:15:0x0028, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws InterruptedException, IllegalArgumentException {
        int i;
        int i2;
        Set set;
        ReferenceQueue referenceQueue;
        Reference referencePoll;
        C24010wk c24010wk = this.A02;
        long[] jArr = new long[32];
        Object[] objArr = new Reference[32];
        do {
            int i3 = 0;
            do {
                try {
                    referenceQueue = this.A00;
                    referencePoll = referenceQueue.poll();
                } catch (InterruptedException unused) {
                }
                if (referencePoll != null) {
                    try {
                        i = i3 + 1;
                        objArr[i3] = referencePoll;
                        i3 = i;
                    } catch (InterruptedException unused2) {
                    }
                } else if (i3 == 0) {
                    Reference referenceRemove = referenceQueue.remove(LocationComponentOptions.STALE_STATE_DELAY_MS);
                    if (referenceRemove != null) {
                        i = 1;
                        objArr[i3] = referenceRemove;
                    }
                } else if (i3 > 0) {
                    i2 = 0;
                    do {
                        jArr[i2] = AnonymousClass001.A07(((InterfaceC23970wg) objArr[i2]).AsF());
                        i2++;
                    } while (i2 < i3);
                    MemoryAllocationProvider.nativeRegisterDeallocation(jArr, i3);
                    set = c24010wk.A05;
                    synchronized (set) {
                        i = 0;
                        do {
                            set.remove(objArr[i]);
                            objArr[i] = null;
                            i++;
                        } while (i < i3);
                    }
                }
                i3 = i;
                if (i3 > 0) {
                }
            } while (i < 32);
            i2 = 0;
            do {
                jArr[i2] = AnonymousClass001.A07(((InterfaceC23970wg) objArr[i2]).AsF());
                i2++;
            } while (i2 < i3);
            MemoryAllocationProvider.nativeRegisterDeallocation(jArr, i3);
            set = c24010wk.A05;
            synchronized (set) {
            }
        } while (this.A01);
    }
}
