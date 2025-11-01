package p000X;

/* renamed from: X.2BA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2BA implements InterfaceC876946j {
    public static C2BA A00;

    public static synchronized C2BA A00() {
        C2BA c2ba;
        c2ba = A00;
        if (c2ba == null) {
            c2ba = new C2BA();
            A00 = c2ba;
        }
        return c2ba;
    }
}
