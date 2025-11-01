package p000X;

/* renamed from: X.OFs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50184OFs implements Runnable {
    public static final String __redex_internal_original_name = "ServicesMediaUploader$1";
    public final /* synthetic */ C48006Mrx A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ InterfaceC44543KyP A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ InterfaceC44543KyP A05;
    public final /* synthetic */ String A06;

    public RunnableC50184OFs(C48006Mrx c48006Mrx, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, String str) {
        this.A00 = c48006Mrx;
        this.A06 = str;
        this.A03 = interfaceC44543KyP;
        this.A01 = c36624HaZ;
        this.A04 = interfaceC44543KyP2;
        this.A02 = interfaceC44543KyP3;
        this.A05 = interfaceC44543KyP4;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48006Mrx c48006Mrx = this.A00;
        String str = this.A06;
        C18N.A14(c48006Mrx.A01).execute(new RunnableC50113OCz(c48006Mrx, new C49342NmS(this, 0), str));
    }
}
