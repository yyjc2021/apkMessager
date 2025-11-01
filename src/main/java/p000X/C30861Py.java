package p000X;

/* renamed from: X.1Py */
/* loaded from: classes2.dex */
public final class C30861Py {
    public static boolean A00;

    public static synchronized void A00() {
        if (!A00) {
            C20050pB.loadLibrary("msysjniinframinimal");
            A00 = true;
        }
    }
}
