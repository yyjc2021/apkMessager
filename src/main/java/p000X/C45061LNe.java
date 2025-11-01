package p000X;

/* renamed from: X.LNe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45061LNe extends C44U {
    public static volatile C45061LNe A00;

    public static C45061LNe A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C45061LNe.class) {
                if (A00 == null) {
                    A00 = new C45061LNe(c35291fi);
                }
            }
        }
        return A00;
    }
}
