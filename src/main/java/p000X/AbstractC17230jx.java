package p000X;

/* renamed from: X.0jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17230jx {
    public static void A00(Throwable th) {
        Class cls = Error.class;
        if (!cls.isInstance(th)) {
            cls = RuntimeException.class;
            if (!cls.isInstance(th)) {
                throw AnonymousClass001.A0U(th);
            }
        }
        throw ((Throwable) cls.cast(th));
    }
}
