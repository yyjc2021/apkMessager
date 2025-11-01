package p000X;

/* loaded from: classes8.dex */
public final class KV6 implements Runnable {
    public static final String __redex_internal_original_name = "InstantGameArcadeFbIconAnimatedComponent$render$1";
    public final /* synthetic */ C479229a A00;
    public final /* synthetic */ C38512IOf A01;

    public KV6(C479229a c479229a, C38512IOf c38512IOf) {
        this.A00 = c479229a;
        this.A01 = c38512IOf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C479229a c479229a = this.A00;
        C123285rG c123285rG = new C123285rG();
        InterfaceC89594Fw interfaceC89594Fw = C38512IOf.A02;
        c123285rG.A02 = interfaceC89594Fw;
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("transition_key_arcade_fb_icon_text");
        AnonymousClass488 anonymousClass488 = C2IU.A06;
        c51932RwA02.A03(anonymousClass488);
        c51932RwA02.A01(0.0f);
        c51932RwA02.A02(0.0f);
        c51932RwA02.A02 = interfaceC89594Fw;
        AnonymousClass488 anonymousClass4882 = C2IU.A00;
        c51932RwA02.A03(anonymousClass4882);
        c51932RwA02.A01(0.0f);
        c51932RwA02.A02(0.0f);
        c51932RwA02.A02 = interfaceC89594Fw;
        C51932Rw c51932RwA022 = AbstractC51872Rq.A02("transtion_key_arcade_fb_icon_background");
        c51932RwA022.A03(anonymousClass488);
        c51932RwA022.A01(32.0f);
        c51932RwA022.A02(32.0f);
        c51932RwA022.A02 = interfaceC89594Fw;
        c51932RwA022.A03(anonymousClass4882);
        AbstractC22358AkJ.A1J(c51932RwA022);
        c51932RwA022.A02 = interfaceC89594Fw;
        C2S1.A00(c479229a, new C123295rH(c123285rG, c51932RwA02, c51932RwA022));
    }
}
