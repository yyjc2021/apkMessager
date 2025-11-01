package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3rT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC82113rT {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    public static final void A00(C1HA c1ha, String str, Function1 function1, int i) {
        String str2;
        C24750yX.A0G(function1, 3);
        Function0 c43362KeA = i == -1 ? AbstractC82123rU.A00 : new C43362KeA(i, 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1ha.compareTo(C1H9.A00()) >= 0) {
            Set set = C1H9.A00;
            if (set.isEmpty()) {
                return;
            }
            Iterator it = set.iterator();
            ?? arrayList = 0;
            while (true) {
                str2 = "Litho.DebugInfo";
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String[] strArr = ((AnonymousClass493) next).A00;
                if (AbstractC061004r.A0I("Litho.DebugInfo", strArr) || AbstractC061004r.A0I("*", strArr)) {
                    if (arrayList == 0) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(next);
                }
            }
            if (arrayList == 0) {
                arrayList = C17700kr.A00;
            }
            if (arrayList.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            function1.invoke(linkedHashMap);
            linkedHashMap.put("name", str);
            C81993rC c81993rC = new C81993rC(c1ha, str2, (String) c43362KeA.invoke(), linkedHashMap, jCurrentTimeMillis);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((AnonymousClass493) it2.next()).A01(c81993rC);
            }
        }
    }
}
