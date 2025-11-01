package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Mf6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC47257Mf6 {
    public static boolean A00(OWY owy, List list) {
        C24750yX.A0G(list, 1);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (owy.ASC(AnonymousClass001.A0h(it))) {
                    return true;
                }
            }
        }
        return false;
    }
}
