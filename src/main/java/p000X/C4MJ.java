package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.4MJ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4MJ {
    @NeverInline
    public static final int A00(Map map, String str, int i) {
        try {
            String strA0c = AnonymousClass001.A0c(str, map);
            if (strA0c == null) {
                return i;
            }
            i = Integer.parseInt(strA0c);
            return i;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("CommonUtils", "Failed to parse int field value", e);
            return i;
        }
    }

    @NeverInline
    public static final Long A01(String str, Map map) {
        String strA0c = AnonymousClass001.A0c(str, map);
        if (strA0c != null) {
            return C18O.A0c(strA0c);
        }
        return null;
    }

    @NeverInline
    public static void A02(C62112rg c62112rg, String str, Map map) {
        c62112rg.A6X(str, A01(str, map));
    }
}
