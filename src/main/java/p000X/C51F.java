package p000X;

/* renamed from: X.51F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C51F extends C44U {
    public static volatile C51F A00;

    public static C51F A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C51F.class) {
                if (A00 == null) {
                    A00 = new C51F(c35291fi);
                }
            }
        }
        return A00;
    }
}
