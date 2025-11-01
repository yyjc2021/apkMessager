package p000X;

import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19350nv implements AnonymousClass157 {
    @Override // p000X.AnonymousClass157
    public Set DI2(Set set) {
        ArrayList arrayListA1S = AnonymousClass177.A1S(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C19280no c19280no = (C19280no) it.next();
            List<C19330nt> list = c19280no.A01;
            ArrayList<Set> arrayListA1S2 = AnonymousClass177.A1S(list);
            for (C19330nt c19330nt : list) {
                Set set2 = C0Cj.A0e;
                Object obj = C0Cj.A0d.get(new C061204t(Base64.encodeToString(c19330nt.A01, 11)));
                if (obj == null) {
                    obj = C0Cj.A0e;
                }
                arrayListA1S2.add(obj);
            }
            ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA1S2);
            for (Set set3 : arrayListA1S2) {
                ArrayList arrayListA1S4 = AnonymousClass177.A1S(set3);
                Iterator it2 = set3.iterator();
                while (it2.hasNext()) {
                    byte[] bArrDecode = Base64.decode(((C061204t) it2.next()).sha256Hash, 11);
                    C24750yX.A0C(bArrDecode);
                    C19280no.A00(c19280no, arrayListA1S4, C24750yX.A07(new C19330nt(bArrDecode, true)));
                }
                arrayListA1S3.add(arrayListA1S4);
            }
            arrayListA1S.add(AnonymousClass177.A1T(arrayListA1S3));
        }
        ArrayList arrayListA1T = AnonymousClass177.A1T(arrayListA1S);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(arrayListA1T);
        linkedHashSet.addAll(set);
        return linkedHashSet;
    }
}
