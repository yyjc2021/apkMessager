package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.7tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168057tb extends C0RQ implements Function0 {
    public final /* synthetic */ float $bubbleEndMarginDip;
    public final /* synthetic */ C188138tl $collapseTextParams;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ InterfaceC22051Aen $customizedMessageTextFontSizeStrategy;
    public final /* synthetic */ AnonymousClass277 $customizedMessageTextHorizontalPaddingEdge;
    public final /* synthetic */ AnonymousClass277 $customizedMessageTextVerticalPaddingEdge;
    public final /* synthetic */ boolean $disableBubbleForMessageText;
    public final /* synthetic */ boolean $disableMaxWidth;
    public final /* synthetic */ AbstractC187958sr $textSpannableManager;
    public final /* synthetic */ C140626hx $this_hScrollXmaFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C168057tb(C188138tl c188138tl, MigColorScheme migColorScheme, InterfaceC22051Aen interfaceC22051Aen, C140626hx c140626hx, AbstractC187958sr abstractC187958sr, AnonymousClass277 anonymousClass277, AnonymousClass277 anonymousClass2772, float f, boolean z, boolean z2) {
        super(0);
        this.$this_hScrollXmaFeature = c140626hx;
        this.$colorScheme = migColorScheme;
        this.$disableBubbleForMessageText = z;
        this.$customizedMessageTextFontSizeStrategy = interfaceC22051Aen;
        this.$customizedMessageTextVerticalPaddingEdge = anonymousClass277;
        this.$customizedMessageTextHorizontalPaddingEdge = anonymousClass2772;
        this.$disableMaxWidth = z2;
        this.$bubbleEndMarginDip = f;
        this.$collapseTextParams = c188138tl;
        this.$textSpannableManager = abstractC187958sr;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C140626hx c140626hx = this.$this_hScrollXmaFeature;
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        MigColorScheme migColorScheme = this.$colorScheme;
        InterfaceC875945w interfaceC875945wAmx = c140626hx.Amx();
        boolean z = this.$disableBubbleForMessageText;
        InterfaceC22051Aen interfaceC22051Aen = this.$customizedMessageTextFontSizeStrategy;
        AnonymousClass277 anonymousClass277 = this.$customizedMessageTextVerticalPaddingEdge;
        AnonymousClass277 anonymousClass2772 = this.$customizedMessageTextHorizontalPaddingEdge;
        boolean z2 = this.$disableMaxWidth;
        float f = this.$bubbleEndMarginDip;
        C188138tl c188138tl = this.$collapseTextParams;
        AbstractC187958sr abstractC187958sr = this.$textSpannableManager;
        C18Q.A0W(interfaceC22348Ak9Af7, migColorScheme, interfaceC875945wAmx);
        C21425AMf c21425AMf = new C21425AMf();
        c21425AMf.A06 = interfaceC22348Ak9Af7;
        c21425AMf.A02 = migColorScheme;
        c21425AMf.A04 = interfaceC875945wAmx;
        c21425AMf.A0B = z;
        c21425AMf.A05 = interfaceC22051Aen;
        c21425AMf.A0A = anonymousClass277;
        c21425AMf.A09 = anonymousClass2772;
        c21425AMf.A0C = z2;
        c21425AMf.A00 = f;
        c21425AMf.A01 = c188138tl;
        c21425AMf.A07 = abstractC187958sr;
        c21425AMf.A08 = new C168047ta();
        c21425AMf.A03 = AnonymousClass709.A0q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21425AMf;
    }
}
