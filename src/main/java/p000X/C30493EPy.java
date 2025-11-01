package p000X;

/* renamed from: X.EPy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30493EPy extends C44U {
    public static volatile C30493EPy A00;

    public static C30493EPy A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C30493EPy.class) {
                if (A00 == null) {
                    A00 = new C30493EPy(c35291fi);
                }
            }
        }
        return A00;
    }
}
