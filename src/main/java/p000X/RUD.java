package p000X;

/* loaded from: classes10.dex */
public final class RUD implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onSendBytesUsingPostRequest$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ R4W A01;
    public final /* synthetic */ boolean A02;

    public RUD(R4W r4w, long j, boolean z) {
        this.A01 = r4w;
        this.A00 = j;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.CTI(this.A00, this.A02);
    }
}
