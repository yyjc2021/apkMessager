package p000X;

import java.io.Serializable;
import java.util.AbstractMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.11L */
/* loaded from: classes.dex */
public abstract class C11L implements Serializable {
    public static final long serialVersionUID = 0;

    public abstract Object A03();

    public abstract boolean A04();

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();

    public static C11L A00(Object obj) {
        if (obj == null) {
            return C072009u.A00;
        }
        C11N c11n = new C11N();
        c11n.reference = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c11n;
    }

    public static C11N A01(Object obj) {
        C11M.A01(obj);
        C11N c11n = new C11N();
        c11n.reference = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c11n;
    }

    public static void A02(C11L c11l, AbstractMap abstractMap) {
        if (c11l.A04()) {
            abstractMap.put(OG9.__redex_internal_original_name, String.valueOf(c11l.A03()));
        }
    }
}
