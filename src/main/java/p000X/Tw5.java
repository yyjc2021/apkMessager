package p000X;

/* loaded from: classes11.dex */
public final class Tw5 implements Runnable {
    public static final String __redex_internal_original_name = "MicroTimerServiceHandler$1";
    public final /* synthetic */ U8U A00;
    public final /* synthetic */ SOJ A01;
    public final /* synthetic */ C59317Tm9 A02;

    public Tw5(U8U u8u, SOJ soj, C59317Tm9 c59317Tm9) {
        this.A02 = c59317Tm9;
        this.A00 = u8u;
        this.A01 = soj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.AOu(new C56656SNn(this.A01));
    }
}
