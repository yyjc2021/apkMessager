package p000X;

/* renamed from: X.HuS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37653HuS extends C44U {
    public static volatile C37653HuS A00;

    public static C37653HuS A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C37653HuS.class) {
                if (A00 == null) {
                    A00 = new C37653HuS(c35291fi);
                }
            }
        }
        return A00;
    }
}
