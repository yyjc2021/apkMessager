package p000X;

/* renamed from: X.RVp */
/* loaded from: classes10.dex */
public final class RunnableC54982RVp implements Runnable {
    public static final String __redex_internal_original_name = "InternalPhotoPostCaptureController$9";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ QEK A05;
    public final /* synthetic */ C53874Qhl A06;

    public RunnableC54982RVp(QEK qek, C53874Qhl c53874Qhl, int i, int i2, int i3, int i4, int i5) {
        this.A06 = c53874Qhl;
        this.A01 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A05 = qek;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53874Qhl.A02(this.A05, this.A06, this.A01, this.A02, this.A00, this.A04, this.A03);
    }
}
