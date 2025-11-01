package p000X;

/* renamed from: X.4zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C106824zx implements InterfaceC161997i1 {
    public static final int[] A00 = {8224};

    @Override // p000X.InterfaceC161997i1
    public /* bridge */ /* synthetic */ C7N1 B0N() {
        C106814zw c106814zw = new C106814zw();
        long[] jArr = new long[1];
        int[] iArr = A00;
        if (AbstractC17930lJ.A01("/proc/self/oom_score", iArr, jArr)) {
            c106814zw.A00 = Long.valueOf(jArr[0]);
        }
        if (AbstractC17930lJ.A01("/proc/self/oom_score_adj", iArr, jArr)) {
            c106814zw.A01 = Long.valueOf(jArr[0]);
        }
        return c106814zw;
    }
}
