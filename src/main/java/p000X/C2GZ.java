package p000X;

import java.util.List;

/* renamed from: X.2GZ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2GZ {
    public static boolean A00(C2GX c2gx) {
        List list = c2gx.A02;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        List list2 = c2gx.A01;
        if (list2 != null && !list2.isEmpty()) {
            return false;
        }
        List list3 = c2gx.A00;
        return list3 == null || list3.isEmpty();
    }
}
