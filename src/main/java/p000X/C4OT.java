package p000X;

/* renamed from: X.4OT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4OT extends C44U {
    public static volatile C4OT A00;

    public static C4OT A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C4OT.class) {
                if (A00 == null) {
                    A00 = new C4OT(c35291fi);
                }
            }
        }
        return A00;
    }
}
