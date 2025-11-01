package p000X;

/* renamed from: X.OkA */
/* loaded from: classes10.dex */
public final /* synthetic */ class RunnableC51104OkA implements Runnable {
    public static final String __redex_internal_original_name = "VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C6KT A01;
    public final /* synthetic */ String A02;

    public /* synthetic */ RunnableC51104OkA(C6KT c6kt, String str, long j) {
        this.A01 = c6kt;
        this.A02 = str;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6KT c6kt = this.A01;
        String str = this.A02;
        long j = this.A00;
        InterfaceC56023RuT interfaceC56023RuT = ((C6K2) c6kt.A01).A09;
        interfaceC56023RuT.BDJ().Bzc(j, str, true);
        interfaceC56023RuT.CyK(true, str);
    }
}
