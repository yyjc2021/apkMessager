package p000X;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0vr */
/* loaded from: classes.dex */
public abstract class AbstractC23750vr extends C0MC {
    public static final HashSet A05(Object... objArr) {
        C24750yX.A0G(objArr, 0);
        HashSet hashSet = new HashSet(C03S.A00(objArr.length));
        AbstractC061004r.A0H(hashSet, objArr);
        return hashSet;
    }

    public static final Set A06(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(C03S.A00(objArr.length));
        AbstractC061004r.A0H(linkedHashSet, objArr);
        return linkedHashSet;
    }

    public static final Set A07(Object... objArr) {
        C24750yX.A0G(objArr, 0);
        return AbstractC061004r.A0G(objArr);
    }
}
