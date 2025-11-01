package p000X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.MEmuClientInteractionParams;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43743KkR extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2559$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43743KkR(Object obj, int i) {
        super(0);
        this.f2559$t = i;
        this.A00 = obj;
    }

    public static C43743KkR A00(Object obj, int i) {
        return new C43743KkR(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x024c  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws Exception {
        boolean z;
        Object obj;
        EnumC40037IzD enumC40037IzD;
        C40267J7i c40267J7i;
        MediaEditParams mediaEditParams;
        Window window;
        View decorView;
        C0A1 c0a1A00;
        Object kmk;
        C41854JqZ c41854JqZ;
        String str;
        String str2;
        Function0 function0;
        Function1 function1;
        Object obj2;
        Object value;
        C41759Jn4 c41759Jn4;
        switch (this.f2559$t) {
            case 0:
                IQS iqs = (IQS) this.A00;
                AbstractC40253J6q abstractC40253J6q = iqs.A04;
                if (abstractC40253J6q instanceof C39513IqG) {
                    z = ((C39513IqG) abstractC40253J6q).A02 instanceof C39507IqA;
                }
                if (iqs.A03.A05) {
                    iqs.A01.A07();
                    return null;
                }
                if (z) {
                    return null;
                }
                iqs.A01.A03();
                return null;
            case 1:
                IQS iqs2 = (IQS) this.A00;
                CharSequence charSequenceA01 = iqs2.A01.A01();
                String string = charSequenceA01.toString();
                C41770JnF c41770JnF = iqs2.A03;
                String str3 = c41770JnF.A00;
                C03R c03rA17 = (!C24750yX.areEqual(string, str3) || (str2 = c41770JnF.A01) == null) ? C18N.A17(AbstractC18130li.A0A(charSequenceA01), null) : C18N.A17(str2, str3);
                CharSequence charSequence = (CharSequence) c03rA17.first;
                String str4 = (String) c03rA17.second;
                boolean zA0Q = AbstractC18130li.A0Q(charSequence);
                Function1 function12 = iqs2.A08;
                if (zA0Q) {
                    KMA kma = new KMA();
                    kma.A00 = charSequence;
                    kma.A01 = str4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kmk = kma;
                } else {
                    kmk = new KMK(str4, charSequence);
                }
                function12.invoke(kmk);
                c41854JqZ = iqs2.A02;
                if (c41854JqZ != null) {
                    str = "bottom_sheet_footer_text_input_button_click";
                    C41854JqZ.A00(c41854JqZ, str);
                }
                return C0Es.A00;
            case 2:
                IQS iqs3 = (IQS) this.A00;
                C36894Hf4 c36894Hf4 = iqs3.A01;
                String string2 = c36894Hf4.A01().toString();
                C41770JnF c41770JnF2 = iqs3.A03;
                if (C24750yX.areEqual(string2, c41770JnF2.A00) && c41770JnF2.A06) {
                    c36894Hf4.A02();
                }
                if (!(iqs3.A04 instanceof C39513IqG)) {
                    c36894Hf4.A07();
                }
                c41854JqZ = iqs3.A02;
                if (c41854JqZ != null) {
                    str = "bottom_sheet_footer_text_input_focused";
                    C41854JqZ.A00(c41854JqZ, str);
                }
                return C0Es.A00;
            case 3:
                function0 = ((IOW) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 4:
                function0 = ((IOW) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 5:
                float fA05 = AbstractC165637oT.A05((C479229a) this.A00, 20.0d);
                C37248Hlp c37248Hlp = new C37248Hlp();
                c37248Hlp.A00 = fA05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37248Hlp;
            case 6:
            case 16:
            default:
                ((PopupWindow) AbstractC22352AkD.A0n(this.A00)).dismiss();
                return C0Es.A00;
            case 7:
                Activity activityA00 = AbstractC460220k.A00(AbstractC22353AkE.A0A(this.A00));
                return AbstractC22352AkD.A0f((activityA00 == null || (window = activityA00.getWindow()) == null || (decorView = window.getDecorView()) == null || (c0a1A00 = AbstractC09630Lu.A00(decorView)) == null) ? AbstractC165627oS.A0E() : AbstractC165617oR.A07(AbstractC36435HSq.A0o(c0a1A00, 2).A00));
            case 8:
                return new PopupWindow(((C479229a) this.A00).A06.A0C);
            case 9:
                obj = null;
                if (((JUH) this.A00).A07) {
                    C29Y c29y = C29X.A02;
                    C29X c29xA0O = AbstractC22362AkN.A0O(AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC22358AkJ.A08()), 8.0d, 0);
                    IKM ikm = new IKM();
                    ikm.A00 = c29xA0O;
                    c40267J7i = ikm;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c40267J7i;
                }
                return obj;
            case 10:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A01((C479229a) this.A00, EnumC40029Iyt.A0w));
            case 11:
                function1 = ((IQH) this.A00).A04;
                obj2 = KMP.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 12:
                obj = null;
                if (((JAC) this.A00).A03) {
                    return C41744Jmp.A00("more");
                }
                return obj;
            case 13:
                C479229a c479229a = (C479229a) this.A00;
                return Integer.valueOf(AbstractC36439HSu.A09(c479229a) - AbstractC165637oT.A05(c479229a, 24.0d));
            case 14:
                C37449Hqq c37449Hqq = ((C38422IKt) this.A00).A01;
                if (C42031JuB.A05(c37449Hqq.A01)) {
                    function0 = c37449Hqq.A08;
                    function0.invoke();
                }
                return C0Es.A00;
            case 15:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 17:
                IMO imo = (IMO) this.A00;
                function1 = imo.A02;
                obj2 = imo.A01;
                function1.invoke(obj2);
                return C0Es.A00;
            case 18:
                return C41744Jmp.A00(AbstractC10760Rg.A0V("meta_ai_imagine_generated_image_more_", ((IMO) this.A00).A00));
            case 19:
                IQT iqt = (IQT) this.A00;
                iqt.A06.invoke();
                function1 = iqt.A07;
                obj2 = C42803KMa.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 20:
                return C36628Had.A00(this.A00, 29);
            case 21:
                return C43990Kol.A01(this.A00, 4);
            case 22:
                return C43990Kol.A01(this.A00, 5);
            case 23:
                List list = ((C40960JZp) this.A00).A04;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                int i = 0;
                for (Object obj3 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C41754Jmz c41754Jmz = (C41754Jmz) obj3;
                    boolean zA1W = C18O.A1W(c41754Jmz.A02, C0RG.A0C);
                    C39504Iq7 c39504Iq7 = new C39504Iq7(i, false);
                    c39504Iq7.A01 = c41754Jmz;
                    c39504Iq7.A00 = null;
                    c39504Iq7.A02 = zA1W;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(c39504Iq7);
                    i = i2;
                }
                return arrayListA1R;
            case 24:
                function1 = ((C38544IPl) this.A00).A04;
                obj2 = KMM.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 25:
                function1 = ((C38544IPl) this.A00).A04;
                obj2 = C42804KMb.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 26:
                function1 = ((C38544IPl) this.A00).A04;
                obj2 = C42806KMd.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 27:
                function1 = ((C38544IPl) this.A00).A04;
                obj2 = C42805KMc.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 28:
                function1 = ((C38544IPl) this.A00).A04;
                obj2 = KMR.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 29:
                function1 = ((C38544IPl) this.A00).A04;
                obj2 = KMS.A00;
                function1.invoke(obj2);
                return C0Es.A00;
            case 30:
                C0WC c0wc = ((C38524IOr) this.A00).A02.A0C;
                do {
                    value = c0wc.getValue();
                    c41759Jn4 = (C41759Jn4) value;
                } while (!c0wc.AH4(value, C41759Jn4.A00(c41759Jn4.A00, c41759Jn4.A01, c41759Jn4.A04, c41759Jn4.A02, false)));
                return C0Es.A00;
            case 31:
                AbstractC22352AkD.A1T(this.A00);
                return C0Es.A00;
            case 32:
                InspirationViewModel inspirationViewModel = ((C38524IOr) this.A00).A02;
                inspirationViewModel.A03.A06(InspirationViewModel.A00(inspirationViewModel));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A05));
            case 34:
                long jA06 = AbstractC165617oR.A06();
                return Ca6.A00((C479229a) this.A00, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0B()), AbstractC22352AkD.A0f(jA06), AbstractC22352AkD.A0f(jA06));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return Float.valueOf(AbstractC36439HSu.A09((C479229a) this.A00) / 2.75f);
            case 36:
                ((C38524IOr) this.A00).A02.A04(null, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A02((C479229a) this.A00, EnumC40030Iyu.A0B));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A02((C479229a) this.A00, EnumC40030Iyu.A0C));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return Ca6.A00((C479229a) this.A00, null, AbstractC22352AkD.A0f(AbstractC165617oR.A05()), null, null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return Float.valueOf(AbstractC36435HSq.A01(AbstractC36439HSu.A09((C479229a) this.A00)) - AbstractC165637oT.A05(r3, 8.0d));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A0B));
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC42038JuL.A07((C479229a) this.A00, EnumC40033Iyx.A31);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                IMP imp = (IMP) this.A00;
                Function1 function13 = imp.A03;
                ImagineSuggestion imagineSuggestion = imp.A02;
                int i3 = imp.A00;
                C24750yX.A0G(imagineSuggestion, 1);
                KMC kmc = new KMC();
                kmc.A01 = imagineSuggestion;
                kmc.A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function13.invoke(kmc);
                return C0Es.A00;
            case 44:
                C479229a c479229a2 = (C479229a) this.A00;
                return AbstractC42038JuL.A09(c479229a2, EnumC40032Iyw.A2C, null, AbstractC42038JuL.A0B(c479229a2, EnumC40033Iyx.A3k, null));
            case 45:
                return Float.valueOf(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A05));
            case 46:
                C38497INq c38497INq = (C38497INq) this.A00;
                String str5 = c38497INq.A03;
                String str6 = c38497INq.A02;
                List list2 = c38497INq.A04;
                C09H c09hA1O = AbstractC16950jO.A1O();
                C24750yX.A0J(str5, str6);
                C39503Iq6 c39503Iq6 = new C39503Iq6(0, true);
                c39503Iq6.A01 = str5;
                c39503Iq6.A00 = str6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c09hA1O.add(c39503Iq6);
                int i4 = 0;
                for (Object obj4 : list2) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C41754Jmz c41754Jmz2 = (C41754Jmz) obj4;
                    boolean zA1W2 = C18O.A1W(c41754Jmz2.A02, C0RG.A0C);
                    C39504Iq7 c39504Iq72 = new C39504Iq7(i4 + 1, false);
                    c39504Iq72.A01 = c41754Jmz2;
                    c39504Iq72.A00 = null;
                    c39504Iq72.A02 = zA1W2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c09hA1O.add(c39504Iq72);
                    i4 = i5;
                }
                return AbstractC16950jO.A1P(c09hA1O);
            case 47:
                C37455Hqz c37455Hqz = (C37455Hqz) this.A00;
                ImagineCreateParams imagineCreateParams = c37455Hqz.A0D;
                MEmuClientInteractionParams mEmuClientInteractionParams = imagineCreateParams.A03;
                obj = null;
                if (mEmuClientInteractionParams != null && (enumC40037IzD = mEmuClientInteractionParams.A01) != null) {
                    AnonymousClass473 anonymousClass473 = c37455Hqz.A03;
                    EnumC56836SXz enumC56836SXzA00 = TIM.A00(imagineCreateParams.A06);
                    String str7 = imagineCreateParams.A0M;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String str8 = imagineCreateParams.A0H;
                    EnumC40058IzY enumC40058IzY = mEmuClientInteractionParams.A02;
                    EnumC77263iL enumC77263iL = mEmuClientInteractionParams.A00;
                    String str9 = mEmuClientInteractionParams.A03;
                    C24750yX.A0I(anonymousClass473, enumC56836SXzA00);
                    C40267J7i c40267J7i2 = new C40267J7i();
                    c40267J7i2.A05 = anonymousClass473;
                    c40267J7i2.A04 = enumC56836SXzA00;
                    c40267J7i2.A02 = enumC40037IzD;
                    c40267J7i2.A07 = str7;
                    c40267J7i2.A06 = str8;
                    c40267J7i2.A03 = enumC40058IzY;
                    c40267J7i2.A01 = enumC77263iL;
                    c40267J7i2.A08 = str9;
                    InterfaceC12540aG interfaceC12540aG = JJP.A00;
                    C24750yX.A0C(interfaceC12540aG);
                    c40267J7i2.A00 = interfaceC12540aG;
                    c40267J7i = c40267J7i2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c40267J7i;
                }
                return obj;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((C37454Hqy) this.A00).A0A(KMQ.A00);
                return C0Es.A00;
            case 49:
                C37454Hqy c37454Hqy = (C37454Hqy) this.A00;
                AnonymousClass473 anonymousClass4732 = c37454Hqy.A00;
                C24750yX.A0G(anonymousClass4732, 0);
                C1BN.A0A();
                boolean z2 = false;
                boolean z3 = C18N.A1X(C1CO.A08(), 36324217755293078L) || ((mediaEditParams = c37454Hqy.A05.A04) != null && mediaEditParams.A0D);
                MediaEditParams mediaEditParams2 = c37454Hqy.A06;
                boolean zA1W3 = C18O.A1W(mediaEditParams2 != null ? mediaEditParams2.A02 : null, C0RG.A01);
                boolean z4 = c37454Hqy.A05.A0G;
                if (zA1W3) {
                    if (z4) {
                        z4 = true;
                        if (!C42031JuB.A03(anonymousClass4732)) {
                            z4 = false;
                        }
                    }
                }
                if (z3 && z4) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
        }
    }
}
