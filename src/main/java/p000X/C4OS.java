package p000X;

/* renamed from: X.4OS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4OS extends C44U {
    public static volatile C4OS A00;

    public static C4OS A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C4OS.class) {
                if (A00 == null) {
                    A00 = new C4OS(c35291fi);
                }
            }
        }
        return A00;
    }
}
