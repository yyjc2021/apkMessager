package p000X;

import android.util.Pair;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.HfB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36901HfB implements InterfaceC44481KxN {
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    @Override // p000X.InterfaceC44481KxN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HTZ A8w(InterfaceC44570Kyq interfaceC44570Kyq, HTZ htz) {
        boolean z;
        InterfaceC44543KyP interfaceC44543KyP;
        List list;
        if (this instanceof C36900HfA) {
            return new HTZ(htz.A01, htz.A02, htz, null, ((C36900HfA) this).A01, HYY.A00.incrementAndGet());
        }
        if (this instanceof C36906HfG) {
            C36906HfG c36906HfG = (C36906HfG) this;
            ArrayList arrayListA0q = null;
            int i = 0;
            HTZ htzA07 = htz;
            while (true) {
                list = c36906HfG.A00;
                if (i >= list.size()) {
                    break;
                }
                Pair pair = (Pair) list.get(i);
                if (((InterfaceC44379Kvh) pair.first).DEn(htzA07)) {
                    arrayListA0q = C18O.A0q(arrayListA0q);
                    arrayListA0q.add(pair);
                    if (((AbstractC36908HfI) pair.second).A01(htzA07)) {
                        if (htzA07 == htz) {
                            htzA07 = htz.A07();
                        }
                        ((AbstractC36908HfI) pair.second).A00(htzA07);
                    }
                }
                i++;
            }
            if (arrayListA0q == null) {
                return htzA07;
            }
            list.removeAll(arrayListA0q);
            return htzA07;
        }
        if (this instanceof C39356Ind) {
            C40704JOx c40704JOx = htz.A02;
            C40704JOx c40704JOx2 = ((C39356Ind) this).A00;
            if (c40704JOx == c40704JOx2) {
                return htz;
            }
            HTZ htzA072 = htz.A07();
            htzA072.A02 = c40704JOx2;
            return htzA072;
        }
        C39355Inc c39355Inc = (C39355Inc) this;
        String str = c39355Inc.A02;
        if (htz.getId() != null) {
            z = htz.getId().equals(str);
        }
        if (z) {
            if (c39355Inc.A01 != null) {
                throw AnonymousClass001.A0P("Multiple components with the same id found during reflow");
            }
            c39355Inc.A01 = htz;
        }
        LinkedList<JT2> linkedList = htz.A09;
        if (linkedList != null) {
            for (JT2 jt2 : linkedList) {
                String str2 = jt2.A03;
                if (str2 != null && str2.equals(str)) {
                    if (c39355Inc.A01 != null) {
                        throw AnonymousClass001.A0P("Multiple components with the same id found during reflow");
                    }
                    c39355Inc.A01 = htz;
                }
                if (c39355Inc.A01 != null && (interfaceC44543KyP = jt2.A01) != null) {
                    AbstractC36680HbT.A00(c39355Inc.A00, C44871L9k.A01, interfaceC44543KyP);
                }
            }
        }
        return htz;
    }
}
