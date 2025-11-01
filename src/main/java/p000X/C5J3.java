package p000X;

/* renamed from: X.5J3, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5J3 {
    public static final int A00;

    static {
        Object c0ak;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            C24750yX.A0C(property);
            c0ak = AbstractC18180ln.A0e(property);
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        if (c0ak instanceof C0AK) {
            c0ak = null;
        }
        Number number = (Number) c0ak;
        A00 = number != null ? number.intValue() : 2097152;
    }
}
