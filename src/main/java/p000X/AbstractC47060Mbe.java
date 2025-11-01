package p000X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* renamed from: X.Mbe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47060Mbe {
    public static final LinkedHashMap A00(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        List<BTS> list = (List) c48213Mw2.A0E.A00;
        if (list.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
        for (BTS bts : list) {
            String strA00 = AbstractC47040MbK.A00((Integer) bts.A00);
            Locale locale = Locale.ROOT;
            linkedHashMapA0s.put(AbstractC93734aB.A1B(locale, strA00), AbstractC93734aB.A1B(locale, AbstractC47048MbS.A00((Integer) bts.A01)));
        }
        return linkedHashMapA0s;
    }
}
