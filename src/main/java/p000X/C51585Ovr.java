package p000X;

/* renamed from: X.Ovr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51585Ovr extends C44U {
    public static volatile C51585Ovr A00;

    public static C51585Ovr A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C51585Ovr.class) {
                if (A00 == null) {
                    A00 = new C51585Ovr(c35291fi);
                }
            }
        }
        return A00;
    }
}
