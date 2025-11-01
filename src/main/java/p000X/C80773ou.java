package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.3ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80773ou implements InterfaceC24060wq {
    @Override // p000X.InterfaceC24060wq
    public Collection getDataPoints() {
        boolean z;
        long j = 0;
        long j2 = 0;
        int[] iArr = C0Pu.A01;
        long[] jArr = new long[2];
        if (AbstractC17930lJ.A01(AbstractC10760Rg.A0k("/proc/", "self", "/statm"), C0Pu.A01, jArr)) {
            long j3 = jArr[0];
            long j4 = C0Pu.A00;
            j2 = j3 * j4;
            j = (j3 - jArr[1]) * j4;
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(new C10460Pt(C0G0.A0F, j));
            arrayList.add(new C10460Pt(C0G0.A0G, j2));
        }
        return arrayList;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ Map getIndexedDataPoints() {
        return null;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & 1024) != 0;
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
