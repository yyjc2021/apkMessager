package p000X;

/* renamed from: X.4NX, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4NX {
    public static final InterfaceC881448s A00(Class cls) {
        C24750yX.A0G(cls, 0);
        try {
            Object obj = cls.getDeclaredField("CONVERTER").get(null);
            if (obj != null) {
                return (InterfaceC881448s) obj;
            }
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.djinni.msys.infra.McfReference.McfTypeConverter<T of com.facebook.rp.platform.statemanagement.rpstate.RpStateKt.getConverter>");
            throw C0RU.createAndThrow();
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
