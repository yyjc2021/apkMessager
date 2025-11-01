package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.8rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187538rx extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $enableReuseOptimisticUri;
    public final /* synthetic */ C0K4 $ephemeralImagePostProcessorFactoryProvider;
    public final /* synthetic */ InterfaceC22189AhI $overlayFactory;
    public final /* synthetic */ InterfaceC22076AfC $photoRetryCallback;
    public final /* synthetic */ boolean $shouldEnableLottieRendering;
    public final /* synthetic */ C08Q $stickerLoadedCallback;
    public final /* synthetic */ C140626hx $this_stickerMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187538rx(C140626hx c140626hx, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, C0K4 c0k4, C08Q c08q, boolean z, boolean z2) {
        super(0);
        this.$this_stickerMessageFeature = c140626hx;
        this.$ephemeralImagePostProcessorFactoryProvider = c0k4;
        this.$shouldEnableLottieRendering = z;
        this.$overlayFactory = interfaceC22189AhI;
        this.$photoRetryCallback = interfaceC22076AfC;
        this.$enableReuseOptimisticUri = z2;
        this.$stickerLoadedCallback = c08q;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C140626hx c140626hx = this.$this_stickerMessageFeature;
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0Y;
        C0K4 c0k4 = this.$ephemeralImagePostProcessorFactoryProvider;
        boolean z = this.$shouldEnableLottieRendering;
        return C186848qi.A02(anonymousClass709, C149366xb.A00, new HTQ(c140626hx, c0k4, this.$overlayFactory, this.$photoRetryCallback, this.$stickerLoadedCallback, 0, z, this.$enableReuseOptimisticUri));
    }
}
