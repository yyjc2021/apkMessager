package p000X;

/* loaded from: classes8.dex */
public final class KR7 implements Runnable {
    public static final String __redex_internal_original_name = "ImageFetchSubscriber$invalidate$1";
    public final /* synthetic */ C37127Hiy A00;

    public KR7(C37127Hiy c37127Hiy) {
        this.A00 = c37127Hiy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.invalidateSelf();
    }
}
