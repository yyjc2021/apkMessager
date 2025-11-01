package p000X;

/* loaded from: classes10.dex */
public final class RSB implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onTransferStatisticUpdate$1";
    public final /* synthetic */ QPH A00;
    public final /* synthetic */ R4W A01;

    public RSB(QPH qph, R4W r4w) {
        this.A01 = r4w;
        this.A00 = qph;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.CbM(this.A00);
    }
}
