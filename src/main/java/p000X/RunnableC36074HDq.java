package p000X;

/* renamed from: X.HDq */
/* loaded from: classes7.dex */
public final class RunnableC36074HDq implements Runnable {
    public static final String __redex_internal_original_name = "MontageStickerArtPickerLoader$QueryListener$onNonCancellationFailure$1";
    public final /* synthetic */ C30615EWh A00;
    public final /* synthetic */ C42360K4o A01;
    public final /* synthetic */ Throwable A02;

    public RunnableC36074HDq(C30615EWh c30615EWh, C42360K4o c42360K4o, Throwable th) {
        this.A01 = c42360K4o;
        this.A00 = c30615EWh;
        this.A02 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4G2 c4g2 = this.A01.A00;
        if (c4g2 != null) {
            c4g2.CCM(this.A00.A00, this.A02);
        }
    }
}
