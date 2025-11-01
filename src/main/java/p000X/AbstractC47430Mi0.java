package p000X;

import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.Mi0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47430Mi0 {
    public static List A00(OVR ovr, List list) {
        return list instanceof RandomAccess ? new C50299OKu(ovr, list) : new C50300OKv(ovr, list);
    }
}
