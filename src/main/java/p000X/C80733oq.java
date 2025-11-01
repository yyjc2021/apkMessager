package p000X;

import android.os.SystemClock;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.3oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80733oq implements InterfaceC24060wq {
    public static C80733oq A02;
    public static final int[] A03 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 32, 32};
    public long A00;
    public final LinkedList A01 = new LinkedList();

    @NeverInline
    public C80733oq() {
    }

    @Override // p000X.InterfaceC24060wq
    public synchronized Collection getDataPoints() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.A00;
        this.A00 = jUptimeMillis;
        long[] jArr = new long[2];
        AbstractC17930lJ.A01("/proc/self/stat", A03, jArr);
        C117225fA c117225fA = new C117225fA();
        c117225fA.A04 = jUptimeMillis;
        c117225fA.A03 = jArr[0];
        c117225fA.A00 = jArr[1] * 10;
        if (j >= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
            this.A01.clear();
        }
        LinkedList linkedList = this.A01;
        if (linkedList.size() > 0) {
            C117225fA c117225fA2 = (C117225fA) linkedList.getFirst();
            if (c117225fA2 == null) {
                Preconditions.checkNotNull(c117225fA2);
                throw C0RU.createAndThrow();
            }
            long j2 = jUptimeMillis - c117225fA2.A04;
            c117225fA.A01 = j2;
            long j3 = c117225fA.A00 - c117225fA2.A00;
            c117225fA.A02 = c117225fA.A03 - c117225fA2.A03;
            arrayList.add(new C10460Pt(C0G0.A0A, j2 <= 0 ? -1L : (j3 * 1000) / j2));
            C0G0 c0g0 = C0G0.A0c;
            long j4 = c117225fA.A01;
            arrayList.add(new C10460Pt(c0g0, j4 <= 0 ? -1L : (c117225fA.A02 * 1000) / j4));
            while (linkedList.size() > 20) {
                linkedList.removeLast();
            }
        }
        linkedList.addFirst(c117225fA);
        return arrayList;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ Map getIndexedDataPoints() {
        return null;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & 128) != 0;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean supportsIndexedDataPoints() {
        return false;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
        return AbstractC10450Ps.A00(enumC10440Pr, this, i);
    }
}
