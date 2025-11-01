package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HgH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36967HgH {
    public static HTZ A00(HYP hyp, InterfaceC44379Kvh interfaceC44379Kvh) {
        HTZ htz;
        if (hyp.A07 != null) {
            htz = hyp.A06;
        } else {
            C36651Hb0 c36651Hb0 = hyp.A05;
            if (c36651Hb0 == null) {
                return null;
            }
            htz = c36651Hb0.A01;
        }
        if (htz != null) {
            return A01(htz, interfaceC44379Kvh, 0);
        }
        return null;
    }

    @NeverInline
    public static HTZ A01(HTZ htz, InterfaceC44379Kvh interfaceC44379Kvh, int i) {
        C36942Hfs c36942Hfs = new C36942Hfs(interfaceC44379Kvh);
        C36845HeF.A00(htz, c36942Hfs, i);
        return c36942Hfs.A00;
    }
}
