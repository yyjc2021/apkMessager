package p000X;

/* loaded from: classes10.dex */
public final class RTA implements Runnable {
    public static final String __redex_internal_original_name = "InternalPhotoPostCaptureController$7";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C53874Qhl A02;

    public RTA(C53874Qhl c53874Qhl, int i, int i2) {
        this.A02 = c53874Qhl;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53874Qhl c53874Qhl = this.A02;
        c53874Qhl.A01 = this.A01;
        c53874Qhl.A00 = this.A00;
    }
}
