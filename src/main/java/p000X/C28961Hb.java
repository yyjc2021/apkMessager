package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1Hb */
/* loaded from: classes2.dex */
public final class C28961Hb<T> extends C27611Ah<T> {
    public final List A00;

    public C28961Hb(C45U c45u, List list, int[] iArr) {
        super(c45u, iArr);
        this.A00 = list;
    }

    public static C28961Hb A00(Set... setArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (Set set : setArr) {
            if (set instanceof C27611Ah) {
                hashSet.add(set);
            } else {
                C272518j.A01();
                C272518j.A01();
                C671832l c671832l = new C671832l(C272518j.A01(), new int[0]);
                C71643Qz c71643Qz = new C71643Qz(c671832l);
                c671832l.A00 = c71643Qz;
                c671832l.A05 = c71643Qz;
                c671832l.A06 = false;
                c671832l.A00.A00.addAll(set);
            }
        }
        Iterator it = hashSet.iterator();
        C45U c45uA01 = null;
        while (it.hasNext()) {
            C27611Ah c27611Ah = (C27611Ah) ((Set) it.next());
            if (c45uA01 == null) {
                c45uA01 = c27611Ah.A02;
            }
            int[] iArrA01 = c27611Ah.A01();
            for (int i = 0; i < c27611Ah.size(); i++) {
                arrayList.add(c27611Ah.A05);
                arrayList2.add(Integer.valueOf(iArrA01[i]));
            }
        }
        int[] iArr = new int[arrayList2.size()];
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            iArr[i2] = ((Number) arrayList2.get(i2)).intValue();
        }
        if (c45uA01 == null) {
            c45uA01 = C272518j.A01();
        }
        return new C28961Hb(c45uA01, arrayList, iArr);
    }

    @Override // p000X.C27611Ah
    public C4IS A02(int i) {
        return (C4IS) this.A00.get(i);
    }
}
