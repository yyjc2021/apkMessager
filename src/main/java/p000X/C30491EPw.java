package p000X;

/* renamed from: X.EPw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30491EPw extends C44U {
    public static volatile C30491EPw A00;

    public static C30491EPw A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C30491EPw.class) {
                if (A00 == null) {
                    A00 = new C30491EPw(c35291fi);
                }
            }
        }
        return A00;
    }
}
