package p000X;

import java.util.List;

/* renamed from: X.500, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass500 implements InterfaceC161997i1 {
    public static final List A00 = AbstractC16250gj.A1H("pgpgin", "pgpgout", "pswpin", "pswpout", "pgfault", "pgmajfault");

    @Override // p000X.InterfaceC161997i1
    public /* bridge */ /* synthetic */ C7N1 B0N() {
        C106844zz c106844zz = new C106844zz();
        List list = A00;
        long[] jArr = new long[list.size()];
        if (AbstractC17930lJ.A02("/proc/vmstat", jArr, (String[]) list.toArray(new String[0]))) {
            c106844zz.A02 = jArr[list.indexOf("pgpgin")];
            c106844zz.A03 = jArr[list.indexOf("pgpgout")];
            c106844zz.A04 = jArr[list.indexOf("pswpin")];
            c106844zz.A05 = jArr[list.indexOf("pswpout")];
            c106844zz.A00 = jArr[list.indexOf("pgfault")];
            c106844zz.A01 = jArr[list.indexOf("pgmajfault")];
        }
        return c106844zz;
    }
}
