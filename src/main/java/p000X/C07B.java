package p000X;

/* renamed from: X.07B */
/* loaded from: classes.dex */
public final class C07B {
    public final synchronized C07A A01() {
        C07A c07a;
        c07a = C07A.A0W;
        if (c07a == null) {
            c07a = new C07A();
            C07A.A0W = c07a;
        }
        return c07a;
    }

    public static final int A00(Class cls, String str) throws IllegalAccessException, IllegalArgumentException {
        Object obj = AnonymousClass001.A0s(cls, str).get(null);
        if (obj != null) {
            return AnonymousClass001.A01(obj);
        }
        throw AnonymousClass001.A0O();
    }
}
