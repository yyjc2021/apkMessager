package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29119DnS extends C0RQ implements Function0 {
    public final /* synthetic */ float $contentHeightPct;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C7Y0 $imageBlurListener;
    public final /* synthetic */ InterfaceC44586Kz6 $imageLoadListener;
    public final /* synthetic */ InterfaceC21874Abt $textColorSelector;
    public final /* synthetic */ C81583qW $this_RenderWithConstraints;
    public final /* synthetic */ C25210BsN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29119DnS(FbUserSession fbUserSession, InterfaceC44586Kz6 interfaceC44586Kz6, C81583qW c81583qW, C7Y0 c7y0, C25210BsN c25210BsN, InterfaceC21874Abt interfaceC21874Abt, float f) {
        super(0);
        this.this$0 = c25210BsN;
        this.$this_RenderWithConstraints = c81583qW;
        this.$fbUserSession = fbUserSession;
        this.$contentHeightPct = f;
        this.$imageBlurListener = c7y0;
        this.$imageLoadListener = interfaceC44586Kz6;
        this.$textColorSelector = interfaceC21874Abt;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C25210BsN c25210BsN = this.this$0;
        C81583qW c81583qW = this.$this_RenderWithConstraints;
        float f = this.$contentHeightPct;
        C7Y0 c7y0 = this.$imageBlurListener;
        InterfaceC44586Kz6 interfaceC44586Kz6 = this.$imageLoadListener;
        InterfaceC21874Abt interfaceC21874Abt = this.$textColorSelector;
        C53E c53eA06 = C53C.A06(c81583qW.AgU());
        c53eA06.A2T(C25210BsN.A03);
        CVD cvd = c25210BsN.A01;
        AbstractC22354AkF.A1E(c53eA06, cvd.A03);
        c53eA06.A2Q(interfaceC44586Kz6 != null ? new AnonymousClass547(interfaceC44586Kz6) : null);
        c53eA06.A0b(100.0f);
        c53eA06.A0q(100.0f);
        C53G c53gA0P = AbstractC165627oS.A0P();
        ((HTF) c53gA0P).A0A = new C131706Hy(c7y0, interfaceC21874Abt, f, 0);
        if (AbstractC22359AkK.A1Y(cvd.A01)) {
            ((HTF) c53gA0P).A05 = C53U.A01(46.0f, 46.0f, 0.0f, 0.0f);
        }
        AbstractC165617oR.A18(c53eA06, c53gA0P);
        return AbstractC165617oR.A0E(c53eA06);
    }
}
