package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class PM7 extends PM8 {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public PM7(C132756Mc c132756Mc, PMC pmc, String str, String str2, List list, List list2, List list3, List list4, long j) {
        String strA00 = AbstractC51090Ojr.A00(c132756Mc.A0Z, j, c132756Mc.A0Y);
        long j2 = pmc.A00;
        super(c132756Mc, pmc, strA00, str, str2, list, list2, list3, list4, j, j2);
        this.A03 = j2;
        this.A05 = pmc.A05;
        this.A06 = pmc.A06;
        this.A04 = pmc.A01;
        this.A02 = pmc.A04;
        this.A00 = pmc.A02;
        this.A01 = pmc.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A0B(int i) {
        boolean z;
        if (i >= -1) {
            z = i < 4;
        }
        AbstractC116205dI.A05(z);
        if (i == 0) {
            return this.A03;
        }
        if (i == 1) {
            return this.A05;
        }
        if (i == 2) {
            return this.A06;
        }
        if (i != 3) {
            return -1L;
        }
        return this.A04;
    }
}
