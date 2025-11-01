package p000X;

/* loaded from: classes7.dex */
public final class EQ2 extends C44U {
    public static volatile EQ2 A00;

    public static EQ2 A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (EQ2.class) {
                if (A00 == null) {
                    A00 = new EQ2(c35291fi);
                }
            }
        }
        return A00;
    }
}
