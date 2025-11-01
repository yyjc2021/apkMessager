package p000X;

/* renamed from: X.0AX, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0AX {
    public static final C0AK A00(Throwable th) {
        C24750yX.A0G(th, 0);
        return new C0AK(th);
    }

    public static final void A01(Object obj) {
        if (obj instanceof C0AK) {
            throw ((C0AK) obj).exception;
        }
    }
}
