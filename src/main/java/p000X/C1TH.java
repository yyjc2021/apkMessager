package p000X;

/* renamed from: X.1TH */
/* loaded from: classes2.dex */
public final class C1TH {
    public static boolean A00;

    public static synchronized void A00() {
        if (!A00) {
            C20050pB.loadLibrary("msysjni");
            A00 = true;
        }
    }
}
