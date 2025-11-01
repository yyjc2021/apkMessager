package p000X;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* renamed from: X.QYn */
/* loaded from: classes10.dex */
public final class C53707QYn {
    public static final int[][] A07 = {new int[]{3, 2, 1, 1, 1}, new int[]{9, 10, 11, 12, 19}};
    public int A00;
    public C55189RcB A01;
    public C676034v A02;
    public List A03;
    public List A04;
    public AtomicInteger A05;
    public int[] A06;

    /* JADX WARN: Removed duplicated region for block: B:83:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final OGO A00(C53707QYn c53707QYn, List list, List list2, AtomicInteger atomicInteger, int[] iArr, int i) {
        String str;
        C55198RcK c55198RcK;
        int i2;
        AbstractC93764aE.A0j(1, iArr, list, list2);
        C24750yX.A0G(atomicInteger, 4);
        OGO ogo = null;
        int i3 = 1;
        do {
            boolean[] zArr = C676034v.A03;
            int i4 = 0;
            while (true) {
                if (zArr[i4]) {
                    str = C676034v.A02[i4];
                    break;
                }
                i4++;
                if (i4 >= 4) {
                    str = "NONE";
                    break;
                }
            }
            if ((!C24750yX.areEqual(str, "APP_START") || i3 <= (i2 = c53707QYn.A00) || i2 <= 0) && (i3 != i || iArr[i3 - 1] <= atomicInteger.get() - 1 || (ogo = (OGO) ((ConcurrentLinkedQueue) list.get(i3 - 1)).poll()) != null)) {
                while (true) {
                    if (i != i3) {
                        int i5 = i == -1 ? 0 : -1;
                        if (iArr[i3 - 1] > atomicInteger.get() + i5 && !((AbstractCollection) list.get(i3 - 1)).isEmpty() && (c55198RcK = (C55198RcK) ((ConcurrentLinkedQueue) list2.get(i3 - 1)).poll()) != null) {
                            OGO ogo2 = (OGO) ((ConcurrentLinkedQueue) list.get(i3 - 1)).poll();
                            if (ogo2 == null) {
                                ((AbstractCollection) list2.get(i3 - 1)).add(c55198RcK);
                                break;
                            }
                            atomicInteger.incrementAndGet();
                            c55198RcK.A08 = new MEO(ogo2);
                            LockSupport.unpark(c55198RcK);
                        } else {
                            break;
                        }
                    }
                }
            }
            i3++;
        } while (i3 < 6);
        return ogo;
    }

    public void A01() {
        List list = this.A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AnonymousClass001.A1J(arrayListA1R, ((AbstractCollection) it.next()).size());
        }
        AbstractC12100Xa.A0F(arrayListA1R);
    }
}
