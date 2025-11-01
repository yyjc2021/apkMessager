package p000X;

import android.util.Base64;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.0H3 */
/* loaded from: classes.dex */
public final class C0H3 implements AnonymousClass157 {
    @Override // p000X.AnonymousClass157
    public Set DI2(Set set) {
        ArrayList<C19280no> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : set) {
            List list = ((C19280no) obj).A01;
            if (list.size() == 1) {
                Object obj2 = list.get(0);
                byte[] bArrDecode = Base64.decode(AbstractC061304u.A2A.sha256Hash, 11);
                C24750yX.A0C(bArrDecode);
                if (C24750yX.areEqual(obj2, new C19330nt(bArrDecode, true))) {
                    arrayListA0t.add(obj);
                }
            }
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
        for (C19280no c19280no : arrayListA0t) {
            C19280no.A00(c19280no, arrayListA1S, AbstractC12100Xa.A0e(A00(C0Cj.A0b, false), c19280no.A01));
        }
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t);
        for (C19280no c19280no2 : arrayListA0t) {
            C19280no.A00(c19280no2, arrayListA1S2, AbstractC12100Xa.A0e(A00(C0Cj.A0c, false), c19280no2.A01));
        }
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA1S2, arrayListA1S);
        ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C19280no.A00((C19280no) it.next(), arrayListA1S3, A00(C0Cj.A0b, true));
        }
        ArrayList arrayListA1S4 = AnonymousClass177.A1S(arrayListA0t);
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            C19280no.A00((C19280no) it2.next(), arrayListA1S4, A00(C0Cj.A0c, true));
        }
        ArrayList arrayListA0e2 = AbstractC12100Xa.A0e(arrayListA1S4, arrayListA1S3);
        ArrayList arrayListA0u = AnonymousClass001.A0u(3);
        C0MG.A00(set.toArray(new C19280no[0]), arrayListA0u);
        C0MG.A00(arrayListA0e.toArray(new C19280no[0]), arrayListA0u);
        C0MG.A00(arrayListA0e2.toArray(new C19280no[0]), arrayListA0u);
        Object[] array = arrayListA0u.toArray(new C19280no[arrayListA0u.size()]);
        C24750yX.A0G(array, 0);
        return AbstractC061004r.A0G(array);
    }

    public static List A00(C061204t c061204t, boolean z) {
        byte[] bArrDecode = Base64.decode(c061204t.sha256Hash, 11);
        C24750yX.A0C(bArrDecode);
        List listSingletonList = Collections.singletonList(new C19330nt(bArrDecode, z));
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }
}
