package p000X;

import java.util.Collection;

/* renamed from: X.0DB, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0DB {
    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Collection collection) {
        boolean z;
        if (collection != null) {
            z = collection.isEmpty();
        }
        return !z;
    }

    public static final boolean A01(Collection collection) {
        return collection == null || collection.isEmpty();
    }
}
