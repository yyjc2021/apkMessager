package p000X;

/* renamed from: X.1US, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1US {
    public static boolean A00;

    public static synchronized void A00() {
        if (!A00) {
            C20050pB.loadLibrary("msysjniinfranosqlite");
            A00 = true;
        }
    }
}
