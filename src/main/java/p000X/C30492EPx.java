package p000X;

/* renamed from: X.EPx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30492EPx extends C44U {
    public static volatile C30492EPx A00;

    public static C30492EPx A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C30492EPx.class) {
                if (A00 == null) {
                    A00 = new C30492EPx(c35291fi);
                }
            }
        }
        return A00;
    }
}
