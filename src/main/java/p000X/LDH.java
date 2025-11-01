package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class LDH {
    @NeverInline
    public static final C4D5 A00(String str, int i) throws NumberFormatException {
        if (str == null) {
            return null;
        }
        return C94794cD.A05.A00().A00(C4KQ.A00(i, Integer.parseInt(str)));
    }

    public static final void A01(C4D5 c4d5, Object obj, String str) {
        C24750yX.A0G(obj, 2);
        if (obj instanceof Number) {
            c4d5.BiZ(str, AnonymousClass001.A07(obj));
        } else if (obj instanceof Boolean) {
            c4d5.Bib(str, AnonymousClass001.A1U(obj));
        } else {
            c4d5.Bia(str, obj.toString());
        }
    }

    public static final void A02(C4D5 c4d5, Map map) {
        String string;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (!(key instanceof Number) || key == null || (string = key.toString()) == null) {
                    string = key.toString();
                }
                A01(c4d5, value, string);
            }
        }
    }

    public static final void A03(Long l, String str, String str2, Map map, int i) throws NumberFormatException {
        C24750yX.A0G(map, 3);
        C4D5 c4d5A00 = A00(str, i);
        if (c4d5A00 != null) {
            if (l == null) {
                c4d5A00.markerPoint(str2);
            } else {
                c4d5A00.Bim(str2, l.longValue());
            }
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                entryA13.getKey();
                entryA13.getValue();
                A02(c4d5A00, map);
            }
        }
    }
}
