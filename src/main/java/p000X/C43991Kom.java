package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.dsp.core.ColorData;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.demos.MetaAIButtonDemoArgs;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kom */
/* loaded from: classes8.dex */
public final class C43991Kom extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2609$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43991Kom(Object obj, int i) {
        super(1);
        this.f2609$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C43991Kom c43991Kom) {
        C24750yX.A0G(obj, 0);
        return c43991Kom.A00;
    }

    public static C43991Kom A01(Object obj, int i) {
        return new C43991Kom(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        IM6 im6;
        InterfaceC44395Kvy interfaceC44395Kvy;
        C41626Jkh c41626Jkh;
        Context contextRequireContext;
        EnumC39807IvE enumC39807IvE;
        Object objA00;
        Function1 function1;
        C39569IrJ c39569IrJ;
        InterfaceC44492KxZ interfaceC44492KxZ;
        Throwable thA0G;
        Object objA02;
        Context context;
        AnonymousClass473 anonymousClass473;
        MU6 mu6A02;
        Function0 function0;
        InterfaceC30062E6z interfaceC30062E6z;
        AbstractC189058vW abstractC189058vW;
        String str2;
        int i;
        int i2;
        InterfaceC09350Kg interfaceC09350Kg;
        boolean z;
        Object objA022 = obj;
        switch (this.f2609$t) {
            case 0:
                return ((IOU) this.A00).A00;
            case 1:
                int iA01 = AnonymousClass001.A01(objA022);
                if (iA01 == 0) {
                    interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                    z = true;
                } else {
                    C18960nH.A0F("MetaAiScreenshot", AbstractC10760Rg.A0V("Pixel copy failed, code ", iA01));
                    interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                    z = false;
                }
                interfaceC09350Kg.resumeWith(Boolean.valueOf(z));
                return C0Es.A00;
            case 2:
                JAD jad = ((C39657Isl) this.A00).A01;
                InterfaceC44187KsV interfaceC44187KsV = jad.A02;
                AbstractC189058vW abstractC189058vW2 = jad.A01;
                C38419IKq c38419IKq = new C38419IKq();
                c38419IKq.A01 = interfaceC44187KsV;
                c38419IKq.A00 = abstractC189058vW2;
                im6 = c38419IKq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return im6;
            case 3:
                abstractC189058vW = ((C38419IKq) this.A00).A00;
                if (abstractC189058vW != null) {
                    str2 = null;
                    i = 1;
                    i2 = 58;
                    abstractC189058vW.A00(i, i2, str2);
                }
                return C0Es.A00;
            case 4:
                abstractC189058vW = ((C38419IKq) this.A00).A00;
                if (abstractC189058vW != null) {
                    str2 = null;
                    i = 1;
                    i2 = 57;
                    abstractC189058vW.A00(i, i2, str2);
                }
                return C0Es.A00;
            case 5:
                boolean zA1U = AnonymousClass001.A1U(objA022);
                C38580IQw c38580IQw = (C38580IQw) this.A00;
                return C38580IQw.A05(c38580IQw, c38580IQw.A05, zA1U);
            case 6:
                C10610Qo c10610Qo = (C10610Qo) objA022;
                C24750yX.A0G(c10610Qo, 0);
                return new C1932099p(null, null, C41957JsS.A00(C18N.A0w(c10610Qo.A01(), 1)), true, false);
            case 7:
                Context context2 = (Context) objA022;
                C24750yX.A0G(context2, 0);
                Activity activityA00 = AbstractC40486JGf.A00(context2);
                if (activityA00 != null) {
                    AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A00;
                    ImagineSource imagineSource = ImagineSource.A0L;
                    Integer num = C0RG.A01;
                    ImageAspectRatio imageAspectRatio = ImageAspectRatio.A02;
                    ImagineFeature imagineFeature = ImagineFeature.A02;
                    String strA0e = C18O.A0e();
                    MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.MISC, null, strA0e, null, null, null, null, null, null, null, null);
                    Integer num2 = C0RG.A00;
                    AbstractC42014Jtp.A04(activityA00, anonymousClass4732, new ImagineCreateParams(null, null, null, imageAspectRatio, imagineFeature, imagineSource, null, null, null, metaAILoggingParams, null, null, num, num2, num2, null, null, null, strA0e, null, null, null, null, 4, true, false, false, false, false, false, false, true, true, false, false, false, false, false, false, false, false), new KOK(2), C43888Kmy.A00, C43889Kmz.A00);
                }
                return C0Es.A00;
            case 8:
                Context context3 = (Context) objA022;
                C24750yX.A0G(context3, 0);
                Activity activityA002 = AbstractC40486JGf.A00(context3);
                if (activityA002 != null) {
                    AbstractC42014Jtp.A05(activityA002, (AnonymousClass473) this.A00, new ImagineMEmuParams(EnumC56830SXs.A06, null, null, C0RG.A00, null, "", null, null, null, null, C17700kr.A00, null, false, false, false, false, true, true), new KOK(3));
                }
                return C0Es.A00;
            case 9:
                context = (Context) objA022;
                anonymousClass473 = (AnonymousClass473) A00(context, this);
                EnumC44982LFw enumC44982LFw = EnumC44982LFw.A06;
                EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
                LFq lFq = LG4.A0b;
                mu6A02 = AbstractC47448MiI.A00(CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, LEA.A03, LG4.A0a, lFq, enumC44982LFw, null, enumC39955Ixc);
                InterfaceC30062E6z metaAIButtonDemoArgs = new MetaAIButtonDemoArgs();
                function0 = C43569Kha.A00;
                interfaceC30062E6z = metaAIButtonDemoArgs;
                AbstractC47449MiJ.A00(context, mu6A02, interfaceC30062E6z, anonymousClass473, function0);
                return C0Es.A00;
            case 10:
                context = (Context) objA022;
                C24750yX.A0G(context, 0);
                anonymousClass473 = (AnonymousClass473) this.A00;
                C24750yX.A0G(anonymousClass473, 1);
                LE0 le0 = LE0.A00;
                MJA mja = MJA.A07;
                ColorData colorDataA0K = AbstractC36439HSu.A0K(-1, -16777216);
                EnumC39955Ixc enumC39955Ixc2 = EnumC39955Ixc.A02;
                LFq lFq2 = LG4.A0b;
                mu6A02 = AbstractC44828L7k.A02(colorDataA0K, CdsBottomSheetDimmingBehaviour.Default.A00, mja, null, LEA.A03, LG4.A0a, lFq2, le0, enumC39955Ixc2, null, false);
                Integer num3 = C0RG.A00;
                C24750yX.A0G(num3, 1);
                KL2 kl2 = new KL2();
                kl2.A01 = num3;
                kl2.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function0 = C43570Khb.A00;
                interfaceC30062E6z = kl2;
                AbstractC47449MiJ.A00(context, mu6A02, interfaceC30062E6z, anonymousClass473, function0);
                return C0Es.A00;
            case 11:
                Context context4 = (Context) objA022;
                C24750yX.A0G(context4, 0);
                Activity activityA003 = AbstractC40486JGf.A00(context4);
                if (activityA003 != null) {
                    AnonymousClass473 anonymousClass4733 = (AnonymousClass473) this.A00;
                    Integer num4 = C0RG.A00;
                    C24750yX.A0C(num4);
                    C42879KPb c42879KPb = new C42879KPb();
                    c42879KPb.A00 = "ZmVlZGJhY2s6MTE4MTkyMzQyOTc5NDEzMF8xMjM0NzY2NDgxMDI1MTI4";
                    c42879KPb.A01 = "123";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C40946JZb c40946JZb = new C40946JZb(EnumC39756IuP.A03, c42879KPb, "is this goose or duck?", null, "curious", null);
                    C41751Jmw c41751Jmw = new C41751Jmw(num4, true, true);
                    String strA0e2 = C18O.A0e();
                    MetaAILoggingParams metaAILoggingParams2 = new MetaAILoggingParams(EnumC40066Izg.MISC, null, strA0e2, "demo", null, null, null, null, null, null, null);
                    C209539xm c209539xm = new Object() { // from class: X.9xm
                        public C209539xm() {
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }

                        public boolean equals(Object obj2) {
                            return this == obj2 || (obj2 instanceof C209539xm);
                        }

                        public int hashCode() {
                            return AbstractC56782gY.A00();
                        }

                        public String toString() {
                            return AbstractC10760Rg.A0T("WriteWithAIPREQParams(streamingWithOptimisticResultsEnabled=", ')', false);
                        }
                    };
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC40521JHo.A00(activityA003, anonymousClass4733, new KOK(4), null, new C40971Ja0(metaAILoggingParams2, c40946JZb, c209539xm, c41751Jmw, num4, "demo", null, null, strA0e2, null, null, C17700kr.A00, 4, false, true, false, false, false, false, false, false, false));
                }
                return C0Es.A00;
            case 12:
            case 14:
            case 16:
            case 18:
            case 20:
            case 22:
            case 25:
            default:
                JV2 jv2 = (JV2) objA022;
                C24750yX.A0G(jv2, 0);
                boolean z2 = jv2 instanceof C25875CHv;
                interfaceC44492KxZ = (InterfaceC44492KxZ) this.A00;
                if (!z2) {
                    thA0G = AbstractC36441HSw.A0G(jv2);
                    interfaceC44492KxZ.onFailure(thA0G);
                    return C0Es.A00;
                }
                objA02 = jv2.A02();
                if (objA02 == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC44492KxZ.onSuccess(objA02);
                return C0Es.A00;
            case 13:
            case 15:
            case 17:
            case 19:
            case 21:
            case 23:
                JV2 jv22 = (JV2) objA022;
                C24750yX.A0G(jv22, 0);
                boolean z3 = jv22 instanceof C25875CHv;
                interfaceC44492KxZ = (InterfaceC44492KxZ) this.A00;
                if (z3) {
                    if (interfaceC44492KxZ != null) {
                        objA02 = jv22.A02();
                        if (objA02 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        interfaceC44492KxZ.onSuccess(objA02);
                    }
                } else if (interfaceC44492KxZ != null) {
                    thA0G = AbstractC36441HSw.A0G(jv22);
                    interfaceC44492KxZ.onFailure(thA0G);
                }
                return C0Es.A00;
            case 24:
                objA00 = A00(objA022, this);
                function1 = (Function1) objA00;
                function1.invoke(objA022);
                return C0Es.A00;
            case 26:
                List listA0x = AbstractC22355AkG.A0x(objA022);
                if (AnonymousClass001.A01(((C39618Is8) this.A00).A00.getValue()) == 1 && !listA0x.isEmpty() && (c39569IrJ = C39569IrJ.A02) != null && c39569IrJ.isResumed()) {
                    Function1 function12 = c39569IrJ.A00;
                    if (function12 == null) {
                        str = "onImagesSelected";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    function12.invoke(listA0x);
                    c39569IrJ.A0H(null);
                }
                return C0Es.A00;
            case 27:
                function1 = ((C38468IMn) A00(objA022, this)).A04;
                function1.invoke(objA022);
                return C0Es.A00;
            case 28:
            case 29:
                AbstractC22352AkD.A1V(A00(objA022, this), objA022);
                J1S.A00 = null;
                return C0Es.A00;
            case 30:
                C39626IsG c39626IsG = (C39626IsG) this.A00;
                AbstractC41823JoG.A00(c39626IsG).A05(((C40963JZs) ((CanvasCreationViewModel) c39626IsG.A02.getValue()).A0L.getValue()).A09);
                AbstractC41823JoG.A01(c39626IsG).A0J();
                return C0Es.A00;
            case 31:
                interfaceC44395Kvy = (InterfaceC44395Kvy) objA022;
                C24750yX.A0G(interfaceC44395Kvy, 0);
                AbstractC41823JoG.A00((Fragment) this.A00).A05(false);
                interfaceC44395Kvy.CGj();
                return C0Es.A00;
            case 32:
                JV2 jv23 = (JV2) objA022;
                C24750yX.A0G(jv23, 0);
                boolean z4 = jv23 instanceof C25875CHv;
                KOO koo = (KOO) this.A00;
                if (z4) {
                    Object objA023 = jv23.A02();
                    if (objA023 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    koo.A00((JAH) objA023);
                } else {
                    koo.onFailure(AbstractC36441HSw.A0G(jv23));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                JV2 jv24 = (JV2) objA022;
                C24750yX.A0G(jv24, 0);
                if (jv24 instanceof C25875CHv) {
                    KOL kol = (KOL) this.A00;
                    objA022 = jv24.A02();
                    if (objA022 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    objA00 = kol.A00;
                    function1 = (Function1) objA00;
                    function1.invoke(objA022);
                }
                return C0Es.A00;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c41626Jkh = (C41626Jkh) objA022;
                c41626Jkh.A03 = ((Context) A00(c41626Jkh, this)).getString(2132026512);
                enumC39807IvE = EnumC39807IvE.A05;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c41626Jkh = (C41626Jkh) objA022;
                c41626Jkh.A03 = ((Context) A00(c41626Jkh, this)).getString(2132026510);
                enumC39807IvE = EnumC39807IvE.A02;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case 36:
                c41626Jkh = (C41626Jkh) objA022;
                c41626Jkh.A03 = ((Fragment) A00(c41626Jkh, this)).requireContext().getString(2132026603);
                enumC39807IvE = EnumC39807IvE.A03;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c41626Jkh = (C41626Jkh) objA022;
                contextRequireContext = ((Fragment) A00(c41626Jkh, this)).requireContext();
                c41626Jkh.A03 = contextRequireContext.getString(2132026686);
                enumC39807IvE = EnumC39807IvE.A04;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c41626Jkh = (C41626Jkh) objA022;
                contextRequireContext = (Context) A00(c41626Jkh, this);
                c41626Jkh.A03 = contextRequireContext.getString(2132026686);
                enumC39807IvE = EnumC39807IvE.A04;
                c41626Jkh.A00 = enumC39807IvE;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                interfaceC44395Kvy = (InterfaceC44395Kvy) objA022;
                if (!((AbstractC37438Hqe) A00(interfaceC44395Kvy, this)).A0C()) {
                    interfaceC44395Kvy.CGj();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C39656Isk c39656Isk = (C39656Isk) this.A00;
                c39656Isk.A0B();
                C37455Hqz c37455Hqz = c39656Isk.A0A;
                if (c37455Hqz != null) {
                    c37455Hqz.A0G();
                    return C0Es.A00;
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 44:
                J10 j10 = (J10) objA022;
                C24750yX.A0G(j10, 0);
                C39656Isk c39656Isk2 = (C39656Isk) this.A00;
                C37455Hqz c37455Hqz2 = c39656Isk2.A0A;
                if (c37455Hqz2 != null) {
                    EnumC39782Iup enumC39782Iup = c37455Hqz2.A08.A00;
                    boolean z5 = false;
                    if (enumC39782Iup == EnumC39782Iup.A03) {
                        z5 = true;
                        C39656Isk.A04(c39656Isk2, j10, false, false);
                    }
                    return Boolean.valueOf(z5);
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 45:
                InterfaceC44170KsE interfaceC44170KsE = (InterfaceC44170KsE) objA022;
                C37455Hqz c37455Hqz3 = ((C39656Isk) A00(interfaceC44170KsE, this)).A0A;
                if (c37455Hqz3 != null) {
                    c37455Hqz3.A0E(interfaceC44170KsE, true);
                    return C0Es.A00;
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 46:
                ((AbstractC41978Jt9) this.A00).A0D(C43896Kn6.A00);
                return C0Es.A00;
            case 47:
                C39656Isk c39656Isk3 = (C39656Isk) this.A00;
                boolean z6 = c39656Isk3.A0Q;
                str = "nuxViewModel";
                AnonymousClass473 anonymousClass4734 = ((AbstractC41978Jt9) c39656Isk3).A01;
                C37465HrF c37465HrF = c39656Isk3.A0G;
                if (z6) {
                    if (c37465HrF != null) {
                        C41782JnS c41782JnS = c39656Isk3.A05;
                        C24750yX.A0G(c41782JnS, 3);
                        IM6 im62 = new IM6();
                        im62.A00 = anonymousClass4734;
                        im62.A02 = c37465HrF;
                        im62.A01 = c41782JnS;
                        im6 = im62;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return im6;
                    }
                } else if (c37465HrF != null) {
                    return new C38528IOv(anonymousClass4734, c39656Isk3.A05, c37465HrF);
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((C38420IKr) this.A00).A01.invoke();
                return C0Es.A00;
        }
    }
}
