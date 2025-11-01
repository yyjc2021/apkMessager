package p000X;

/* loaded from: classes11.dex */
public final class Tw9 implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$4";
    public final /* synthetic */ TeX A00;
    public final /* synthetic */ TN2 A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ Object A03;

    public Tw9(TeX teX, TN2 tn2, Integer num, Object obj) {
        this.A00 = teX;
        this.A01 = tn2;
        this.A02 = num;
        this.A03 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        TeX teX = this.A00;
        synchronized (teX.A0K) {
            teX.A08.CCb(this.A01, this.A02, this.A03);
        }
    }
}
