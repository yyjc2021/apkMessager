package p000X;

import java.util.Map;

/* renamed from: X.8fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC181198fo {
    public static final String A00(String str, Map map, int i) {
        Number number = (Number) map.get(Integer.valueOf(i));
        return AbstractC10760Rg.A0b(str, String.valueOf(number != null ? number.intValue() : 0), '_');
    }

    public static final void A01(int i, Map map) {
        C24750yX.A0G(map, 1);
        Integer numValueOf = Integer.valueOf(i);
        Number number = (Number) map.get(numValueOf);
        map.put(numValueOf, Integer.valueOf(((number != null ? number.intValue() : 0) + 1) % 5));
    }
}
