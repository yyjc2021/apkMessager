package p000X;

/* loaded from: classes10.dex */
public final class RS7 implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onBytesUploaded$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ R4W A01;

    public RS7(R4W r4w, long j) {
        this.A01 = r4w;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.BsM(this.A00);
    }
}
