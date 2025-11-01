package p000X;

/* renamed from: X.2ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC54002ao {
    public static C82733sb A00(Object obj) {
        return new C82733sb(obj.getClass().getSimpleName());
    }

    public static boolean A01(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
