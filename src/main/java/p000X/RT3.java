package p000X;

/* loaded from: classes10.dex */
public final class RT3 implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$25";
    public final /* synthetic */ AbstractC52316PkX A00;
    public final /* synthetic */ InterfaceC55800Rpu A01;
    public final /* synthetic */ String A02;

    public RT3(AbstractC52316PkX abstractC52316PkX, InterfaceC55800Rpu interfaceC55800Rpu, String str) {
        this.A01 = interfaceC55800Rpu;
        this.A02 = str;
        this.A00 = abstractC52316PkX;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55800Rpu interfaceC55800Rpu = this.A01;
        String str = this.A02;
        AbstractC52316PkX abstractC52316PkX = this.A00;
        C51782P2n c51782P2n = new C51782P2n(str, abstractC52316PkX, abstractC52316PkX.mErrorCode);
        c51782P2n.A05(abstractC52316PkX.mExtras);
        interfaceC55800Rpu.C3H(c51782P2n);
    }
}
