package p000X;

/* renamed from: X.HDf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36063HDf implements Runnable {
    public static final String __redex_internal_original_name = "GroupIdMobileConfigFetcher$createLiveData$1$onActive$1";
    public final /* synthetic */ C30459EOh A00;
    public final /* synthetic */ C34077G3o A01;
    public final /* synthetic */ String A02;

    public RunnableC36063HDf(C30459EOh c30459EOh, C34077G3o c34077G3o, String str) {
        this.A01 = c34077G3o;
        this.A02 = str;
        this.A00 = c30459EOh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34077G3o c34077G3o = this.A01;
        InterfaceC90144Im interfaceC90144ImAxm = ((C94674c1) C273418w.A0D(c34077G3o.A02)).A00(this.A02).Axm();
        C30459EOh c30459EOh = this.A00;
        C94744c8 c94744c8 = new C94744c8();
        c94744c8.A01 = new GwV(c30459EOh, c34077G3o);
        c94744c8.A05 = true;
        interfaceC90144ImAxm.updateConfigs(c94744c8);
    }
}
