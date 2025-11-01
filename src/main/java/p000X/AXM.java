package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AXM extends C0RQ implements Function0 {
    public final /* synthetic */ C188138tl $collapseTextParams;
    public final /* synthetic */ InterfaceC22051Aen $customizedTextMessageFontSizeStrategy;
    public final /* synthetic */ boolean $disableAuthorMessageHorizontalPadding;
    public final /* synthetic */ boolean $disableAuthorMessageMinHeight;
    public final /* synthetic */ boolean $disableAuthorMessageVerticalPadding;
    public final /* synthetic */ boolean $disableMessageHorizontalPadding;
    public final /* synthetic */ boolean $disableMinimallyWide;
    public final /* synthetic */ boolean $disableUserMessageBottomPadding;
    public final /* synthetic */ boolean $isFullWidthWithoutMargin;
    public final /* synthetic */ AnonymousClass277 $otherUserMessageVerticalPaddingEdge;
    public final /* synthetic */ boolean $shouldFullWidthAiBotMessage;
    public final /* synthetic */ boolean $shouldRenderAuthorMessageBold;
    public final /* synthetic */ C140626hx $this_aiBotTextMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXM(C188138tl c188138tl, InterfaceC22051Aen interfaceC22051Aen, C140626hx c140626hx, AnonymousClass277 anonymousClass277, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        super(0);
        this.$this_aiBotTextMessageFeature = c140626hx;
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
        C140626hx c140626hx = this.$this_aiBotTextMessageFeature;
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        C148046vF c148046vFAfb = c140626hx.A07.Afb();
        InterfaceC22051Aen c169237vb = this.$customizedTextMessageFontSizeStrategy;
        if (c169237vb == null) {
            c169237vb = new C169237vb(null, null, 1);
        }
        boolean z = this.$shouldFullWidthAiBotMessage;
        boolean z2 = this.$isFullWidthWithoutMargin;
        boolean z3 = this.$shouldRenderAuthorMessageBold;
        boolean z4 = this.$disableAuthorMessageVerticalPadding;
        boolean z5 = this.$disableMessageHorizontalPadding;
        boolean z6 = this.$disableAuthorMessageHorizontalPadding;
        boolean z7 = this.$disableAuthorMessageMinHeight;
        boolean z8 = this.$disableUserMessageBottomPadding;
        return new C169287vh(this.$collapseTextParams, c169237vb, interfaceC22348Ak9Af7, c148046vFAfb, this.$otherUserMessageVerticalPaddingEdge, false, false, z, z2, z3, z4, z5, z6, z7, z8, this.$disableMinimallyWide);
    }
}
