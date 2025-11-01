package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.7aB */
/* loaded from: classes4.dex */
public abstract class AbstractC157527aB {
    public static final void A00(C104524v2 c104524v2, Integer num, Map map) {
        C24750yX.A0G(num, 2);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put("fulfillment_type", AbstractC156317Ur.A00(num));
        String strA0Y = AbstractC93764aE.A0Y(MJX.A09, linkedHashMap);
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMap), strA0Y);
        String strA0Y2 = AbstractC93764aE.A0Y(MJX.A0N, linkedHashMap);
        String strA0Y3 = AbstractC93764aE.A0Y(MJX.A0R, linkedHashMap);
        String strA0Y4 = AbstractC93764aE.A0Y(MJX.A0W, linkedHashMap);
        C152997Dk c152997DkA00 = C104524v2.A00(Pj4.A01, c104524v2, Boolean.valueOf(C18O.A1W(linkedHashMap.remove(MJX.A0L.value), "true")), AbstractC93764aE.A0Y(MJX.A0A, linkedHashMap), strA0Y, strA0Y2, strA0Y3, strA0Y4, null, null, AbstractC93764aE.A0Y(MJX.A05, linkedHashMap));
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "client_verify_dcppayment_fail");
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
            C104524v2.A06(enumC56835SXyA01, c152997DkA00, c62112rgA0A, c104524v2, linkedHashMap);
        }
    }

    public static final void A01(C104524v2 c104524v2, Integer num, Map map) {
        C18P.A1I(map, num);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put("fulfillment_type", AbstractC156317Ur.A00(num));
        String strA0Y = AbstractC93764aE.A0Y(MJX.A09, linkedHashMap);
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMap), strA0Y);
        String strA0Y2 = AbstractC93764aE.A0Y(MJX.A0N, linkedHashMap);
        String strA0Y3 = AbstractC93764aE.A0Y(MJX.A0R, linkedHashMap);
        String strA0Y4 = AbstractC93764aE.A0Y(MJX.A0W, linkedHashMap);
        C152997Dk c152997DkA00 = C104524v2.A00(Pj4.A01, c104524v2, Boolean.valueOf(C18O.A1W(linkedHashMap.remove(MJX.A0L.value), "true")), AbstractC93764aE.A0Y(MJX.A0A, linkedHashMap), strA0Y, strA0Y2, strA0Y3, strA0Y4, null, null, AbstractC93764aE.A0Y(MJX.A05, linkedHashMap));
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "client_verify_dcppayment_success");
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
            C104524v2.A06(enumC56835SXyA01, c152997DkA00, c62112rgA0A, c104524v2, linkedHashMap);
        }
    }
}
