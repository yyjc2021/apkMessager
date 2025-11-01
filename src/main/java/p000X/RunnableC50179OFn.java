package p000X;

/* renamed from: X.OFn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50179OFn implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchFb4aMarkerStateHelper$enqueueMarkerPoint$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C139446fu A01;
    public final /* synthetic */ Pf2 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public RunnableC50179OFn(C139446fu c139446fu, Pf2 pf2, String str, String str2, String str3, long j) {
        this.A01 = c139446fu;
        this.A05 = str;
        this.A04 = str2;
        this.A03 = str3;
        this.A02 = pf2;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C139446fu.A01(this.A01, this.A02, this.A05, this.A04, this.A03, this.A00);
    }
}
