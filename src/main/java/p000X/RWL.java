package p000X;

/* loaded from: classes10.dex */
public final class RWL implements Runnable {
    public static final RWL A00 = new RWL();
    public static final String __redex_internal_original_name = "YuvLib$1";

    @Override // java.lang.Runnable
    public final void run() {
        C20050pB.loadLibrary("fb_libyuv_jni");
    }
}
