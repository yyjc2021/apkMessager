package p000X;

/* renamed from: X.HuT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37654HuT extends C44U {
    public static volatile C37654HuT A00;

    public static C37654HuT A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C37654HuT.class) {
                if (A00 == null) {
                    A00 = new C37654HuT(c35291fi);
                }
            }
        }
        return A00;
    }
}
