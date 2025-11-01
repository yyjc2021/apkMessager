package p000X;

import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: X.1sL */
/* loaded from: classes2.dex */
public final class C41821sL {
    public final C0M4 A00 = new C271818c(115365);
    public final C0M4 A01 = new C271818c(98421);

    public static boolean A00(String str, Set set) {
        if (str == null) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (C18O.A1V(str, (Pattern) it.next())) {
                return true;
            }
        }
        return false;
    }
}
