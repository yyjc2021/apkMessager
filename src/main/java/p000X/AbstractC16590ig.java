package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC16590ig {
    public final InterfaceC16630ik A00;
    public final InterfaceC16630ik A01;

    public abstract AbstractC16610ii A01(List list, int i);

    public abstract C16790j0 A02(C0HO c0ho, int i, long j);

    public AbstractC16590ig(InterfaceC16630ik interfaceC16630ik, InterfaceC16630ik interfaceC16630ik2) {
        this.A01 = interfaceC16630ik;
        this.A00 = interfaceC16630ik2;
    }

    public AbstractC16610ii A00(C0HN c0hn) {
        int i;
        C16790j0 c16790j0A02;
        AbstractC16590ig abstractC16590ig;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = 0;
        for (C0HP c0hp : c0hn.A00) {
            long jAWq = this.A01.AWq(c0hp);
            long jAWq2 = this.A00.AWq(c0hp);
            if (jAWq2 <= 0) {
                throw AnonymousClass001.A0L("Size must be positive for an open interval");
            }
            int i3 = 0;
            while (true) {
                List list = c0hp.A02;
                if (i3 < list.size()) {
                    if (i3 < list.size() && i3 >= 0 && (abstractC16590ig = (AbstractC16590ig) list.get(i3)) != null && abstractC16590ig.getClass() == getClass()) {
                        long jAWq3 = abstractC16590ig.A01.AWq(c0hp);
                        long jAWq4 = abstractC16590ig.A00.AWq(c0hp);
                        if (jAWq4 <= 0) {
                            throw AnonymousClass001.A0L("Size must be positive for an open interval");
                        }
                        long j = jAWq3 + jAWq4;
                        if (Math.max(jAWq3, jAWq) < Math.min(j, jAWq + jAWq2)) {
                            AbstractC16560id.A03("FileOptimization", "File %s already optimized by %s in range %d %d, skipping", c0hp.A01, abstractC16590ig, Long.valueOf(jAWq3), Long.valueOf(j));
                            i = 0;
                            break;
                        }
                    }
                    i3++;
                } else {
                    i = 0;
                    for (C0HO c0ho : c0hp.A03) {
                        long j2 = c0ho.A03;
                        long j3 = c0ho.A02 + j2;
                        if (j3 > jAWq) {
                            long j4 = jAWq + jAWq2;
                            if (j4 > j2) {
                                long jMax = Math.max(j2, jAWq);
                                long jMin = Math.min(j3, j4) - jMax;
                                long j5 = jMax - j2;
                                int iMin = (int) Math.min(jMin, 2147483647L);
                                if (iMin > 0 && (c16790j0A02 = A02(c0ho, iMin, j5)) != null) {
                                    arrayListA0t.add(c16790j0A02);
                                    i += c16790j0A02.A00;
                                }
                            }
                        }
                    }
                }
            }
            i2 += i;
        }
        arrayListA0t.isEmpty();
        return A01(arrayListA0t, i2);
    }
}
