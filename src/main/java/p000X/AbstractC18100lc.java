package p000X;

import java.util.Collection;
import java.util.Set;

/* renamed from: X.0lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18100lc {
    public static final boolean A00(C4G6 c4g6, C4G6 c4g62) {
        boolean zA0Q = C24750yX.A0Q(0, c4g6, c4g62);
        if (c4g6.size() == c4g62.size()) {
            Set setKeySet = c4g6.keySet();
            if (C24750yX.areEqual(setKeySet, c4g62.keySet())) {
                if (setKeySet != null) {
                    for (Object obj : setKeySet) {
                        Collection collectionAWR = c4g6.AWR(obj);
                        Collection collectionAWR2 = c4g62.AWR(obj);
                        if (collectionAWR.size() != collectionAWR2.size() || !collectionAWR.containsAll(collectionAWR2)) {
                        }
                    }
                }
                return zA0Q;
            }
        }
        return false;
    }
}
