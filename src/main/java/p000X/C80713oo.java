package p000X;

import com.facebook.analytics.memory.AddressSpace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.3oo */
/* loaded from: classes3.dex */
public final class C80713oo implements InterfaceC24060wq {
    public static final long A01 = AbstractC08580Fz.A00() / 1024;
    public static final int[] A02 = {8224, 32, 32};
    public final boolean A00;

    public C80713oo(boolean z) {
        this.A00 = z;
    }

    @Override // p000X.InterfaceC24060wq
    public Collection getDataPoints() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new C10460Pt(C0G0.A05, !this.A00 ? AddressSpace.getLargestChunkKb() : -1L));
        C0G0 c0g0 = C0G0.A08;
        long[] jArr = new long[1];
        AbstractC17930lJ.A01("/proc/self/statm", A02, jArr);
        arrayList.add(new C10460Pt(c0g0, jArr[0] * A01));
        return arrayList;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ Map getIndexedDataPoints() {
        return null;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & 8) != 0;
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
