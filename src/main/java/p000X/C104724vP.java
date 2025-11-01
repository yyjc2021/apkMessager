package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.4vP */
/* loaded from: classes4.dex */
public final class C104724vP extends AbstractC22714AqG {
    public final C104524v2 A00;
    public final EAO A01;

    public C104724vP(C104524v2 c104524v2, C104634vF c104634vF, EAO eao) {
        super(c104634vF);
        this.A00 = c104524v2;
        this.A01 = eao;
    }

    public final void A06(C104494uz c104494uz, C27255CrT c27255CrT, List list, boolean z) {
        Integer num;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(list));
        for (Object obj : list) {
            C104614vC c104614vC = super.A00.A07;
            String strA0A = ((C7TU) obj).A0A();
            C24750yX.A0G(strA0A, 0);
            linkedHashMap.put(obj, c104614vC.A00.get(strA0A));
        }
        C104524v2 c104524v2 = this.A00;
        LinkedHashMap linkedHashMapA0I = c104524v2.A0I(A05(), linkedHashMap, false);
        Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            ((C7TU) entryA13.getKey()).A0B((OYk) entryA13.getValue());
        }
        BRR brrA04 = A04();
        if (brrA04 == null || ((list instanceof Collection) && list.isEmpty())) {
            num = C0RG.A01;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(((C7TU) it.next()).A0A(), brrA04.A07)) {
                    num = C0RG.A00;
                    break;
                }
            }
            num = C0RG.A01;
        }
        c104524v2.A0S(num, A05(), AbstractC12100Xa.A0m(linkedHashMapA0I.values()));
        this.A01.Cjp(new DUC(c104494uz, c27255CrT, this, num, list, linkedHashMapA0I, z), A05(), C104524v2.A01(c104524v2), list);
    }
}
