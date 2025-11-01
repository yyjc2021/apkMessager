package p000X;

/* renamed from: X.0CV, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0CV {
    public static final int A00(Object obj, Object obj2) {
        return (((obj != null ? obj.hashCode() : 0) + 31) * 31) + (obj2 != null ? obj2.hashCode() : 0);
    }

    public static final int A01(Object obj, Object obj2, Object obj3) {
        int iHashCode = obj != null ? obj.hashCode() : 0;
        return ((((iHashCode + 31) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + (obj3 != null ? obj3.hashCode() : 0);
    }

    public static final int A02(Object obj, Object obj2, Object obj3, Object obj4) {
        int iA03 = AnonymousClass001.A03(obj);
        int iA032 = AnonymousClass001.A03(obj2);
        return ((((((iA03 + 31) * 31) + iA032) * 31) + AnonymousClass001.A03(obj3)) * 31) + (obj4 != null ? obj4.hashCode() : 0);
    }

    public static final int A03(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
        int iHashCode3 = obj3 != null ? obj3.hashCode() : 0;
        return ((((((((iHashCode + 31) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (obj4 != null ? obj4.hashCode() : 0)) * 31) + (obj5 != null ? obj5.hashCode() : 0);
    }
}
