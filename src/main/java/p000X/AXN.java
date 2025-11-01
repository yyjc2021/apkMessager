package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AXN extends C0RQ implements Function0 {
    public final /* synthetic */ C188138tl $collapseTextParams;
    public final /* synthetic */ InterfaceC22051Aen $customizedTextMessageFontSizeStrategy;
    public final /* synthetic */ boolean $disableAuthorMessageHorizontalPadding;
    public final /* synthetic */ boolean $disableAuthorMessageMinHeight;
    public final /* synthetic */ boolean $disableAuthorMessageVerticalPadding;
    public final /* synthetic */ boolean $disableMessageHorizontalPadding;
    public final /* synthetic */ boolean $disableMinimallyWide;
    public final /* synthetic */ boolean $disableUserMessageBottomPadding;
    public final /* synthetic */ C1513072c $emojiTextSpannableManager;
    public final /* synthetic */ boolean $isFullWidthWithoutMargin;
    public final /* synthetic */ AnonymousClass277 $otherUserMessageVerticalPaddingEdge;
    public final /* synthetic */ boolean $shouldFullWidthAiBotMessage;
    public final /* synthetic */ boolean $shouldRenderAuthorMessageBold;
    public final /* synthetic */ C140626hx $this_aiBotTextMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXN(C188138tl c188138tl, C1513072c c1513072c, InterfaceC22051Aen interfaceC22051Aen, C140626hx c140626hx, AnonymousClass277 anonymousClass277, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        super(0);
        this.$this_aiBotTextMessageFeature = c140626hx;
        this.$emojiTextSpannableManager = c1513072c;
        this.$customizedTextMessageFontSizeStrategy = interfaceC22051Aen;
        this.$shouldFullWidthAiBotMessage = z;
        this.$isFullWidthWithoutMargin = z2;
        this.$shouldRenderAuthorMessageBold = z3;
        this.$disableAuthorMessageVerticalPadding = z4;
        this.$disableMessageHorizontalPadding = z5;
        this.$disableAuthorMessageHorizontalPadding = z6;
        this.$disableAuthorMessageMinHeight = z7;
        this.$disableUserMessageBottomPadding = z8;
        this.$otherUserMessageVerticalPaddingEdge = anonymousClass277;
        this.$disableMinimallyWide = z9;
        this.$collapseTextParams = c188138tl;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1508570e c1508570eA02 = C186848qi.A02(AnonymousClass709.A0A, new C167757t6(), new C187258rT(this.$emojiTextSpannableManager, 35));
        C140626hx c140626hx = this.$this_aiBotTextMessageFeature;
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0e;
        InterfaceC22051Aen interfaceC22051Aen = this.$customizedTextMessageFontSizeStrategy;
        boolean z = this.$shouldFullWidthAiBotMessage;
        boolean z2 = this.$isFullWidthWithoutMargin;
        boolean z3 = this.$shouldRenderAuthorMessageBold;
        boolean z4 = this.$disableAuthorMessageVerticalPadding;
        boolean z5 = this.$disableMessageHorizontalPadding;
        boolean z6 = this.$disableAuthorMessageHorizontalPadding;
        boolean z7 = this.$disableAuthorMessageMinHeight;
        boolean z8 = this.$disableUserMessageBottomPadding;
        return AbstractC16250gj.A1H(c1508570eA02, C186848qi.A02(anonymousClass709, C149366xb.A00, new AXM(this.$collapseTextParams, interfaceC22051Aen, c140626hx, this.$otherUserMessageVerticalPaddingEdge, z, z2, z3, z4, z5, z6, z7, z8, this.$disableMinimallyWide)));
    }
}
