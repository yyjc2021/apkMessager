package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.7aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157517aA {
    public static final void A00(C104524v2 c104524v2, Map map) {
        String strA0Y = AbstractC93764aE.A0Y(MJX.A09, map);
        MJX mjx = MJX.A0D;
        Object objRemove = map.remove(mjx.value);
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(map), strA0Y);
        String strA0Y2 = AbstractC93764aE.A0Y(MJX.A0N, map);
        String strA0Y3 = AbstractC93764aE.A0Y(MJX.A0R, map);
        String strA0Y4 = AbstractC93764aE.A0Y(MJX.A0W, map);
        C152997Dk c152997DkA00 = C104524v2.A00(Pj4.A02, c104524v2, null, AbstractC93764aE.A0Y(MJX.A0A, map), strA0Y, strA0Y2, strA0Y3, strA0Y4, null, null, null);
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "client_create_dcppayment_fail");
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
            c62112rgA0A.A6Z("extra_data", C05A.A05(C104524v2.A02(enumC56835SXyA01, c152997DkA00, c62112rgA0A, c104524v2, map), C18O.A0x(mjx.value, objRemove)));
            AbstractC93764aE.A0t(c62112rgA0A);
        }
    }

    public static final void A01(C104524v2 c104524v2, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        String strA0Y = AbstractC93764aE.A0Y(MJX.A09, linkedHashMap);
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMap), strA0Y);
        String strA0Y2 = AbstractC93764aE.A0Y(MJX.A0N, linkedHashMap);
        String strA0Y3 = AbstractC93764aE.A0Y(MJX.A0R, linkedHashMap);
        String strA0Y4 = AbstractC93764aE.A0Y(MJX.A0W, linkedHashMap);
        C152997Dk c152997DkA00 = C104524v2.A00(Pj4.A02, c104524v2, null, AbstractC93764aE.A0Y(MJX.A0A, linkedHashMap), strA0Y, strA0Y2, strA0Y3, strA0Y4, null, null, null);
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "user_create_dcppayment_cancel");
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
            C104524v2.A06(enumC56835SXyA01, c152997DkA00, c62112rgA0A, c104524v2, linkedHashMap);
        }
    }
}
