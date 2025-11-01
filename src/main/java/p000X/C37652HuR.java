package p000X;

/* renamed from: X.HuR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37652HuR extends C44U {
    public static volatile C37652HuR A00;

    public static C37652HuR A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C37652HuR.class) {
                if (A00 == null) {
                    A00 = new C37652HuR(c35291fi);
                }
            }
        }
        return A00;
    }
}
