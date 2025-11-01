package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AlW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22432AlW extends C0RQ implements Function0 {
    public final /* synthetic */ C0K4 $ephemeralImagePostProcessorFactoryProvider;
    public final /* synthetic */ C0K4 $gestureDetector;
    public final /* synthetic */ Function1 $hotlikeLoadedCallback;
    public final /* synthetic */ C0K4 $messageLifetimeCalculator;
    public final /* synthetic */ InterfaceC22189AhI $overlayFactory;
    public final /* synthetic */ InterfaceC22076AfC $photoRetryCallback;
    public final /* synthetic */ C08Q $stickerLoadedCallback;
    public final /* synthetic */ C0K4 $stickerMessageFactory;
    public final /* synthetic */ C140626hx $this_stickerMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22432AlW(C140626hx c140626hx, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, C0K4 c0k4, C0K4 c0k42, C0K4 c0k43, C0K4 c0k44, Function1 function1, C08Q c08q) {
        super(0);
        this.$this_stickerMessageFeature = c140626hx;
        this.$ephemeralImagePostProcessorFactoryProvider = c0k4;
        this.$messageLifetimeCalculator = c0k42;
        this.$gestureDetector = c0k43;
        this.$stickerMessageFactory = c0k44;
        this.$overlayFactory = interfaceC22189AhI;
        this.$hotlikeLoadedCallback = function1;
        this.$stickerLoadedCallback = c08q;
        this.$photoRetryCallback = interfaceC22076AfC;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C140626hx c140626hx = this.$this_stickerMessageFeature;
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0a;
        C0K4 c0k4 = this.$ephemeralImagePostProcessorFactoryProvider;
        C0K4 c0k42 = this.$messageLifetimeCalculator;
        C0K4 c0k43 = this.$gestureDetector;
        C0K4 c0k44 = this.$stickerMessageFactory;
        return C186848qi.A02(anonymousClass709, C149366xb.A00, new C22498Amc(1, this.$overlayFactory, c0k4, c0k42, c140626hx, c0k43, this.$photoRetryCallback, this.$hotlikeLoadedCallback, this.$stickerLoadedCallback, c0k44));
    }
}
