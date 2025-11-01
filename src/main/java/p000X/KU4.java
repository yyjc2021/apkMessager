package p000X;

/* loaded from: classes8.dex */
public final class KU4 implements Runnable {
    public static final String __redex_internal_original_name = "MediaStoreInitialData$commitToStore$2";
    public final /* synthetic */ C42751KJy A00;
    public final /* synthetic */ String A01;

    public KU4(C42751KJy c42751KJy, String str) {
        this.A01 = str;
        this.A00 = c42751KJy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.remove(this.A01);
    }
}
