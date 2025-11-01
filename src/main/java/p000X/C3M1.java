package p000X;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.3M1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3M1 {
    public static final C3M1 A00 = new C3M1();

    public static final void A00(Bundle bundle, C3M1 c3m1, ClassLoader classLoader, Set set) {
        if (set.contains(bundle)) {
            return;
        }
        bundle.setClassLoader(classLoader);
        set.add(bundle);
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            Object obj = bundle.get(AnonymousClass001.A0h(it));
            if (obj instanceof Bundle) {
                A00((Bundle) obj, c3m1, classLoader, set);
            }
        }
    }
}
