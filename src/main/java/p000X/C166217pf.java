package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166217pf extends C0RQ implements Function1 {
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ C140626hx $this_hScrollXmaFeature;
    public final /* synthetic */ boolean $disableBubbleForMessageText = false;
    public final /* synthetic */ InterfaceC22051Aen $customizedMessageTextFontSizeStrategy = null;
    public final /* synthetic */ AnonymousClass277 $customizedMessageTextVerticalPaddingEdge = null;
    public final /* synthetic */ AnonymousClass277 $customizedMessageTextHorizontalPaddingEdge = null;
    public final /* synthetic */ boolean $disableMaxWidth = false;
    public final /* synthetic */ float $bubbleEndMarginDip = 0.0f;
    public final /* synthetic */ C188138tl $collapseTextParams = null;
    public final /* synthetic */ AbstractC187958sr $textSpannableManager = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C166217pf(MigColorScheme migColorScheme, C140626hx c140626hx) {
        super(1);
        this.$this_hScrollXmaFeature = c140626hx;
        this.$colorScheme = migColorScheme;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
        C24750yX.A0G(anonymousClass706, 0);
        C5W3 c5w3 = C5W3.A0Z;
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0q;
        C168047ta c168047ta = new C168047ta();
        C140626hx c140626hx = this.$this_hScrollXmaFeature;
        MigColorScheme migColorScheme = this.$colorScheme;
        boolean z = this.$disableBubbleForMessageText;
        InterfaceC22051Aen interfaceC22051Aen = this.$customizedMessageTextFontSizeStrategy;
        AnonymousClass277 anonymousClass277 = this.$customizedMessageTextVerticalPaddingEdge;
        AnonymousClass277 anonymousClass2772 = this.$customizedMessageTextHorizontalPaddingEdge;
        boolean z2 = this.$disableMaxWidth;
        anonymousClass706.A00(c5w3, C186848qi.A02(anonymousClass709, c168047ta, new C168057tb(this.$collapseTextParams, migColorScheme, interfaceC22051Aen, c140626hx, this.$textSpannableManager, anonymousClass277, anonymousClass2772, this.$bubbleEndMarginDip, z, z2)), new InterfaceC22152Agc[0]);
        return C0Es.A00;
    }
}
