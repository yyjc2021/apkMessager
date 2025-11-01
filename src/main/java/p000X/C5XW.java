package p000X;

/* renamed from: X.5XW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5XW {
    public static boolean A00;

    public static synchronized void A00() {
        if (!A00) {
            C20050pB.loadLibrary("advancedcryptometadataproviderjni");
            A00 = true;
        }
    }
}
