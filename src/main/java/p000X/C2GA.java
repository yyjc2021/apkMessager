package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2GA */
/* loaded from: classes2.dex */
public final class C2GA {
    public final C273418w A00 = C273318u.A00(99711);
    public final C2GC A01 = new C2GC();
    public final Set A02;

    public C2GA() {
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        C24750yX.A0C(setSynchronizedSet);
        this.A02 = setSynchronizedSet;
    }

    public static final void A00(C2GJ c2gj, C2GH c2gh, C2GP c2gp, C2GA c2ga) {
        Object obj;
        Map mapA0A;
        Map mapA12;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318677246687270L)) {
            int i = c2gp.A00;
            if (i == 0 && ((mapA12 = C18N.A12(c2gj, c2ga.A01.A00)) == null || mapA12.isEmpty())) {
                Set set = c2ga.A02;
                if (!set.contains(c2gj)) {
                    ((EDC) C273418w.A0D(c2ga.A00)).A02(c2gj, C05A.A0E());
                    set.add(c2gj);
                }
            }
            Map map = c2ga.A01.A00;
            Map mapA122 = C18N.A12(c2gj, map);
            if (mapA122 != null) {
                obj = mapA122.get(c2gh);
                if (obj != null && obj.equals(c2gp)) {
                    return;
                }
            } else {
                obj = null;
            }
            if (i > 0) {
                Object objSynchronizedMap = map.get(c2gj);
                if (objSynchronizedMap == null) {
                    objSynchronizedMap = Collections.synchronizedMap(C18N.A10());
                    C24750yX.A0C(objSynchronizedMap);
                    map.put(c2gj, objSynchronizedMap);
                }
                ((Map) objSynchronizedMap).put(c2gh, c2gp);
                C273418w.A0G(c2ga.A00);
                C2GN c2gn = c2gp.A01;
                C24750yX.A0G(c2gn, 2);
                if (C1CO.A0C(36318677246687270L)) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), "messenger_in_app_badge_impression");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A5q(c2gh, "badge_name");
                        c62112rgA0A.A5q(c2gn, "badge_type");
                        c62112rgA0A.A6X("badge_count", C18N.A0l(i));
                        c62112rgA0A.A5q(c2gj, ECE.A00(438));
                        c62112rgA0A.Beo();
                    }
                }
            } else {
                if (obj == null) {
                    return;
                }
                Map mapA123 = C18N.A12(c2gj, map);
                if (mapA123 != null) {
                    mapA123.remove(c2gh);
                }
            }
            Map mapA124 = C18N.A12(c2gj, map);
            if (mapA124 == null || mapA124.isEmpty()) {
                return;
            }
            EDC edc = (EDC) C273418w.A0D(c2ga.A00);
            Map mapA125 = C18N.A12(c2gj, map);
            if (mapA125 == null) {
                mapA0A = C05A.A0E();
            } else {
                synchronized (mapA125) {
                    mapA0A = C05A.A0A(mapA125);
                }
            }
            edc.A02(c2gj, mapA0A);
        }
    }

    public final void A01(C2GJ c2gj, C2GH c2gh, C42271tO c42271tO) {
        C24750yX.A0G(c2gh, 1);
        C24750yX.A0G(c2gj, 3);
        int i = c42271tO.A00;
        String str = c42271tO.A01;
        A00(c2gj, c2gh, new C2GP((C24750yX.areEqual(str, "RED_WITH_TEXT") || C24750yX.areEqual(str, "RED_WITH_TEXT_SMALL")) ? C2GN.COUNT : C2GN.BINARY, i), this);
    }
}
