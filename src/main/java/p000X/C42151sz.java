package p000X;

/* renamed from: X.1sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42151sz {
    public static boolean A00;

    public static synchronized void A00() {
        if (!A00) {
            C20050pB.loadLibrary("msysjniinfra");
            A00 = true;
        }
    }
}
