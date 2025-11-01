package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.3or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80743or implements InterfaceC24060wq {
    public static final int[] A00 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    @Override // p000X.InterfaceC24060wq
    public synchronized Collection getDataPoints() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        long[] jArr = new long[1];
        AbstractC17930lJ.A01("/proc/self/stat", A00, jArr);
        arrayList.add(new C10460Pt(C0G0.A18, jArr[0]));
        return arrayList;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ Map getIndexedDataPoints() {
        return null;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & 2) != 0;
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
