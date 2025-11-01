package p000X;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.1F0 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class C1F0 {
    public static /* synthetic */ Set A00(Object[] objArr) {
        HashSet hashSet = new HashSet(objArr.length);
        for (Object obj : objArr) {
            obj.getClass();
            if (!hashSet.add(obj)) {
                throw AnonymousClass002.A05(obj, "duplicate element: ", AnonymousClass001.A0k());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
