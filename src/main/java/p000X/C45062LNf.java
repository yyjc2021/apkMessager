package p000X;

/* renamed from: X.LNf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45062LNf extends C44U {
    public static volatile C45062LNf A00;

    public static C45062LNf A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C45062LNf.class) {
                if (A00 == null) {
                    A00 = new C45062LNf(c35291fi);
                }
            }
        }
        return A00;
    }
}
