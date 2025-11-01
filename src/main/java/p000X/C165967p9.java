package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.7p9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165967p9 extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $enableReuseOptimisticUri;
    public final /* synthetic */ C0K4 $ephemeralImagePostProcessorFactoryProvider;
    public final /* synthetic */ C0K4 $gestureDetector;
    public final /* synthetic */ Function1 $hotlikeLoadedCallback;
    public final /* synthetic */ C0K4 $messageLifetimeCalculator;
    public final /* synthetic */ InterfaceC22189AhI $overlayFactory;
    public final /* synthetic */ InterfaceC22076AfC $photoRetryCallback;
    public final /* synthetic */ boolean $shouldEnableLottieRendering = true;
    public final /* synthetic */ C08Q $stickerLoadedCallback;
    public final /* synthetic */ C0K4 $stickerMessageFactory;
    public final /* synthetic */ C140626hx $this_stickerMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C165967p9(C140626hx c140626hx, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, C0K4 c0k4, C0K4 c0k42, C0K4 c0k43, C0K4 c0k44, Function1 function1, C08Q c08q, boolean z) {
        super(1);
        this.$this_stickerMessageFeature = c140626hx;
        this.$ephemeralImagePostProcessorFactoryProvider = c0k4;
        this.$overlayFactory = interfaceC22189AhI;
        this.$photoRetryCallback = interfaceC22076AfC;
        this.$enableReuseOptimisticUri = z;
        this.$stickerLoadedCallback = c08q;
        this.$messageLifetimeCalculator = c0k42;
        this.$gestureDetector = c0k43;
        this.$stickerMessageFactory = c0k44;
        this.$hotlikeLoadedCallback = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
        C24750yX.A0G(anonymousClass706, 0);
        C5W3 c5w3 = C5W3.A0N;
        C140626hx c140626hx = this.$this_stickerMessageFeature;
        C0K4 c0k4 = this.$ephemeralImagePostProcessorFactoryProvider;
        boolean z = this.$shouldEnableLottieRendering;
        anonymousClass706.A04(c5w3, new C187538rx(c140626hx, this.$overlayFactory, this.$photoRetryCallback, c0k4, this.$stickerLoadedCallback, z, this.$enableReuseOptimisticUri));
        C5W3 c5w32 = C5W3.A0O;
        C140626hx c140626hx2 = this.$this_stickerMessageFeature;
        C0K4 c0k42 = this.$ephemeralImagePostProcessorFactoryProvider;
        C0K4 c0k43 = this.$messageLifetimeCalculator;
        C0K4 c0k44 = this.$gestureDetector;
        C0K4 c0k45 = this.$stickerMessageFactory;
        anonymousClass706.A04(c5w32, new C22432AlW(c140626hx2, this.$overlayFactory, this.$photoRetryCallback, c0k42, c0k43, c0k44, c0k45, this.$hotlikeLoadedCallback, this.$stickerLoadedCallback));
        return C0Es.A00;
    }
}
