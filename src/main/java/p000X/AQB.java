package p000X;

/* loaded from: classes5.dex */
public final class AQB implements Runnable {
    public static final String __redex_internal_original_name = "RtcMediaGridView$onSizeChanged$1";
    public final /* synthetic */ C197599Tm A00;

    public AQB(C197599Tm c197599Tm) {
        this.A00 = c197599Tm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.requestLayout();
    }
}
