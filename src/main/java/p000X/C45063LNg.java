package p000X;

/* renamed from: X.LNg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45063LNg extends C44U {
    public static volatile C45063LNg A00;

    public static C45063LNg A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C45063LNg.class) {
                if (A00 == null) {
                    A00 = new C45063LNg(c35291fi);
                }
            }
        }
        return A00;
    }
}
