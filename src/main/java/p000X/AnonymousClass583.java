package p000X;

import java.util.Collection;
import java.util.Set;

/* renamed from: X.583, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass583 {
    public static C54707RJm A00(Set set, Set set2) {
        if (set2 == null && (set == null || set.isEmpty())) {
            return null;
        }
        return new C54707RJm(set, set2);
    }

    public static boolean A01(Object obj, Collection collection, Collection collection2) {
        if (collection != null) {
            return collection2 == null ? collection.contains(obj) : !collection2.contains(obj) || collection.contains(obj);
        }
        if (collection2 != null) {
            return !collection2.contains(obj);
        }
        return false;
    }
}
