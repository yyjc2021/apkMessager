package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* renamed from: X.1U6 */
/* loaded from: classes2.dex */
public final class C1U6 extends AbstractC882549g implements Callable {
    public static final Object A03 = Future.class;
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A02;

    public C1U6() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A01 = new C27801Bb(contextA00, 131196);
        this.A02 = new C271918d(65773);
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return ((C1U3) this.A02.get()).A01(this);
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(final QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        return quickEventImpl.A0C != null ? C1FJ.A01 : ((C1U3) this.A02.get()).A00(new InterfaceC162747jI() { // from class: X.5iw
            @Override // p000X.InterfaceC162747jI
            public final void ANK(Object obj3, Object obj4) {
                QuickEventImpl quickEventImpl2 = quickEventImpl;
                C1U8 c1u8 = (C1U8) obj3;
                C1U8 c1u82 = (C1U8) obj4;
                if (c1u82 != null) {
                    C0EF c0efB04 = quickEventImpl2.B04();
                    ActivityManager.MemoryInfo memoryInfo = c1u82.A02;
                    long j = memoryInfo.availMem;
                    c0efB04.A03("avail_mem", j);
                    quickEventImpl2.B04().A03("low_mem", memoryInfo.threshold);
                    quickEventImpl2.B04().A03("total_mem", memoryInfo.totalMem);
                    if (c1u8 != null) {
                        C0EF c0efB042 = quickEventImpl2.B04();
                        ActivityManager.MemoryInfo memoryInfo2 = c1u8.A02;
                        c0efB042.A03("avail_mem_delta", memoryInfo2.availMem - j);
                        C0EF c0efB043 = quickEventImpl2.B04();
                        long j2 = c1u82.A00;
                        long j3 = c1u8.A00;
                        c0efB043.A03("java_heap_used", j2 - j3);
                        C0EF c0efB044 = quickEventImpl2.B04();
                        long j4 = c1u82.A01;
                        long j5 = c1u8.A01;
                        c0efB044.A03("native_heap_used", j4 - j5);
                        quickEventImpl2.B04().A03("java_heap_at_start", j3);
                        quickEventImpl2.B04().A03("native_heap_at_start", j5);
                        quickEventImpl2.B04().A06("is_low_memory", Boolean.valueOf(memoryInfo2.lowMemory));
                    }
                }
            }
        }, (ListenableFuture) obj, (ListenableFuture) obj2);
    }

    @Override // p000X.C4J1
    public String B84() {
        return "memory_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 5;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return Future.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        ActivityManager activityManager = (ActivityManager) this.A01.get();
        C1U7 c1u7 = C1U7.A00;
        C24750yX.A0G(activityManager, 0);
        C24750yX.A0G(c1u7, 1);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return new C1U8(memoryInfo, Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory(), Debug.getNativeHeapAllocatedSize());
    }
}
