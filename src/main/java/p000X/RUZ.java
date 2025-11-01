package p000X;

/* loaded from: classes10.dex */
public final class RUZ implements Runnable {
    public static final String __redex_internal_original_name = "InternalPhotoPostCaptureController$8";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ QEK A02;
    public final /* synthetic */ C53874Qhl A03;

    public RUZ(QEK qek, C53874Qhl c53874Qhl, int i, int i2) {
        this.A03 = c53874Qhl;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = qek;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53874Qhl.A01(this.A02, this.A03, this.A01, this.A00);
    }
}
