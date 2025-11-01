package p000X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.primitive.textinput.TextInputView;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kol, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43990Kol extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2608$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43990Kol(Object obj, int i) {
        super(1);
        this.f2608$t = i;
        this.A00 = obj;
    }

    public static C41754Jmz A00(Object obj) {
        C39504Iq7 c39504Iq7;
        C24750yX.A0G(obj, 0);
        if (!(obj instanceof C39504Iq7) || (c39504Iq7 = (C39504Iq7) obj) == null) {
            return null;
        }
        return c39504Iq7.A01;
    }

    public static C43990Kol A01(Object obj, int i) {
        return new C43990Kol(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0111  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function2 function2;
        Function2 function22;
        Object obj2;
        Object c39496Ipz;
        Object obj3;
        C41626Jkh c41626Jkh;
        EnumC39807IvE enumC39807IvE;
        Object value;
        JWN jwn;
        C41754Jmz c41754JmzA00;
        Function2 function23;
        ImagineGeneratedMedia imagineGeneratedMedia;
        C39505Iq8 c39505Iq8;
        ImagineSuggestion imagineSuggestion;
        C39505Iq8 c39505Iq82;
        ImagineSuggestion imagineSuggestion2;
        C39504Iq7 c39504Iq7;
        C41754Jmz c41754Jmz;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        C39504Iq7 c39504Iq72;
        ImagineGeneratedMedia imagineGeneratedMedia3;
        Function1 function1;
        KMF kmf;
        Object obj4;
        Function1 function12;
        KMI kmi;
        Function1 function13;
        C29X c29x;
        InterfaceC162197iL interfaceC162197iLA02;
        switch (this.f2608$t) {
            case 0:
                function2 = ((IQH) this.A00).A05;
                obj2 = null;
                c39496Ipz = new C39493Ipw(true);
                function2.invoke(c39496Ipz, obj2);
                return C0Es.A00;
            case 1:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                c29x = (C29X) obj;
                C24750yX.A0G(c29x, 0);
                interfaceC162197iLA02 = (InterfaceC162197iL) this.A00;
                KPA kpa = KPA.A00;
                C24750yX.A0G(kpa, 3);
                C38440ILl c38440ILl = new C38440ILl();
                c38440ILl.A00 = interfaceC162197iLA02;
                c38440ILl.A01 = c29x;
                c38440ILl.A02 = kpa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38440ILl;
            case 2:
                ((C36894Hf4) this.A00).A07();
                return C0Es.A00;
            case 3:
                C41754Jmz c41754Jmz2 = (C41754Jmz) obj;
                C24750yX.A0G(c41754Jmz2, 0);
                IQT iqt = (IQT) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia4 = c41754Jmz2.A01;
                if (imagineGeneratedMedia4 != null) {
                    Function1 function14 = iqt.A07;
                    KM2 km2 = new KM2();
                    km2.A00 = imagineGeneratedMedia4;
                    function13 = function14;
                    kmi = km2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function12 = function13;
                    obj4 = kmi;
                    function12.invoke(obj4);
                }
                return C0Es.A00;
            case 4:
                JWN jwn2 = (JWN) obj;
                C41754Jmz c41754JmzA002 = A00(jwn2);
                IQT iqt2 = (IQT) this.A00;
                int i = jwn2.A00;
                if (c41754JmzA002 != null && (imagineGeneratedMedia3 = c41754JmzA002.A01) != null) {
                    if (!iqt2.A0B && iqt2.A0A && AbstractC22353AkE.A1Z(imagineGeneratedMedia3.A08)) {
                        Function1 function15 = iqt2.A07;
                        KM2 km22 = new KM2();
                        km22.A00 = imagineGeneratedMedia3;
                        kmf = km22;
                        function1 = function15;
                    } else {
                        Function1 function16 = iqt2.A07;
                        KMF kmf2 = new KMF();
                        kmf2.A01 = imagineGeneratedMedia3;
                        kmf2.A02 = false;
                        kmf2.A00 = i;
                        kmf2.A03 = false;
                        kmf = kmf2;
                        function1 = function16;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(kmf);
                }
                return C0Es.A00;
            case 5:
                JWN jwnA0s = AbstractC36437HSs.A0s(obj);
                C41754Jmz c41754Jmz3 = (!(jwnA0s instanceof C39504Iq7) || (c39504Iq72 = (C39504Iq7) jwnA0s) == null) ? null : c39504Iq72.A01;
                IQT iqt3 = (IQT) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia5 = c41754Jmz3 != null ? c41754Jmz3.A01 : null;
                int i2 = jwnA0s.A00;
                if (imagineGeneratedMedia5 != null) {
                    Function1 function17 = iqt3.A07;
                    KM9 km9 = new KM9();
                    km9.A01 = imagineGeneratedMedia5;
                    km9.A00 = i2;
                    function13 = function17;
                    kmi = km9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function12 = function13;
                    obj4 = kmi;
                    function12.invoke(obj4);
                }
                return C0Es.A00;
            case 6:
                JWN jwn3 = (JWN) obj;
                C41754Jmz c41754JmzA003 = A00(jwn3);
                C37457Hr2 c37457Hr2 = ((C38424IKv) this.A00).A01;
                if (c41754JmzA003 != null && (imagineGeneratedMedia2 = c41754JmzA003.A01) != null) {
                    int i3 = jwn3.A00;
                    String strA00 = C37457Hr2.A00(c37457Hr2, imagineGeneratedMedia2.A09);
                    ImagineCreateParams imagineCreateParams = c37457Hr2.A07;
                    if (imagineCreateParams.A0Z || !AbstractC22353AkE.A1Z(imagineGeneratedMedia2.A08)) {
                        if (AbstractC41824JoH.A02(c37457Hr2.A01, imagineCreateParams)) {
                            boolean z = imagineGeneratedMedia2.A01 == EnumC40013Iyc.A04;
                            C41805Jnw c41805Jnw = c37457Hr2.A02;
                            boolean z2 = imagineGeneratedMedia2.A0L;
                            String str = imagineGeneratedMedia2.A0C;
                            c41805Jnw.A08(strA00, str, i3, z, z2);
                            c41805Jnw.A0D(strA00, imagineGeneratedMedia2.A0A, str, imagineGeneratedMedia2.A0D, imagineGeneratedMedia2.A08, z, false);
                        }
                    }
                    c37457Hr2.A0C.invoke(imagineGeneratedMedia2);
                }
                return C0Es.A00;
            case 7:
                JWN jwnA0s2 = AbstractC36437HSs.A0s(obj);
                ImagineGeneratedMedia imagineGeneratedMedia6 = null;
                if ((jwnA0s2 instanceof C39504Iq7) && (c39504Iq7 = (C39504Iq7) jwnA0s2) != null && (c41754Jmz = c39504Iq7.A01) != null) {
                    imagineGeneratedMedia6 = c41754Jmz.A01;
                }
                C37457Hr2 c37457Hr22 = ((C38424IKv) this.A00).A01;
                if (imagineGeneratedMedia6 != null) {
                    int i4 = jwnA0s2.A00;
                    C41854JqZ.A00(c37457Hr22.A03, "result_tile_visible");
                    C42000JtW c42000JtW = c37457Hr22.A04;
                    String str2 = imagineGeneratedMedia6.A0C;
                    c42000JtW.A07(str2);
                    c37457Hr22.A02.A0B(C37457Hr2.A00(c37457Hr22, imagineGeneratedMedia6.A09), null, imagineGeneratedMedia6.A0B, str2, imagineGeneratedMedia6.A0A, i4, C18O.A1W(imagineGeneratedMedia6.A01, EnumC40013Iyc.A04));
                }
                return C0Es.A00;
            case 8:
                JWN jwnA0s3 = AbstractC36437HSs.A0s(obj);
                if ((jwnA0s3 instanceof C39505Iq8) && (c39505Iq82 = (C39505Iq8) jwnA0s3) != null && (imagineSuggestion2 = c39505Iq82.A01) != null) {
                    Function1 function18 = ((C38544IPl) this.A00).A04;
                    int i5 = jwnA0s3.A00;
                    KMC kmc = new KMC();
                    kmc.A01 = imagineSuggestion2;
                    kmc.A00 = i5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function18.invoke(kmc);
                }
                return C0Es.A00;
            case 9:
                JWN jwnA0s4 = AbstractC36437HSs.A0s(obj);
                if ((jwnA0s4 instanceof C39505Iq8) && (c39505Iq8 = (C39505Iq8) jwnA0s4) != null && (imagineSuggestion = c39505Iq8.A01) != null) {
                    C38544IPl c38544IPl = (C38544IPl) this.A00;
                    EnumC39849Ivu enumC39849Ivu = imagineSuggestion.A03;
                    int i6 = jwnA0s4.A00;
                    boolean z3 = imagineSuggestion.A0D;
                    EnumC39996IyL enumC39996IyL = imagineSuggestion.A01;
                    String strValueOf = String.valueOf(imagineSuggestion.A09);
                    Function1 function19 = c38544IPl.A04;
                    boolean zA1W = C18O.A1W(enumC39849Ivu, EnumC39849Ivu.A0B);
                    C18P.A1K(enumC39996IyL, enumC39849Ivu);
                    C24750yX.A0G(strValueOf, 6);
                    KMI kmi2 = new KMI();
                    kmi2.A04 = zA1W;
                    kmi2.A00 = i6;
                    kmi2.A05 = z3;
                    kmi2.A01 = enumC39996IyL;
                    kmi2.A02 = enumC39849Ivu;
                    kmi2.A03 = strValueOf;
                    function13 = function19;
                    kmi = kmi2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function12 = function13;
                    obj4 = kmi;
                    function12.invoke(obj4);
                }
                return C0Es.A00;
            case 10:
                ((C38524IOr) this.A00).A02.A05(C42801KLy.A00);
                return C0Es.A00;
            case 11:
                C24750yX.A0G(obj, 0);
                InspirationViewModel.A03(((C38524IOr) this.A00).A02, obj.toString(), true, false);
                return C0Es.A00;
            case 12:
                String str3 = (String) obj;
                C24750yX.A0G(str3, 0);
                InspirationViewModel inspirationViewModel = ((C38524IOr) this.A00).A02;
                inspirationViewModel.A02.A04(str3);
                InspirationViewModel.A02(inspirationViewModel, inspirationViewModel.A05, null, false);
                return C0Es.A00;
            case 13:
            case 15:
                C24750yX.A0G(obj, 0);
                C41789Jna c41789Jna = ((C38524IOr) this.A00).A02.A02;
                C41789Jna.A00(c41789Jna);
                Map map = c41789Jna.A03;
                map.put("current_screen", "inspiration");
                map.put("toolbar_text", obj);
                C41789Jna.A01(c41789Jna, "toolbar_tile_impression", false);
                return C0Es.A00;
            case 14:
                String strA0v = AbstractC22356AkH.A0v(obj);
                InspirationViewModel inspirationViewModel2 = ((C38524IOr) this.A00).A02;
                inspirationViewModel2.A02.A04(strA0v);
                C39482Ipl c39482Ipl = new C39482Ipl();
                c39482Ipl.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                inspirationViewModel2.A04(null, c39482Ipl);
                return C0Es.A00;
            case 16:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 17:
                return Integer.valueOf(AbstractC36435HSq.A0P((List) this.A00, AnonymousClass001.A01(obj) + 1));
            case 18:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                Timer timer = (Timer) c1075453g.A00;
                if (timer != null) {
                    timer.cancel();
                }
                c1075453g.A01(null);
                return C0Es.A00;
            case 19:
                return this.A00;
            case 20:
                C38428IKz c38428IKz = (C38428IKz) this.A00;
                function12 = c38428IKz.A01;
                obj4 = c38428IKz.A00;
                function12.invoke(obj4);
                return C0Es.A00;
            case 21:
                jwn = (JWN) obj;
                c41754JmzA00 = A00(jwn);
                function23 = ((C38497INq) this.A00).A07;
                if (c41754JmzA00 != null && (imagineGeneratedMedia = c41754JmzA00.A01) != null) {
                    function23.invoke(imagineGeneratedMedia, Integer.valueOf(jwn.A00));
                }
                return C0Es.A00;
            case 22:
                jwn = (JWN) obj;
                c41754JmzA00 = A00(jwn);
                function23 = ((C38497INq) this.A00).A08;
                if (c41754JmzA00 != null) {
                    function23.invoke(imagineGeneratedMedia, Integer.valueOf(jwn.A00));
                    break;
                }
                return C0Es.A00;
            case 23:
                Fragment fragment = (Fragment) this.A00;
                C41857Jqc c41857Jqc = (C41857Jqc) AbstractC41825JoI.A00(fragment).A0D.getValue();
                C41857Jqc.A01(c41857Jqc);
                c41857Jqc.A04.put("current_screen", "prompt");
                C41857Jqc.A02(c41857Jqc, "nav_button_tap");
                C39571IrL c39571IrLA00 = AbstractC41825JoI.A00(fragment);
                InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(c39571IrLA00.requireContext());
                View view = c39571IrLA00.mView;
                inputMethodManagerA07.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
                return C0Es.A00;
            case 24:
                InterfaceC44395Kvy interfaceC44395Kvy = (InterfaceC44395Kvy) obj;
                C24750yX.A0G(interfaceC44395Kvy, 0);
                Fragment fragment2 = (Fragment) this.A00;
                C41857Jqc c41857Jqc2 = (C41857Jqc) AbstractC41825JoI.A00(fragment2).A0D.getValue();
                C41857Jqc.A01(c41857Jqc2);
                c41857Jqc2.A04.put("current_screen", "landing_page");
                C41857Jqc.A02(c41857Jqc2, "nav_button_tap");
                if (AbstractC41825JoI.A02(fragment2).A0E && AbstractC41825JoI.A02(fragment2).A0G) {
                    AbstractC41825JoI.A00(fragment2).A0I(null);
                } else {
                    interfaceC44395Kvy.CGj();
                }
                return C0Es.A00;
            case 25:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                Object objA0V = AbstractC12100Xa.A0V(list);
                if (objA0V != null) {
                    C37453Hqx c37453HqxA0p = AbstractC36438HSt.A0p(this.A00);
                    C0WC c0wc = c37453HqxA0p.A0J;
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, C41995JtQ.A01(KM0.A00, null, (C41995JtQ) value, null, null, null, null, null, null, null, 0.0f, 4055035, false, false, false, false, false, false, false)));
                    C43331KdY.A00(c37453HqxA0p, objA0V, ViewModelKt.getViewModelScope(c37453HqxA0p), 40);
                }
                return C0Es.A00;
            case 26:
            case 31:
                c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = ((Context) this.A00).getString(2132026512);
                enumC39807IvE = EnumC39807IvE.A05;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case 27:
            case 32:
                c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = ((Context) this.A00).getString(2132026510);
                enumC39807IvE = EnumC39807IvE.A02;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = ((Fragment) this.A00).requireContext().getString(2132026603);
                enumC39807IvE = EnumC39807IvE.A03;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case 29:
            case 34:
                c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = ((Fragment) this.A00).requireContext().getString(2132026686);
                enumC39807IvE = EnumC39807IvE.A04;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case 30:
                ((AbstractC39424Ioo) this.A00).A0H(null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                String strA0v2 = AbstractC22356AkH.A0v(obj);
                C38469IMo c38469IMo = (C38469IMo) this.A00;
                Function1 function110 = c38469IMo.A03;
                C42817KMo c42817KMo = new C42817KMo();
                c42817KMo.A00 = strA0v2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function110.invoke(c42817KMo);
                String strA0M = AbstractC10760Rg.A0M(strA0v2, ' ');
                C36894Hf4 c36894Hf4 = c38469IMo.A01;
                c36894Hf4.A02();
                c36894Hf4.A06(strA0M);
                int length = strA0M.length();
                C2IO.A02(null);
                TextInputView textInputView = c36894Hf4.A02;
                if (textInputView != null) {
                    textInputView.setSelection(length, length);
                }
                return C0Es.A00;
            case 36:
                ((IL0) this.A00).A01.A08(KN4.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function22 = ((IPX) this.A00).A03;
                obj3 = C39499Iq2.A00;
                function22.invoke(obj3, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function22 = ((IPX) this.A00).A03;
                obj3 = C39498Iq1.A00;
                function22.invoke(obj3, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function2 = ((IPX) this.A00).A03;
                obj2 = null;
                c39496Ipz = new C39496Ipz(true);
                function2.invoke(c39496Ipz, obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function2 = ((IPX) this.A00).A03;
                obj2 = null;
                c39496Ipz = new C39493Ipw(true);
                function2.invoke(c39496Ipz, obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c29x = (C29X) obj;
                C24750yX.A0G(c29x, 0);
                ImagineGeneratedMedia imagineGeneratedMedia7 = ((IPX) this.A00).A01.A04;
                if (imagineGeneratedMedia7 == null) {
                    return new C38527IOu(c29x, KPA.A00, false);
                }
                interfaceC162197iLA02 = C5LL.A02(imagineGeneratedMedia7.A0F, null);
                KPA kpa2 = KPA.A00;
                C24750yX.A0G(kpa2, 3);
                C38440ILl c38440ILl2 = new C38440ILl();
                c38440ILl2.A00 = interfaceC162197iLA02;
                c38440ILl2.A01 = c29x;
                c38440ILl2.A02 = kpa2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38440ILl2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C38552IPt c38552IPt = (C38552IPt) this.A00;
                long j = C38552IPt.A06;
                function12 = c38552IPt.A04;
                obj4 = c38552IPt.A02;
                function12.invoke(obj4);
                return C0Es.A00;
            case 44:
                C38552IPt c38552IPt2 = (C38552IPt) this.A00;
                long j2 = C38552IPt.A06;
                Function1 function111 = c38552IPt2.A03;
                C40341JAk c40341JAk = c38552IPt2.A02;
                String strValueOf2 = String.valueOf(c40341JAk.A06);
                String str4 = c40341JAk.A04;
                String strValueOf3 = String.valueOf(c38552IPt2.A00);
                C18P.A1I(strValueOf2, str4);
                C42827KMy c42827KMy = new C42827KMy();
                c42827KMy.A00 = strValueOf2;
                c42827KMy.A01 = str4;
                c42827KMy.A02 = strValueOf3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12 = function111;
                obj4 = c42827KMy;
                function12.invoke(obj4);
                return C0Es.A00;
            case 45:
                function22 = ((C38558IPz) this.A00).A06;
                obj3 = C39499Iq2.A00;
                function22.invoke(obj3, null);
                return C0Es.A00;
            case 46:
                function22 = ((C38558IPz) this.A00).A06;
                obj3 = C39498Iq1.A00;
                function22.invoke(obj3, null);
                return C0Es.A00;
            case 47:
                function2 = ((C38558IPz) this.A00).A06;
                obj2 = null;
                c39496Ipz = new C39496Ipz(true);
                function2.invoke(c39496Ipz, obj2);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function2 = ((C38558IPz) this.A00).A06;
                obj2 = null;
                c39496Ipz = new C39493Ipw(true);
                function2.invoke(c39496Ipz, obj2);
                return C0Es.A00;
        }
    }
}
