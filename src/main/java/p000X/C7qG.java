package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7qG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7qG extends C0RQ implements Function1 {
    public final /* synthetic */ InterfaceC21912AcW $bodyAccessoryFactory;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ Function0 $ctaHandlerProvider;
    public final /* synthetic */ InterfaceC21913AcX $mediaRenderingConfigurationFactory;
    public final /* synthetic */ AbstractC187958sr $textSpannableManager;
    public final /* synthetic */ C140626hx $this_standardXmaFeature;
    public final /* synthetic */ boolean $isBackgroundForMessageTextDisabled = false;
    public final /* synthetic */ InterfaceC22051Aen $customizedTextMessageFontSizeStrategy = null;
    public final /* synthetic */ AnonymousClass277 $customizedTextMessageVerticalPaddingEdge = null;
    public final /* synthetic */ boolean $disableMessageHorizontalPadding = false;
    public final /* synthetic */ boolean $shouldEnableFaviconResizing = true;
    public final /* synthetic */ Integer $maxTitleLines = null;
    public final /* synthetic */ Integer $maxSubTitleLines = null;
    public final /* synthetic */ Float $profileHeaderBottomMargin = null;
    public final /* synthetic */ C188138tl $collapseTextParams = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7qG(MigColorScheme migColorScheme, C140626hx c140626hx, AbstractC187958sr abstractC187958sr, InterfaceC21912AcW interfaceC21912AcW, InterfaceC21913AcX interfaceC21913AcX, Function0 function0) {
        super(1);
        this.$this_standardXmaFeature = c140626hx;
        this.$ctaHandlerProvider = function0;
        this.$colorScheme = migColorScheme;
        this.$mediaRenderingConfigurationFactory = interfaceC21913AcX;
        this.$textSpannableManager = abstractC187958sr;
        this.$bodyAccessoryFactory = interfaceC21912AcW;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
        C24750yX.A0G(anonymousClass706, 0);
        C5W3 c5w3 = C5W3.A0Z;
        C140626hx c140626hx = this.$this_standardXmaFeature;
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0q;
        Function0 function0 = this.$ctaHandlerProvider;
        MigColorScheme migColorScheme = this.$colorScheme;
        InterfaceC21913AcX interfaceC21913AcX = this.$mediaRenderingConfigurationFactory;
        AbstractC187958sr abstractC187958sr = this.$textSpannableManager;
        InterfaceC21912AcW interfaceC21912AcW = this.$bodyAccessoryFactory;
        boolean z = this.$isBackgroundForMessageTextDisabled;
        InterfaceC22051Aen interfaceC22051Aen = this.$customizedTextMessageFontSizeStrategy;
        AnonymousClass277 anonymousClass277 = this.$customizedTextMessageVerticalPaddingEdge;
        boolean z2 = this.$disableMessageHorizontalPadding;
        boolean z3 = this.$shouldEnableFaviconResizing;
        Integer num = this.$maxTitleLines;
        Integer num2 = this.$maxSubTitleLines;
        anonymousClass706.A00(c5w3, C186848qi.A02(anonymousClass709, C149366xb.A00, new C168097tf(this.$collapseTextParams, migColorScheme, interfaceC22051Aen, c140626hx, abstractC187958sr, interfaceC21912AcW, interfaceC21913AcX, anonymousClass277, this.$profileHeaderBottomMargin, num, num2, function0, z, z2, z3)), new InterfaceC22152Agc[0]);
        return C0Es.A00;
    }
}
