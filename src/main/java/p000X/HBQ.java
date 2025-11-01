package p000X;

/* loaded from: classes7.dex */
public final class HBQ implements Runnable {
    public static final String __redex_internal_original_name = "MusicLibraryDownloadHelper$downloadLyrics$1$onFailure$1";
    public final /* synthetic */ HQJ A00;

    public HBQ(HQJ hqj) {
        this.A00 = hqj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.C4b("query failure");
    }
}
