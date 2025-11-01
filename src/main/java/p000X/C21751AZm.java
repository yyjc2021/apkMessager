package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.AZm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21751AZm extends C0RQ implements Function1 {
    public final /* synthetic */ C1513072c $emojiTextSpannableManager;
    public final /* synthetic */ AnonymousClass277 $otherUserMessageVerticalPaddingEdge;
    public final /* synthetic */ boolean $shouldFullWidthAiBotMessage;
    public final /* synthetic */ C140626hx $this_aiBotTextMessageFeature;
    public final /* synthetic */ InterfaceC22051Aen $customizedTextMessageFontSizeStrategy = null;
    public final /* synthetic */ boolean $isFullWidthWithoutMargin = false;
    public final /* synthetic */ boolean $shouldRenderAuthorMessageBold = false;
    public final /* synthetic */ boolean $disableAuthorMessageVerticalPadding = false;
    public final /* synthetic */ boolean $disableMessageHorizontalPadding = false;
    public final /* synthetic */ boolean $disableAuthorMessageHorizontalPadding = false;
    public final /* synthetic */ boolean $disableAuthorMessageMinHeight = false;
    public final /* synthetic */ boolean $disableUserMessageBottomPadding = false;
    public final /* synthetic */ boolean $disableMinimallyWide = false;
    public final /* synthetic */ C188138tl $collapseTextParams = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21751AZm(C1513072c c1513072c, C140626hx c140626hx, AnonymousClass277 anonymousClass277, boolean z) {
        super(1);
        this.$this_aiBotTextMessageFeature = c140626hx;
        this.$emojiTextSpannableManager = c1513072c;
        this.$shouldFullWidthAiBotMessage = z;
        this.$otherUserMessageVerticalPaddingEdge = anonymousClass277;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
        C24750yX.A0G(anonymousClass706, 0);
        C5W3 c5w3 = C5W3.A0U;
        C140626hx c140626hx = this.$this_aiBotTextMessageFeature;
        C1513072c c1513072c = this.$emojiTextSpannableManager;
        InterfaceC22051Aen interfaceC22051Aen = this.$customizedTextMessageFontSizeStrategy;
        boolean z = this.$shouldFullWidthAiBotMessage;
        boolean z2 = this.$isFullWidthWithoutMargin;
        boolean z3 = this.$shouldRenderAuthorMessageBold;
        boolean z4 = this.$disableAuthorMessageVerticalPadding;
        boolean z5 = this.$disableMessageHorizontalPadding;
        boolean z6 = this.$disableAuthorMessageHorizontalPadding;
        boolean z7 = this.$disableAuthorMessageMinHeight;
        boolean z8 = this.$disableUserMessageBottomPadding;
        anonymousClass706.A03(c5w3, new AXN(this.$collapseTextParams, c1513072c, interfaceC22051Aen, c140626hx, this.$otherUserMessageVerticalPaddingEdge, z, z2, z3, z4, z5, z6, z7, z8, this.$disableMinimallyWide));
        return C0Es.A00;
    }
}
