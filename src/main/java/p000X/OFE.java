package p000X;

/* loaded from: classes9.dex */
public final class OFE implements Runnable {
    public static final String __redex_internal_original_name = "PttRequestImpl$5";
    public final /* synthetic */ OVC A00;
    public final /* synthetic */ NLX A01;
    public final /* synthetic */ Object A02;
    public final /* synthetic */ Throwable A03;

    public OFE(OVC ovc, NLX nlx, Object obj, Throwable th) {
        this.A01 = nlx;
        this.A00 = ovc;
        this.A02 = obj;
        this.A03 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.CQ7(this.A02, this.A03);
    }
}
