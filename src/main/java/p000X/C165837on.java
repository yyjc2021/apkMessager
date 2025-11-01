package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7on, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165837on extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $areReactionAnimationsEnabled = false;
    public final /* synthetic */ C0K4 $customReactionSuggestionEligibility;
    public final /* synthetic */ InterfaceC22133AgJ $multiReactEligibility;
    public final /* synthetic */ InterfaceC22133AgJ $overflowPillEligibility;
    public final /* synthetic */ InterfaceC22184AhD $reactionDrawableFactory;
    public final /* synthetic */ C0K4 $reactionsClickListener;
    public final /* synthetic */ Function1 $reactionsLoadedCallback;
    public final /* synthetic */ InterfaceC22058Aeu $reactionsPileBackgroundFactory;
    public final /* synthetic */ C0K4 $reactionsSender;
    public final /* synthetic */ InterfaceC22133AgJ $reserveOrderEligibility;
    public final /* synthetic */ C0K4 $showCustomReactionIconHandler;
    public final /* synthetic */ C140626hx $this_reactionsFeature;
    public final /* synthetic */ boolean $truncateMultiReactionRows;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C165837on(InterfaceC22133AgJ interfaceC22133AgJ, InterfaceC22133AgJ interfaceC22133AgJ2, InterfaceC22133AgJ interfaceC22133AgJ3, InterfaceC22058Aeu interfaceC22058Aeu, InterfaceC22184AhD interfaceC22184AhD, C140626hx c140626hx, C0K4 c0k4, C0K4 c0k42, C0K4 c0k43, C0K4 c0k44, Function1 function1, boolean z) {
        super(0);
        this.$this_reactionsFeature = c140626hx;
        this.$reactionsClickListener = c0k4;
        this.$reactionsPileBackgroundFactory = interfaceC22058Aeu;
        this.$reactionDrawableFactory = interfaceC22184AhD;
        this.$multiReactEligibility = interfaceC22133AgJ;
        this.$overflowPillEligibility = interfaceC22133AgJ2;
        this.$reserveOrderEligibility = interfaceC22133AgJ3;
        this.$customReactionSuggestionEligibility = c0k42;
        this.$showCustomReactionIconHandler = c0k43;
        this.$reactionsSender = c0k44;
        this.$reactionsLoadedCallback = function1;
        this.$truncateMultiReactionRows = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1514072p c1514072p = (C1514072p) C272118f.A01(68538);
        C140626hx c140626hx = this.$this_reactionsFeature;
        InterfaceC22050Aem interfaceC22050Aem = c1514072p.A01(((InterfaceC22349AkA) c140626hx.A07).Ao4(), c140626hx.BIw()) ? C169617wG.A00 : C165947oy.A01;
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = this.$this_reactionsFeature.Af7();
        InterfaceC22221Ahy interfaceC22221Ahy = (InterfaceC22221Ahy) this.$reactionsClickListener.getValue();
        InterfaceC22058Aeu interfaceC22058Aeu = this.$reactionsPileBackgroundFactory;
        C169657wK c169657wK = C169657wK.A00;
        InterfaceC22184AhD interfaceC22184AhD = this.$reactionDrawableFactory;
        boolean z = this.$areReactionAnimationsEnabled;
        C169667wL c169667wL = new C169667wL();
        InterfaceC22133AgJ interfaceC22133AgJ = this.$multiReactEligibility;
        InterfaceC22133AgJ interfaceC22133AgJ2 = this.$overflowPillEligibility;
        InterfaceC22133AgJ interfaceC22133AgJ3 = this.$reserveOrderEligibility;
        AnonymousClass731 anonymousClass731 = (AnonymousClass731) this.$customReactionSuggestionEligibility.getValue();
        C169547w8 c169547w8 = (C169547w8) this.$showCustomReactionIconHandler.getValue();
        return new C169677wM(this.$this_reactionsFeature.BIw(), (InterfaceC22130AgG) this.$reactionsSender.getValue(), C7w9.A00, c169667wL, interfaceC22133AgJ, interfaceC22133AgJ2, interfaceC22133AgJ3, interfaceC22050Aem, c169547w8, AnonymousClass730.A00, interfaceC22058Aeu, interfaceC22221Ahy, interfaceC22348Ak9Af7, c169657wK, interfaceC22184AhD, anonymousClass731, this.$reactionsLoadedCallback, z, this.$truncateMultiReactionRows);
    }
}
