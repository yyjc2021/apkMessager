package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kon */
/* loaded from: classes8.dex */
public final class C43992Kon extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2610$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43992Kon(Object obj, int i) {
        super(1);
        this.f2610$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C43992Kon c43992Kon) {
        C24750yX.A0G(obj, 0);
        return c43992Kon.A00;
    }

    public static C43992Kon A01(Object obj, int i) {
        return new C43992Kon(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0283 A[PHI: r8
      0x0283: PHI (r8v4 X.JZv) = (r8v3 X.JZv), (r8v5 X.JZv) binds: [B:176:0x027b, B:178:0x027f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0289  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function1 function1;
        C40966JZv c40966JZv;
        CanvasCreationViewModel canvasCreationViewModel;
        C0WC c0wc;
        Object value;
        C39472Ipb c39472Ipb;
        CanvasCreationViewModel canvasCreationViewModel2;
        Function0 function0;
        C39505Iq8 c39505Iq8;
        ImagineSuggestion imagineSuggestion;
        C39505Iq8 c39505Iq82;
        ImagineSuggestion imagineSuggestion2;
        C41854JqZ c41854JqZ;
        String str;
        C42789KLm c42789KLm;
        Function1 function12;
        Function2 function2;
        Object obj2;
        switch (this.f2610$t) {
            case 1:
                function1 = ((IRA) A00(obj, this)).A09;
                function1.invoke(obj);
                return C0Es.A00;
            case 2:
            case 3:
            case 4:
                function1 = (Function1) A00(obj, this);
                function1.invoke(obj);
                return C0Es.A00;
            case 5:
                ((C38523IOq) this.A00).A01.A05(C42783KLg.A00);
                return C0Es.A00;
            case 6:
                CanvasCreationViewModel canvasCreationViewModel3 = ((C38523IOq) A00(obj, this)).A01;
                canvasCreationViewModel3.A02.A03(C18N.A0t(canvasCreationViewModel3.A00, 2132026371));
                C43331KdY.A00(canvasCreationViewModel3, obj, ViewModelKt.getViewModelScope(canvasCreationViewModel3), 2);
                function1 = canvasCreationViewModel3.A0C;
                function1.invoke(obj);
                return C0Es.A00;
            case 7:
                C40966JZv c40966JZv2 = (C40966JZv) obj;
                CanvasCreationViewModel canvasCreationViewModel4 = ((C38523IOq) A00(c40966JZv2, this)).A01;
                C41789Jna c41789Jna = canvasCreationViewModel4.A02;
                Application application = canvasCreationViewModel4.A00;
                c41789Jna.A03(C18N.A0t(application, 2132026707));
                String str2 = c40966JZv2.A03;
                String strA0q = AbstractC36439HSu.A0q(str2, str2);
                C41649Jl8.A00.A00(application, c40966JZv2.A01, strA0q, c40966JZv2.A0B, AbstractC10760Rg.A0Z("Imagine_", strA0q));
                return C0Es.A00;
            case 8:
                c40966JZv = (C40966JZv) obj;
                canvasCreationViewModel = ((C38523IOq) A00(c40966JZv, this)).A01;
                canvasCreationViewModel.A02.A03(C18N.A0t(canvasCreationViewModel.A00, 2132026417));
                if (c40966JZv.A01 == EnumC39826IvX.A07 || (c40966JZv = c40966JZv.A00) != null) {
                    if (canvasCreationViewModel.A05.A0Q) {
                        canvasCreationViewModel.A04.A05();
                    }
                    c0wc = canvasCreationViewModel.A0I;
                    do {
                        value = c0wc.getValue();
                        c39472Ipb = new C39472Ipb();
                        c39472Ipb.A00 = c40966JZv;
                    } while (!AbstractC36436HSr.A1Z(value, c39472Ipb, c0wc));
                }
                return C0Es.A00;
            case 9:
                c40966JZv = (C40966JZv) obj;
                canvasCreationViewModel = ((C38523IOq) A00(c40966JZv, this)).A01;
                ImagineCanvasParams imagineCanvasParams = canvasCreationViewModel.A05;
                if (imagineCanvasParams.A0M || !canvasCreationViewModel.A0N) {
                    canvasCreationViewModel.A07(C18O.A1W(imagineCanvasParams.A00, EnumC77263iL.A01));
                } else if (c40966JZv.A01 == EnumC39826IvX.A07) {
                    if (canvasCreationViewModel.A05.A0Q) {
                    }
                    c0wc = canvasCreationViewModel.A0I;
                    do {
                        value = c0wc.getValue();
                        c39472Ipb = new C39472Ipb();
                        c39472Ipb.A00 = c40966JZv;
                    } while (!AbstractC36436HSr.A1Z(value, c39472Ipb, c0wc));
                    break;
                }
                return C0Es.A00;
            case 10:
                C40966JZv c40966JZv3 = (C40966JZv) obj;
                C24750yX.A0G(c40966JZv3, 0);
                CanvasCreationViewModel canvasCreationViewModel5 = ((C38523IOq) this.A00).A01;
                C41789Jna c41789Jna2 = canvasCreationViewModel5.A02;
                C41789Jna.A00(c41789Jna2);
                Map map = c41789Jna2.A03;
                map.put("current_screen", "results");
                map.put("button_name", "animate");
                C41789Jna.A01(c41789Jna2, "ui_button_tap", false);
                List list = canvasCreationViewModel5.A08;
                ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel5.A04;
                ImagineCanvasDataRepository.A01(imagineCanvasDataRepository, C0RG.A0N, c40966JZv3.A03);
                list.add(AbstractC42681u7.A02(null, null, new C36497HVq(c40966JZv3, imagineCanvasDataRepository, (InterfaceC09350Kg) null, 44), imagineCanvasDataRepository.A04, 3));
                return C0Es.A00;
            case 11:
                canvasCreationViewModel2 = ((C38523IOq) A00(obj, this)).A01;
                canvasCreationViewModel2.A02.A03(C18N.A0t(canvasCreationViewModel2.A00, 2132026466));
                AbstractC42681u7.A02(null, null, new C43331KdY(canvasCreationViewModel2, obj, null, 3), ViewModelKt.getViewModelScope(canvasCreationViewModel2), 3);
                function0 = canvasCreationViewModel2.A0B;
                function0.invoke();
                return C0Es.A00;
            case 12:
                return this.A00;
            case 13:
                return TSj.A03((Map) this.A00);
            case 14:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("onResultImageClicked");
            case 15:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("onAnimateClick");
            case 16:
                C24750yX.A0G(obj, 0);
                canvasCreationViewModel2 = null;
                canvasCreationViewModel2.A02.A03(C18N.A0t(canvasCreationViewModel2.A00, 2132026466));
                AbstractC42681u7.A02(null, null, new C43331KdY(canvasCreationViewModel2, obj, null, 3), ViewModelKt.getViewModelScope(canvasCreationViewModel2), 3);
                function0 = canvasCreationViewModel2.A0B;
                function0.invoke();
                return C0Es.A00;
            case 17:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("onNegativeFeedbackClicked");
            case 18:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("onSaveImageClicked");
            case 19:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("logger");
            case 20:
                throw AnonymousClass001.A0R("handleCanvasEvent");
            case 21:
                String strA0v = AbstractC22356AkH.A0v(obj);
                Function1 function13 = ((C38482INb) this.A00).A04;
                C42789KLm c42789KLm2 = new C42789KLm();
                c42789KLm2.A00 = strA0v;
                function12 = function13;
                c42789KLm = c42789KLm2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(c42789KLm);
                return C0Es.A00;
            case 22:
                String strA0v2 = AbstractC22356AkH.A0v(obj);
                Function1 function14 = ((C38482INb) this.A00).A04;
                C42791KLo c42791KLo = new C42791KLo();
                c42791KLo.A00 = strA0v2;
                function12 = function14;
                c42789KLm = c42791KLo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(c42789KLm);
                return C0Es.A00;
            case 23:
                JWN jwnA0s = AbstractC36437HSs.A0s(obj);
                if ((jwnA0s instanceof C39505Iq8) && (c39505Iq8 = (C39505Iq8) jwnA0s) != null && (imagineSuggestion = c39505Iq8.A01) != null) {
                    Function1 function15 = ((C38482INb) this.A00).A04;
                    boolean zA1W = C18O.A1W(imagineSuggestion.A03, EnumC39849Ivu.A0B);
                    int i = jwnA0s.A00;
                    C42787KLk c42787KLk = new C42787KLk();
                    c42787KLk.A02 = zA1W;
                    c42787KLk.A01 = imagineSuggestion;
                    c42787KLk.A00 = i;
                    function12 = function15;
                    c42789KLm = c42787KLk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function12.invoke(c42789KLm);
                }
                return C0Es.A00;
            case 24:
                JWN jwnA0s2 = AbstractC36437HSs.A0s(obj);
                if ((jwnA0s2 instanceof C39505Iq8) && (c39505Iq82 = (C39505Iq8) jwnA0s2) != null && (imagineSuggestion2 = c39505Iq82.A01) != null) {
                    C38482INb c38482INb = (C38482INb) this.A00;
                    EnumC39849Ivu enumC39849Ivu = imagineSuggestion2.A03;
                    int i2 = jwnA0s2.A00;
                    EnumC39996IyL enumC39996IyL = imagineSuggestion2.A01;
                    Function1 function16 = c38482INb.A04;
                    boolean zA1W2 = C18O.A1W(enumC39849Ivu, EnumC39849Ivu.A0B);
                    C24750yX.A0G(enumC39996IyL, 3);
                    C42786KLj c42786KLj = new C42786KLj();
                    c42786KLj.A01 = zA1W2;
                    c42786KLj.A00 = i2;
                    function12 = function16;
                    c42789KLm = c42786KLj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function12.invoke(c42789KLm);
                }
                return C0Es.A00;
            case 25:
                String strA0v3 = AbstractC22356AkH.A0v(obj);
                Function1 function17 = ((C38482INb) this.A00).A04;
                C42788KLl c42788KLl = new C42788KLl();
                c42788KLl.A00 = strA0v3;
                function12 = function17;
                c42789KLm = c42788KLl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(c42789KLm);
                return C0Es.A00;
            case 26:
                String strA0v4 = AbstractC22356AkH.A0v(obj);
                Function1 function18 = ((C38482INb) this.A00).A04;
                C42790KLn c42790KLn = new C42790KLn();
                c42790KLn.A00 = strA0v4;
                function12 = function18;
                c42789KLm = c42790KLn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(c42789KLm);
                return C0Es.A00;
            case 27:
                ((C38438ILj) this.A00).A02.A04(C42795KLs.A00);
                return C0Es.A00;
            case 28:
                ((C38438ILj) A00(obj, this)).A02.A05(obj.toString());
                return C0Es.A00;
            case 29:
                C24659BjM c24659BjM = (C24659BjM) this.A00;
                c24659BjM.A05.invoke(c24659BjM.A04);
                return C0Es.A00;
            case 30:
                C29X c29x = (C29X) obj;
                return new C38527IOu(c29x, KP6.A00, ((C38502INv) A00(c29x, this)).A01.A03);
            case 31:
                function0 = ((INN) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case 32:
                function0 = ((INN) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            default:
                return Integer.valueOf(((J5Q) this.A00).A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((IRN) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case 36:
            case 46:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c41854JqZ = ((IQX) this.A00).A03;
                str = "results_screen_visible";
                C41854JqZ.A00(c41854JqZ, str);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c41854JqZ = ((IQX) this.A00).A03;
                str = "icebreakers_screen_visible";
                C41854JqZ.A00(c41854JqZ, str);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C40318J9n c40318J9n = (C40318J9n) obj;
                Function1 function19 = ((IQX) A00(c40318J9n, this)).A09;
                boolean zA1W3 = C18O.A1W(c40318J9n.A02.A01, EnumC40013Iyc.A04);
                int i3 = c40318J9n.A00;
                KM8 km8 = new KM8();
                km8.A01 = zA1W3;
                km8.A00 = i3;
                function12 = function19;
                c42789KLm = km8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(c42789KLm);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c41854JqZ = ((IQX) this.A00).A03;
                str = "topical_results_screen_visible";
                C41854JqZ.A00(c41854JqZ, str);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                function1 = ((IPV) A00(obj, this)).A00;
                function1.invoke(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                IQS iqs = (IQS) this.A00;
                AbstractC40253J6q abstractC40253J6q = iqs.A04;
                if (!((abstractC40253J6q instanceof C39513IqG) && (((C39513IqG) abstractC40253J6q).A02 instanceof C39506Iq9)) && iqs.A03.A05) {
                    iqs.A01.A07();
                } else {
                    iqs.A01.A03();
                }
                return C0Es.A00;
            case 44:
                c41854JqZ = ((IQS) this.A00).A02;
                if (c41854JqZ != null) {
                    str = "bottom_sheet_footer_text_input_visible";
                    C41854JqZ.A00(c41854JqZ, str);
                }
                return C0Es.A00;
            case 45:
                InterfaceC44170KsE interfaceC44170KsE = (InterfaceC44170KsE) obj;
                ((IQ6) A00(interfaceC44170KsE, this)).A00.A0A(interfaceC44170KsE);
                return C0Es.A00;
            case 47:
                function2 = ((IQH) this.A00).A05;
                obj2 = C39499Iq2.A00;
                function2.invoke(obj2, null);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function2 = ((IQH) this.A00).A05;
                obj2 = C39498Iq1.A00;
                function2.invoke(obj2, null);
                return C0Es.A00;
            case 49:
                ((IQH) this.A00).A05.invoke(new C39496Ipz(true), null);
                return C0Es.A00;
        }
    }
}
