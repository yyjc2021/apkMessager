package p000X;

import java.util.AbstractCollection;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class D2U {
    public static final HashMap A01 = AnonymousClass001.A0w();
    public static final HashMap A00 = AnonymousClass001.A0w();

    public static final void A00(String str, String str2) {
        HashMap map = A00;
        if (!map.containsKey(str2)) {
            map.put(str2, AbstractC22363AkO.A0r(str));
            return;
        }
        AbstractCollection abstractCollection = (AbstractCollection) map.get(str2);
        if (abstractCollection != null) {
            abstractCollection.add(str);
        }
    }
}
