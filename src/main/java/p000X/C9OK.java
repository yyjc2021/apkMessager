package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.animation.DecelerateInterpolator;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.generativeai.suggestions.model.GeneratedStickerSuggestion;
import com.facebook.xapp.messaging.generativeai.suggestions.model.GeneratedThemeSuggestion;
import java.util.List;

/* renamed from: X.9OK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9OK extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("GeneratedSearchInitialStateWithSuggestions");
    public int A00;
    public Handler A01;
    public C1287464t A02;
    public InterfaceC22548AnS A03;
    public InterfaceC22043Aef A04;
    public List A05;
    public boolean A06;
    public boolean A07;

    public static void A05(C49U c49u, EnumC125495vT enumC125495vT) {
        c49u.A02 = new C2S0(new DecelerateInterpolator(), enumC125495vT.A00());
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c479929i;
        InterfaceC162197iL c5m2;
        Number number;
        C24750yX.A0G(c479229a, 0);
        List list = this.A05;
        if (list.isEmpty()) {
            return null;
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, AZ1.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, AZ2.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C21738AYz.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, AZ0.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C21737AYy.A00);
        C2JI.A00(c479229a, new C22552AnX(15, c1075453gA00, c2jgA00, c2jgA002, this, c1075453gA002, c2jgA003), new Object[]{list});
        C41681s6 c41681s6 = c479229a.A06;
        float f = r8.getDisplayMetrics().widthPixels / 2.0f;
        int i = AbstractC165607oQ.A09(c41681s6).getDisplayMetrics().heightPixels;
        C1287464t c1287464t = this.A02;
        int iIntValue = (c1287464t == null || (number = (Number) c1287464t.A00) == null) ? 0 : number.intValue();
        float dimensionPixelSize = f - (r8.getDimensionPixelSize(2132344937) / 2.0f);
        float dimensionPixelSize2 = ((i - iIntValue) / 2.0f) - ((r8.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d) + AbstractC81593qX.A04(r8, 31.0f)) / 2.0f);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, "card_1_transition_key", "card_2_transition_key");
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA01.A03(anonymousClass488);
        c51932RwA01.A01(0.0f);
        EnumC125495vT enumC125495vT = EnumC125495vT.A0E;
        AbstractC165607oQ.A1R(c51932RwA01, enumC125495vT.A00());
        AnonymousClass488 anonymousClass4882 = C2IU.A03;
        c51932RwA01.A03(anonymousClass4882);
        c51932RwA01.A01(0.85f);
        A05(c51932RwA01, enumC125495vT);
        AnonymousClass488 anonymousClass4883 = C2IU.A02;
        c51932RwA01.A03(anonymousClass4883);
        c51932RwA01.A01(16.0f);
        A05(c51932RwA01, enumC125495vT);
        AnonymousClass488 anonymousClass4884 = C2IU.A07;
        c51932RwA01.A03(anonymousClass4884);
        c51932RwA01.A01(AbstractC81593qX.A04(r8, 20.0f) + dimensionPixelSize);
        A05(c51932RwA01, enumC125495vT);
        AnonymousClass488 anonymousClass4885 = C2IU.A08;
        c51932RwA01.A03(anonymousClass4885);
        c51932RwA01.A01(AbstractC81593qX.A04(r8, 20.0f) + dimensionPixelSize2);
        A05(c51932RwA01, enumC125495vT);
        C2S1.A00(c479229a, c51932RwA01);
        C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, "card_1_transition_key", "card_2_transition_key");
        c51932RwA012.A03(anonymousClass488);
        c51932RwA012.A02(0.0f);
        EnumC125495vT enumC125495vT2 = EnumC125495vT.A0F;
        AbstractC165607oQ.A1R(c51932RwA012, enumC125495vT2.A00());
        c51932RwA012.A03(anonymousClass4882);
        c51932RwA012.A02(0.85f);
        A05(c51932RwA012, enumC125495vT2);
        c51932RwA012.A03(anonymousClass4883);
        c51932RwA012.A02(-16.0f);
        A05(c51932RwA012, enumC125495vT2);
        c51932RwA012.A03(anonymousClass4884);
        c51932RwA012.A02(dimensionPixelSize - AbstractC81593qX.A04(r8, 20.0f));
        A05(c51932RwA012, enumC125495vT2);
        c51932RwA012.A03(anonymousClass4885);
        c51932RwA012.A02(dimensionPixelSize2 + AbstractC81593qX.A04(r8, 20.0f));
        A05(c51932RwA012, enumC125495vT2);
        C2S1.A00(c479229a, c51932RwA012);
        String promptText = ((InterfaceC22042Aee) list.get(AbstractC165627oS.A08(c2jgA00))).getPromptText();
        int length = promptText != null ? promptText.length() : 0;
        if (AbstractC165627oS.A08(c2jgA003) >= length) {
            AbstractC165627oS.A0N().A06(new ATE(c1075453gA002, this));
        }
        if (AbstractC165627oS.A08(c2jgA003) < length) {
            length = AbstractC165627oS.A08(c2jgA003);
        }
        String strA05 = C24750yX.A05(((InterfaceC22042Aee) list.get(AbstractC165627oS.A08(c2jgA00))).getPromptText(), 0, length);
        if (this.A06) {
            String promptText2 = ((InterfaceC22042Aee) list.get(AbstractC165627oS.A08(c2jgA00))).getPromptText();
            if (promptText2 == null) {
                strA05 = null;
            } else {
                int length2 = promptText2.length();
                if (length2 == 0) {
                    strA05 = "";
                } else {
                    StringBuilder sb = new StringBuilder(length2);
                    sb.append(Character.toUpperCase(promptText2.charAt(0)));
                    strA05 = AnonymousClass001.A0e(promptText2.substring(1), sb);
                }
            }
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(null, num2, new C22419AlJ(46, this, c2jgA003, c1075453gA002, c1075453gA00, c2jgA00)), num, new C22394Aku(33, c1075453gA002, this, c1075453gA00));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        InterfaceC22042Aee interfaceC22042Aee = (InterfaceC22042Aee) list.get(AbstractC165627oS.A08(c2jgA00));
        int i2 = this.A00;
        C24750yX.A0G(interfaceC22042Aee, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        InterfaceC22043Aef interfaceC22043Aef = this.A04;
        CallerContext callerContext = A08;
        String str = this.A07 ? (String) c2jgA002.A00() : "";
        int iA0A = AbstractC165627oS.A0A(callerContext, str, 2);
        if (interfaceC22042Aee instanceof GeneratedStickerSuggestion) {
            GeneratedStickerSuggestion generatedStickerSuggestion = (GeneratedStickerSuggestion) interfaceC22042Aee;
            C2CD c2cdA01 = C2CD.A01(generatedStickerSuggestion.uri);
            InterfaceC162197iL interfaceC162197iLA01 = c2cdA01 != null ? C5LL.A01(c2cdA01.A05, null) : C5LL.A02;
            C53E c53eA06 = C53C.A06(c41681s63);
            c53eA06.A1a(interfaceC22043Aef != null ? AbstractC165607oQ.A0b(C187128rE.A00(interfaceC22043Aef, generatedStickerSuggestion, iA0A)) : null);
            c53eA06.A2S(interfaceC162197iLA01);
            c53eA06.A2T(callerContext);
            c53eA06.A0a(160.0f);
            c53eA06.A0p(160.0f);
            c479929i = AbstractC165617oR.A0E(c53eA06);
        } else if (interfaceC22042Aee instanceof GeneratedThemeSuggestion) {
            GeneratedThemeSuggestion generatedThemeSuggestion = (GeneratedThemeSuggestion) interfaceC22042Aee;
            C2CD c2cdA012 = C2CD.A01(generatedThemeSuggestion.uri);
            if (c2cdA012 != null) {
                c5m2 = C5LL.A01(c2cdA012.A05, null);
            } else {
                Drawable drawable = generatedThemeSuggestion.themeDrawable;
                c5m2 = drawable != null ? new C5M2(drawable) : C5LL.A02;
            }
            C53E c53eA062 = C53C.A06(c41681s63);
            c53eA062.A2S(c5m2);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0J = false;
            c53gA0E.A01(InterfaceC84623wX.A01);
            AbstractC165617oR.A18(c53eA062, c53gA0E);
            c53eA062.A0b(100.0f);
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s63);
            c53eA062.A0c(resourcesA09.getDimension(C01882._name_removed__res_0x7f19002d));
            C53C c53cA0E = AbstractC165617oR.A0E(c53eA062);
            C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s63);
            c22594AoDA05.A2S(i2);
            c22594AoDA05.A2W(15);
            c22594AoDA05.A0m(5.0f);
            c22594AoDA05.A2R(resourcesA09.getDimension(2132344832));
            c22594AoDA05.A1J(resourcesA09.getDimensionPixelSize(2132344937));
            c22594AoDA05.A19(resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d));
            c22594AoDA05.A2Y(c53cA0E);
            c22594AoDA05.A2C(str);
            c22594AoDA05.A1a(interfaceC22043Aef != null ? AbstractC165607oQ.A0b(C187128rE.A00(interfaceC22043Aef, generatedThemeSuggestion, 4)) : null);
            c479929i = c22594AoDA05.A2N();
        } else {
            c479929i = new C479929i();
        }
        c2h4A0V2.A00(c479929i);
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A0G, 0, Double.doubleToRawLongBits(40.0d)), C0RG.A1O, 0, AbstractC165627oS.A0G()), C0RG.A1G, C187128rE.A00(this, c2jgA00, 2), 2);
        int iCsH = this.A03.CsH(C0RG.A0g);
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typefaceA01 = C43911wQ.A01(c41681s63.A0C, num2);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA05, 0, iCsH);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A2Q();
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, false);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA01, c2imA0Y);
        return AbstractC165607oQ.A0a(C2H5.A0E(c41681s62, c2h4A0V2, c29xA0Y), c41681s6, c2h4A0V, c29xA002);
    }
}
