package p000X;

/* renamed from: X.LNo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45071LNo extends C44U {
    public static volatile C45071LNo A00;

    public static C45071LNo A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C45071LNo.class) {
                if (A00 == null) {
                    A00 = new C45071LNo(c35291fi);
                }
            }
        }
        return A00;
    }
}
