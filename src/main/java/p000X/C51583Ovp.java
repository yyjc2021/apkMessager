package p000X;

/* renamed from: X.Ovp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51583Ovp extends C44U {
    public static volatile C51583Ovp A00;

    public static C51583Ovp A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C51583Ovp.class) {
                if (A00 == null) {
                    A00 = new C51583Ovp(c35291fi);
                }
            }
        }
        return A00;
    }
}
