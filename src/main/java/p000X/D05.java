package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class D05 {
    public static final List A00(D05 d05, C23508BAz c23508BAz, List list) {
        Object next;
        HT4 ht4;
        String strA0n;
        TreeJNI treeJNIA0R;
        TreeJNI treeJNIA0R2;
        ImmutableList immutableListA0e = c23508BAz.A0e(C6GL.A1K, 139866732);
        C24750yX.A0C(immutableListA0e);
        Iterator<E> it = immutableListA0e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next == C6GL.A0w || next == C6GL.A01) {
                break;
            }
        }
        C6GL c6gl = (C6GL) next;
        if (c6gl != null) {
            int iOrdinal = c6gl.ordinal();
            if (iOrdinal == 466) {
                HT4 ht4A0J = C18N.A0J(c23508BAz, C23507BAy.class, 103772132, 2055936227);
                if (ht4A0J != null && (ht4 = (HT4) ht4A0J.A0R(C23506BAx.class, -1494921816)) != null && (strA0n = ht4.A0n()) != null && strA0n.length() != 0) {
                    HT4 ht4A0J2 = C18N.A0J(c23508BAz, C23507BAy.class, 103772132, 2055936227);
                    int iA04 = 0;
                    int iA05 = (ht4A0J2 == null || (treeJNIA0R2 = ht4A0J2.A0R(C23506BAx.class, -1494921816)) == null) ? 0 : AbstractC165607oQ.A05(treeJNIA0R2);
                    HT4 ht4A0J3 = C18N.A0J(c23508BAz, C23507BAy.class, 103772132, 2055936227);
                    if (ht4A0J3 != null && (treeJNIA0R = ht4A0J3.A0R(C23506BAx.class, -1494921816)) != null) {
                        iA04 = AbstractC165607oQ.A04(treeJNIA0R);
                    }
                    return C24750yX.A07(new C46116Lqj(strA0n, iA05, iA04, 0));
                }
            } else if (iOrdinal == 45 && list != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    List listA00 = A00(d05, (C23508BAz) it2.next(), null);
                    if (listA00 != null) {
                        arrayListA0t.add(listA00);
                    }
                }
                return AnonymousClass177.A1T(arrayListA0t);
            }
        }
        return null;
    }
}
