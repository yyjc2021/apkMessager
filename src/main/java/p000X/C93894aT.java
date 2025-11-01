package p000X;

/* renamed from: X.4aT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C93894aT {
    public static boolean A00;

    public static synchronized void A00() {
        if (!A00) {
            C17950lL.loadLibrary("native-imagetranscoder");
            A00 = true;
        }
    }
}
