package p000X;

/* loaded from: classes7.dex */
public final class EQ1 extends C44U {
    public static volatile EQ1 A00;

    public static EQ1 A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (EQ1.class) {
                if (A00 == null) {
                    A00 = new EQ1(c35291fi);
                }
            }
        }
        return A00;
    }
}
