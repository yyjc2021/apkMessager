package p000X;

import java.util.List;

/* renamed from: X.4zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C106764zr implements InterfaceC161997i1 {
    public static final List A00 = AbstractC16250gj.A1H("VmHWM:", "VmRSS:", "VmData:", "VmLib:", "Threads:");

    @Override // p000X.InterfaceC161997i1
    public /* bridge */ /* synthetic */ C7N1 B0N() {
        C106754zq c106754zq = new C106754zq();
        List list = A00;
        long[] jArr = new long[list.size()];
        AbstractC17930lJ.A02("/proc/self/status", jArr, (String[]) list.toArray(new String[0]));
        c106754zq.A02 = jArr[list.indexOf("VmHWM:")];
        c106754zq.A04 = jArr[list.indexOf("VmRSS:")];
        c106754zq.A01 = jArr[list.indexOf("VmData:")];
        c106754zq.A03 = jArr[list.indexOf("VmLib:")];
        c106754zq.A00 = jArr[list.indexOf("Threads:")];
        return c106754zq;
    }
}
