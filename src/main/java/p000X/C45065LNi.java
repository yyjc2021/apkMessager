package p000X;

/* renamed from: X.LNi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45065LNi extends C44U {
    public static volatile C45065LNi A00;

    public static C45065LNi A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C45065LNi.class) {
                if (A00 == null) {
                    A00 = new C45065LNi(c35291fi);
                }
            }
        }
        return A00;
    }
}
