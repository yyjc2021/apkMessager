package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168097tf extends C0RQ implements Function0 {
    public final /* synthetic */ InterfaceC21912AcW $bodyAccessoryFactory;
    public final /* synthetic */ C188138tl $collapseTextParams;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ Function0 $ctaHandlerProvider;
    public final /* synthetic */ InterfaceC22051Aen $customizedTextMessageFontSizeStrategy;
    public final /* synthetic */ AnonymousClass277 $customizedTextMessageVerticalPaddingEdge;
    public final /* synthetic */ boolean $disableMessageHorizontalPadding;
    public final /* synthetic */ boolean $isBackgroundForMessageTextDisabled;
    public final /* synthetic */ Integer $maxSubTitleLines;
    public final /* synthetic */ Integer $maxTitleLines;
    public final /* synthetic */ InterfaceC21913AcX $mediaRenderingConfigurationFactory;
    public final /* synthetic */ Float $profileHeaderBottomMargin;
    public final /* synthetic */ boolean $shouldEnableFaviconResizing;
    public final /* synthetic */ AbstractC187958sr $textSpannableManager;
    public final /* synthetic */ C140626hx $this_standardXmaFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C168097tf(C188138tl c188138tl, MigColorScheme migColorScheme, InterfaceC22051Aen interfaceC22051Aen, C140626hx c140626hx, AbstractC187958sr abstractC187958sr, InterfaceC21912AcW interfaceC21912AcW, InterfaceC21913AcX interfaceC21913AcX, AnonymousClass277 anonymousClass277, Float f, Integer num, Integer num2, Function0 function0, boolean z, boolean z2, boolean z3) {
        super(0);
        this.$this_standardXmaFeature = c140626hx;
        this.$ctaHandlerProvider = function0;
        this.$colorScheme = migColorScheme;
        this.$mediaRenderingConfigurationFactory = interfaceC21913AcX;
        this.$textSpannableManager = abstractC187958sr;
        this.$bodyAccessoryFactory = interfaceC21912AcW;
        this.$isBackgroundForMessageTextDisabled = z;
        this.$customizedTextMessageFontSizeStrategy = interfaceC22051Aen;
        this.$customizedTextMessageVerticalPaddingEdge = anonymousClass277;
        this.$disableMessageHorizontalPadding = z2;
        this.$shouldEnableFaviconResizing = z3;
        this.$maxTitleLines = num;
        this.$maxSubTitleLines = num2;
        this.$profileHeaderBottomMargin = f;
        this.$collapseTextParams = c188138tl;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = ((InterfaceC22349AkA) this.$this_standardXmaFeature.A07).Af7();
        InterfaceC22078AfE interfaceC22078AfE = (InterfaceC22078AfE) this.$ctaHandlerProvider.invoke();
        C140626hx c140626hx = this.$this_standardXmaFeature;
        InterfaceC875945w interfaceC875945wAmx = c140626hx.Amx();
        InterfaceC22278Aiy interfaceC22278AiyAqS = c140626hx.AqS();
        C140626hx c140626hx2 = this.$this_standardXmaFeature;
        InterfaceC147926v3 interfaceC147926v3AyX = c140626hx2.AyX();
        boolean zBDt = c140626hx2.BDt();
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
        return new C84O(this.$collapseTextParams, migColorScheme, C83N.A02, interfaceC875945wAmx, interfaceC22051Aen, interfaceC22278AiyAqS, interfaceC22348Ak9Af7, abstractC187958sr, interfaceC21912AcW, interfaceC22078AfE, interfaceC21913AcX, interfaceC147926v3AyX, anonymousClass277, this.$profileHeaderBottomMargin, num, num2, zBDt, z, z2, z3);
    }
}
