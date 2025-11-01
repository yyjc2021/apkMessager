package p000X;

/* loaded from: classes10.dex */
public final class QU5 {
    public static volatile boolean A00;

    public static synchronized void A00() {
        if (!A00) {
            C20050pB.loadLibrary("arstandalonetracking-native-android");
            A00 = true;
        }
    }
}
