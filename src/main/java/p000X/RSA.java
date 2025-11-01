package p000X;

/* loaded from: classes10.dex */
public final class RSA implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onProgress$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ R4W A01;

    public RSA(R4W r4w, float f) {
        this.A01 = r4w;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.CMr(this.A00);
    }
}
