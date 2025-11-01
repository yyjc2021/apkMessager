package p000X;

/* renamed from: X.TwO */
/* loaded from: classes11.dex */
public final class RunnableC59727TwO implements Runnable {
    public static final String __redex_internal_original_name = "HeadersRequestProviderImpl$2";
    public final /* synthetic */ OWG A00;
    public final /* synthetic */ C110745Hh A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public RunnableC59727TwO(OWG owg, C110745Hh c110745Hh, String str, String str2, boolean z) {
        this.A01 = c110745Hh;
        this.A03 = str;
        this.A04 = z;
        this.A00 = owg;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((NFE) this.A01.A00.get()).A00(this.A00, this.A03, this.A02, this.A04);
    }
}
