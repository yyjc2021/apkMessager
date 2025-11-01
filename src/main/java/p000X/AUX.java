package p000X;

/* loaded from: classes5.dex */
public final class AUX implements Runnable {
    public static final String __redex_internal_original_name = "MarketplaceMessagingLogger$logBannerCTAImpressionFromActionContentBlob$1";
    public final /* synthetic */ A21 A00;
    public final /* synthetic */ Long A01;
    public final /* synthetic */ String A02;

    public AUX(A21 a21, Long l, String str) {
        this.A00 = a21;
        this.A02 = str;
        this.A01 = l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A21 a21 = this.A00;
        String strA00 = A21.A00(this.A02);
        Long l = this.A01;
        if (strA00 == null || strA00.length() == 0) {
            return;
        }
        C273418w.A0E(a21.A00).execute(new ATG(l, strA00));
    }
}
