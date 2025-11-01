package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.pytorch.executorch.EValue;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NtB implements OU1 {
    @Override // p000X.OU1
    public /* bridge */ /* synthetic */ Object DFY(C22571Anq c22571Anq, Object obj) {
        EValue[] eValueArr = (EValue[]) obj;
        boolean zA0Q = C24750yX.A0Q(0, c22571Anq, eValueArr);
        ArrayList arrayListA0u = AnonymousClass001.A0u(eValueArr.length);
        int i = 0;
        for (EValue eValue : eValueArr) {
            arrayListA0u.add(eValue.toTensor().getDataAsFloatArray());
        }
        Object objA0g = AbstractC93744aC.A0g(arrayListA0u, 0);
        C24750yX.A0G(objA0g, 0);
        C0U2 c0u2 = new C0U2(objA0g, 2);
        int size = c0u2.size();
        List list = (List) c22571Anq.A00;
        ArrayList arrayListA0c = AbstractC12100Xa.A0c(c0u2, size / list.size());
        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0c);
        Iterator it = arrayListA0c.iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) it.next();
            C24750yX.A0G(iterable, 0);
            Iterator it2 = AbstractC12100Xa.A11(iterable).iterator();
            if (!it2.hasNext()) {
                throw AnonymousClass001.A14();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                float fA00 = C18N.A00(((C0BU) next).A01);
                do {
                    Object next2 = it2.next();
                    float fA002 = C18N.A00(((C0BU) next2).A01);
                    if (Float.compare(fA00, fA002) < 0) {
                        next = next2;
                        fA00 = fA002;
                    }
                } while (it2.hasNext());
            }
            arrayListA1S.add(next);
        }
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C46105LqR c46105LqR = (C46105LqR) obj2;
            String str = c46105LqR.A03;
            int i3 = ((C0BU) arrayListA1S.get(i)).A00;
            double dA00 = C18N.A00(((C0BU) arrayListA1S.get(i)).A01);
            int i4 = c46105LqR.A01;
            int i5 = c46105LqR.A00;
            C24750yX.A0G(str, zA0Q ? 1 : 0);
            C46085Lpm c46085Lpm = new C46085Lpm();
            c46085Lpm.A04 = str;
            c46085Lpm.A02 = i3;
            c46085Lpm.A00 = dA00;
            c46085Lpm.A03 = i4;
            c46085Lpm.A01 = i5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1S2.add(c46085Lpm);
            i = i2;
        }
        return arrayListA1S2;
    }
}
