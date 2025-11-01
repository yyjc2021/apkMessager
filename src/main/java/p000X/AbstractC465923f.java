package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.23f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC465923f {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    public static final void A00(String str, Function1 function1, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1HA c1ha = C1HA.A02;
        if (c1ha.compareTo(C1H9.A00()) >= 0) {
            Set set = C1H9.A00;
            if (set.isEmpty()) {
                return;
            }
            ?? A0q = 0;
            for (Object obj : set) {
                String[] strArr = ((AnonymousClass493) obj).A00;
                if (AbstractC061004r.A0I(str, strArr) || AbstractC061004r.A0I("*", strArr)) {
                    A0q = C18O.A0q(A0q);
                    A0q.add(obj);
                }
            }
            if (A0q == 0) {
                A0q = C17700kr.A00;
            }
            if (A0q.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            function1.invoke(linkedHashMapA10);
            C81993rC c81993rC = new C81993rC(c1ha, str, String.valueOf(i), linkedHashMapA10, jCurrentTimeMillis);
            Iterator it = A0q.iterator();
            while (it.hasNext()) {
                C18O.A1J(c81993rC, it);
            }
        }
    }
}
