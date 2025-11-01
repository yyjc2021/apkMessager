package p000X;

import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Mi3, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47433Mi3 {
    public static int A00(Set set) {
        Iterator it = set.iterator();
        int iA03 = 0;
        while (it.hasNext()) {
            iA03 += AnonymousClass001.A03(it.next());
        }
        return iA03;
    }
}
