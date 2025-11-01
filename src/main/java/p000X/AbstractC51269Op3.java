package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Op3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51269Op3 {
    public static final long A00(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.addAll(list);
        C0VB.A02(arrayListA0t, new C270717q(new Function1[]{C55331Rfh.A00, C55332Rfi.A00}, 2));
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C184678mN c184678mN = (C184678mN) it.next();
            long j = c184678mN.A00;
            if (j != -1) {
                long j2 = c184678mN.A01;
                if (j >= j2) {
                    if (!arrayListA0t2.isEmpty()) {
                        C184678mN c184678mN2 = (C184678mN) arrayListA0t2.get(arrayListA0t2.size() - 1);
                        long j3 = c184678mN2.A00;
                        if (j3 >= j2) {
                            c184678mN2.A00 = Math.max(j3, j);
                        }
                    }
                    arrayListA0t2.add(c184678mN);
                }
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
        Iterator it2 = arrayListA0t2.iterator();
        while (it2.hasNext()) {
            C184678mN c184678mN3 = (C184678mN) it2.next();
            arrayListA1R.add(Long.valueOf(c184678mN3.A00 - c184678mN3.A01));
        }
        return AbstractC12100Xa.A0G(arrayListA1R);
    }
}
