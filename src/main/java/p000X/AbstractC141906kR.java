package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC141906kR {
    public static final Set A00 = AbstractC061004r.A0G(new String[]{"www.threads.net", "www.threads.com"});

    public static final boolean A00(String str) {
        C24750yX.A0G(str, 0);
        Set set = A00;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (AbstractC18130li.A0V(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
