package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.7ud */
/* loaded from: classes5.dex */
public final class C168677ud {
    public final C144826pS A00(List list, long j, boolean z) {
        boolean z2;
        C5W2 c5w2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        Boolean boolValueOf = null;
        String str = null;
        int size = 0;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) it.next())).A00;
            if (boolValueOf == null) {
                C24750yX.A0G(interfaceC164647mX, 0);
                boolValueOf = Boolean.valueOf(((AbstractC187088rA) interfaceC164647mX).B09(C1296768s.A00) != null);
            }
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            long j2 = abstractC187088rA.A02;
            if (j2 <= j) {
                z2 = false;
                if (j2 > 0) {
                    z2 = true;
                }
            } else {
                str = abstractC187088rA.A08;
                boolean z3 = abstractC187088rA.A0F;
                if (!z3 && !(interfaceC164647mX instanceof C131196Ff) && !(interfaceC164647mX instanceof C130856Dp) && !(interfaceC164647mX instanceof C6EM) && !(interfaceC164647mX instanceof C6EX)) {
                    i++;
                    C5W0 c5w0 = abstractC187088rA.A05;
                    if (linkedHashMap.size() < 3) {
                        String str2 = c5w0.A06;
                        if (!linkedHashMap.containsKey(str2)) {
                            linkedHashMap.put(str2, c5w0.A09);
                        }
                    }
                }
                if (!z3 && z) {
                    size += (!(interfaceC164647mX instanceof C5W2) || (c5w2 = (C5W2) interfaceC164647mX) == null) ? 0 : new C03L("\\s+").A04(AbstractC18130li.A0A(c5w2.A03).toString(), 0).size();
                }
            }
        }
        return new C144826pS(null, z ? Integer.valueOf(size) : null, str, AbstractC12100Xa.A0m(linkedHashMap.values()), i, j, z2, boolValueOf != null ? boolValueOf.booleanValue() : false);
    }
}
