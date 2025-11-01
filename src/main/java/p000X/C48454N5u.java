package p000X;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.N5u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48454N5u {
    public static final boolean A00(Bundle bundle, Bundle bundle2, C48454N5u c48454N5u) {
        if (bundle != null || bundle2 != null) {
            if (bundle != null && bundle2 != null && bundle.size() == bundle2.size()) {
                Set<String> setKeySet = bundle.keySet();
                Set<String> setKeySet2 = bundle2.keySet();
                C24750yX.A0C(setKeySet2);
                if (setKeySet.containsAll(setKeySet2)) {
                    Iterator itA0z = AnonymousClass001.A0z(bundle);
                    while (itA0z.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(itA0z);
                        Object obj = bundle.get(strA0h);
                        Object obj2 = bundle2.get(strA0h);
                        if (!(((obj instanceof Bundle) && (obj2 instanceof Bundle)) ? A00((Bundle) obj, (Bundle) obj2, c48454N5u) : C24750yX.areEqual(obj, obj2))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
