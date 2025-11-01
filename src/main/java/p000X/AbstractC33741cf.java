package p000X;

import android.os.Bundle;

/* renamed from: X.1cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC33741cf {
    public static final int A00(Bundle bundle, String str) {
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i;
        }
        AbstractC52910PvY.A00(str);
        throw C0RU.createAndThrow();
    }

    public static final boolean A01(String str, Bundle bundle) {
        return bundle.containsKey(str) && bundle.get(str) == null;
    }
}
