package p000X;

import android.animation.Animator;
import android.app.Application;
import androidx.fragment.app.Fragment;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.cameraroll.model.CanvasCameraRollParams;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import java.util.Collection;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkX */
/* loaded from: classes8.dex */
public final class C43749KkX extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2565$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43749KkX(Object obj, int i) {
        super(0);
        this.f2565$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43749KkX(obj, i));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04f5  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        Integer num;
        Pattern patternA0r;
        InterfaceC89164Ds hv1;
        Integer num2;
        Pattern patternA0s;
        HV1 hv12;
        boolean z2;
        KLW klw;
        int i;
        boolean z3;
        C39569IrJ c39569IrJ;
        C39569IrJ c39569IrJ2;
        C38467IMm c38467IMm;
        AnonymousClass473 anonymousClass473A09;
        C0K4 c0k4;
        Function2 function2;
        switch (this.f2565$t) {
            case 0:
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61672qw.A00(AbstractC93754aD.A0S(C0RG.A01, 100.0f, 0), C0RG.A00, 100.0f, 0);
                C38437ILi c38437ILi = (C38437ILi) this.A00;
                return new C81573qV(c29xA00.A00(c38437ILi.A00), C36628Had.A00(c38437ILi, 20));
            case 1:
                IMM imm = (IMM) this.A00;
                String str = imm.A01;
                if (str != null && (function2 = imm.A02) != null) {
                    function2.invoke(str, null);
                }
                return C0Es.A00;
            case 2:
                C23154Ay6 c23154Ay6 = (C23154Ay6) this.A00;
                long j = C23154Ay6.A0k;
                z = false;
                if (c23154Ay6.A0i) {
                    c23154Ay6.A0i = false;
                }
                return Boolean.valueOf(z);
            case 3:
                ((Animator) AbstractC22354AkF.A0w(this.A00)).cancel();
                return C0Es.A00;
            case 4:
                return Float.valueOf(AbstractC165637oT.A05((C479229a) this.A00, 40.0d));
            case 5:
                z = this.A00 != null;
                return Boolean.valueOf(z);
            case 6:
                C38580IQw c38580IQw = (C38580IQw) this.A00;
                C41780JnQ c41780JnQ = c38580IQw.A04;
                C40348JAr c40348JAr = c41780JnQ.A00;
                if (c40348JAr == null) {
                    return C38580IQw.A05(c38580IQw, c38580IQw.A05, true);
                }
                InterfaceC44188KsW interfaceC44188KsW = c40348JAr.A01;
                if (interfaceC44188KsW instanceof C42868KOq) {
                    InterfaceC44640Kzz interfaceC44640Kzz = c38580IQw.A02;
                    InterfaceC44493Kxa interfaceC44493Kxa = c38580IQw.A01;
                    C43991Kom c43991KomA01 = C43991Kom.A01(c38580IQw, 5);
                    C38467IMm c38467IMm2 = new C38467IMm();
                    c38467IMm2.A03 = c40348JAr;
                    c38467IMm2.A02 = c41780JnQ;
                    c38467IMm2.A01 = interfaceC44640Kzz;
                    c38467IMm2.A00 = interfaceC44493Kxa;
                    c38467IMm2.A04 = c43991KomA01;
                    c38467IMm = c38467IMm2;
                } else {
                    if (!(interfaceC44188KsW instanceof C42867KOp)) {
                        throw C18N.A16();
                    }
                    InterfaceC44640Kzz interfaceC44640Kzz2 = c38580IQw.A02;
                    InterfaceC44493Kxa interfaceC44493Kxa2 = c38580IQw.A01;
                    C40977Ja7 c40977Ja7 = c38580IQw.A05;
                    C36628Had c36628HadA00 = C36628Had.A00(c38580IQw, 21);
                    C24750yX.A0G(c40977Ja7, 5);
                    IN8 in8 = new IN8();
                    in8.A04 = c40348JAr;
                    in8.A02 = c41780JnQ;
                    in8.A01 = interfaceC44640Kzz2;
                    in8.A00 = interfaceC44493Kxa2;
                    in8.A03 = c40977Ja7;
                    in8.A05 = c36628HadA00;
                    c38467IMm = in8;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38467IMm;
            case 7:
                InterfaceC44640Kzz interfaceC44640Kzz3 = ((C38557IPy) this.A00).A02;
                if (interfaceC44640Kzz3 != null) {
                    interfaceC44640Kzz3.CR0();
                }
                return C43742KkQ.A00(1);
            case 8:
                return Boolean.valueOf(((C38467IMm) this.A00).A03.A06);
            case 9:
                num = C0RG.A00;
                patternA0r = AbstractC36436HSr.A0r(((C41957JsS) this.A00).A0M ? "(?<=[\\s_~'\"(]|^)(\\*\\*)(\\S(?:.*?\\S)??)(\\*\\*)(?=[\\s_~,.;:!?'\")]|$)" : "(?<=[\\s_~'\"(]|^)(\\*)(\\S(?:.*?\\S)??)(\\*)(?=[\\s_~,.;:!?'\")]|$)");
                hv1 = KLA.A00;
                z3 = true;
                return new KLF(hv1, KLF.A08, num, patternA0r, z3, z3, z3, z3);
            case 10:
                num2 = C0RG.A01;
                patternA0s = AbstractC36436HSr.A0s("(^ *[*-]\\s.*$)", 8);
                hv12 = new HV1(this.A00, 5);
                z2 = true;
                klw = new KLW(1);
                return new KLF(hv12, klw, num2, patternA0s, z2, false, z2, false);
            case 11:
                C41957JsS c41957JsS = (C41957JsS) this.A00;
                return AbstractC12100Xa.A0e((Iterable) c41957JsS.A0H.getValue(), (Collection) c41957JsS.A08.getValue());
            case 12:
                num = C0RG.A0Y;
                patternA0r = AbstractC36436HSr.A0r(((C41957JsS) this.A00).A0M ? "(?<=[\\s*~'\"(]|^)(\\*)(\\S(?:.*?\\S)??)(\\*)(?=[\\s*~,.;:!?'\")]|$)" : "(?<=[\\s*~'\"(]|^)(_)(\\S(?:.*?\\S)??)(_)(?=[\\s*~,.;:!?'\")]|$)");
                hv1 = KLB.A00;
                z3 = true;
                return new KLF(hv1, KLF.A08, num, patternA0r, z3, z3, z3, z3);
            case 13:
                num2 = C0RG.A04;
                patternA0s = AbstractC36436HSr.A0r(C18M.A00(892));
                hv12 = new HV1(this.A00, 6);
                i = 2;
                klw = new KLW(i);
                z2 = true;
                return new KLF(hv12, klw, num2, patternA0s, z2, false, z2, false);
            case 14:
                C41957JsS c41957JsS2 = (C41957JsS) this.A00;
                if (c41957JsS2.A02 != null) {
                    return new KLF(new HV1(c41957JsS2, 7), new KLW(4), C0RG.A0N, AbstractC36436HSr.A0s(C18M.A00(634), 8), true, false, true, false);
                }
                return null;
            case 15:
                num2 = C0RG.A0C;
                patternA0s = AbstractC36436HSr.A0s("(^([1-9][0-9]?)\\.\\s.*$)", 8);
                hv12 = new HV1(this.A00, 8);
                i = 5;
                klw = new KLW(i);
                z2 = true;
                return new KLF(hv12, klw, num2, patternA0s, z2, false, z2, false);
            case 16:
                num = C0RG.A04;
                patternA0r = AbstractC36436HSr.A0r(C18M.A00(1395));
                hv1 = new HV1(this.A00, 9);
                z3 = false;
                return new KLF(hv1, KLF.A08, num, patternA0r, z3, z3, z3, z3);
            case 17:
                num = C0RG.A0j;
                patternA0r = AbstractC36436HSr.A0r(((C41957JsS) this.A00).A0M ? "(?<=[\\s*_'\"(]|^)(~~)(\\S(?:.*?\\S)??)(~~)(?=[\\s*_,.;:!?'\")]|$)" : "(?<=[\\s*_'\"(]|^)(~)(\\S(?:.*?\\S)??)(~)(?=[\\s*_,.;:!?'\")]|$)");
                hv1 = KLE.A00;
                z3 = true;
                return new KLF(hv1, KLF.A08, num, patternA0r, z3, z3, z3, z3);
            case 18:
                C479229a c479229a = (C479229a) this.A00;
                C29X c29xA002 = C61682qx.A00(null, C0RG.A08, 0, AbstractC22357AkI.A06());
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                Integer num3 = C0RG.A00;
                Integer num4 = C0RG.A01;
                long jA0B = AbstractC165627oS.A0B();
                C29X c29x = new C29X(null, null);
                Integer num5 = C0RG.A0D;
                C29X c29xA003 = c29x.A00(C61682qx.A00(null, num5, 0, jA0B));
                Integer numA0n = AbstractC36436HSr.A0n();
                c2h4A0V.A00(new C38563IQe(c29xA003, null, null, null, null, null, null, "Medium Button", num3, num3, num4, numA0n, numA0n, null, true));
                long jA08 = AbstractC22358AkJ.A08();
                c2h4A0V.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA08)), null, null, null, null, null, null, "Large Button", num4, num3, num4, numA0n, numA0n, null, true));
                c2h4A0V.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA0B)), null, null, null, null, null, null, "Primary Button", num3, num3, num4, numA0n, numA0n, null, true));
                c2h4A0V.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA0B)), null, null, null, null, null, null, "Primary Deemphasized Button", num3, C0RG.A0N, num4, numA0n, numA0n, null, true));
                c2h4A0V.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA0B)), null, null, null, null, null, null, "Text Button", num3, C0RG.A0C, num4, numA0n, numA0n, null, true));
                c2h4A0V.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA0B)), null, null, null, null, null, null, "Consent Secondary Button", num3, num4, num4, numA0n, numA0n, null, true));
                c2h4A0V.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA08)), null, null, null, null, null, null, "Consent Primary Button", num3, C0RG.A0Y, num4, numA0n, numA0n, null, true));
                return AbstractC165607oQ.A0Y(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA0B)), null, null, null, null, null, null, "Disabled Button", num3, num3, num4, numA0n, numA0n, null, false), c41681s6, c2h4A0V, c29xA002);
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                ((Function1) this.A00).invoke(EnumC39781Iuo.A02);
                return C0Es.A00;
            case 24:
                Fragment fragmentA0c = AbstractC36437HSs.A0c((Fragment) this.A00);
                if (!(fragmentA0c instanceof C39569IrJ) || (c39569IrJ = (C39569IrJ) fragmentA0c) == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be CanvasCameraRollLauncherFragment");
                }
                return Integer.valueOf(((CanvasCameraRollParams) c39569IrJ.A01.getValue()).A00);
            case 25:
                Fragment fragmentA0c2 = AbstractC36437HSs.A0c((Fragment) this.A00);
                if (!(fragmentA0c2 instanceof C39569IrJ) || (c39569IrJ2 = (C39569IrJ) fragmentA0c2) == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be CanvasCameraRollLauncherFragment");
                }
                return ((CanvasCameraRollParams) c39569IrJ2.A01.getValue()).A01;
            case 26:
            case 27:
            case 29:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 46:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (!C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    throw AbstractC36439HSu.A0m(threadCurrentThread);
                }
                return AbstractC22353AkE.A0t(this.A00);
            case 28:
            case 45:
                return AbstractC36435HSq.A17(this.A00);
            case 30:
                AbstractC37436Hqc abstractC37436Hqc = (AbstractC37436Hqc) this.A00;
                return C42023Ju0.A00(C29X.A02, null, AbstractC36437HSs.A0u(abstractC37436Hqc), new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026375), EnumC40033Iyx.A1i, C18N.A0t(abstractC37436Hqc.requireContext(), 2132026498), null, 16775358, 0L, false, false, true, false);
            case 31:
                if (AbstractC36435HSq.A19(AbstractC41823JoG.A01((Fragment) this.A00).A0A).A00 == EnumC77263iL.A01) {
                }
                return Boolean.valueOf(z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return this.A00;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC22353AkE.A0t(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC22360AkL.A0I(this.A00);
            case 36:
                Fragment fragment = (Fragment) this.A00;
                AbstractC41823JoG.A00(fragment).A05(false);
                AbstractC41823JoG.A01(fragment).A0J();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Fragment fragment2 = (Fragment) this.A00;
                Application applicationA0N = AbstractC36438HSt.A0N(fragment2);
                AnonymousClass473 anonymousClass473A092 = AbstractC41823JoG.A01(fragment2).A09();
                ImagineCanvasParams imagineCanvasParamsA19 = AbstractC36435HSq.A19(AbstractC41823JoG.A01(fragment2).A0A);
                C41789Jna c41789JnaA00 = AbstractC41823JoG.A00(fragment2);
                InterfaceC17500kW interfaceC17500kW = ((C42884KPg) AbstractC41823JoG.A01(fragment2).A08.getValue()).A01;
                C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(AbstractC41823JoG.A01(fragment2), 6);
                C43346Kdu c43346Kdu = new C43346Kdu(AbstractC41823JoG.A01(fragment2), 0);
                C41689Jlq c41689Jlq = AbstractC41823JoG.A01(fragment2).A06;
                C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(AbstractC41823JoG.A01(fragment2), 4);
                C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(AbstractC41823JoG.A01(fragment2), 7);
                C43749KkX c43749KkX = new C43749KkX(fragment2, 36);
                C24750yX.A0G(imagineCanvasParamsA19, 3);
                C18O.A1N(c41789JnaA00, 4, interfaceC17500kW);
                C24750yX.A0G(c41689Jlq, 8);
                C37474HrP c37474HrP = new C37474HrP(applicationA0N);
                c37474HrP.A00 = applicationA0N;
                c37474HrP.A01 = anonymousClass473A092;
                c37474HrP.A03 = imagineCanvasParamsA19;
                c37474HrP.A02 = c41789JnaA00;
                c37474HrP.A0A = interfaceC17500kW;
                c37474HrP.A08 = c43345KdpA1L;
                c37474HrP.A09 = c43346Kdu;
                c37474HrP.A04 = c41689Jlq;
                c37474HrP.A06 = c43344KdoA1M;
                c37474HrP.A07 = c43345KdpA1L2;
                c37474HrP.A05 = c43749KkX;
                c38467IMm = c37474HrP;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38467IMm;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC37436Hqc abstractC37436Hqc2 = (AbstractC37436Hqc) this.A00;
                return C42023Ju0.A00(C61682qx.A00(null, C0RG.A0A, 0, AbstractC22357AkI.A06()), null, AbstractC36437HSs.A0u(abstractC37436Hqc2), null, null, C18N.A0t(abstractC37436Hqc2.requireContext(), 2132026501), null, 16776702, 0L, false, false, false, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                Fragment fragment3 = (Fragment) this.A00;
                Application applicationA0N2 = AbstractC36438HSt.A0N(fragment3);
                AnonymousClass473 anonymousClass473A093 = AbstractC40489JGi.A00(fragment3).A09();
                ImagineCanvasParams imagineCanvasParamsA192 = AbstractC36435HSq.A19(AbstractC40489JGi.A00(fragment3).A09);
                C41789Jna c41789Jna = (C41789Jna) AbstractC40489JGi.A00(fragment3).A08.getValue();
                C43346Kdu c43346Kdu2 = new C43346Kdu(fragment3, 1);
                C43345Kdp c43345KdpA1L3 = AbstractC36435HSq.A1L(AbstractC40489JGi.A00(fragment3), 9);
                AbstractC22360AkL.A1O(imagineCanvasParamsA192, c41789Jna);
                C37469HrK c37469HrK = new C37469HrK(applicationA0N2);
                c37469HrK.A00 = applicationA0N2;
                c37469HrK.A01 = anonymousClass473A093;
                c37469HrK.A03 = imagineCanvasParamsA192;
                c37469HrK.A02 = c41789Jna;
                c37469HrK.A05 = c43346Kdu2;
                c37469HrK.A04 = c43345KdpA1L3;
                c38467IMm = c37469HrK;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38467IMm;
            case 44:
                C39646Isa c39646Isa = (C39646Isa) this.A00;
                anonymousClass473A09 = c39646Isa.A09();
                c0k4 = c39646Isa.A09;
                ImagineCanvasParams imagineCanvasParamsA193 = AbstractC36435HSq.A19(c0k4);
                return AbstractC41937Js4.A00(imagineCanvasParamsA193, JHN.A00(anonymousClass473A09, imagineCanvasParamsA193.A04));
            case 49:
                C39570IrK c39570IrK = (C39570IrK) this.A00;
                anonymousClass473A09 = c39570IrK.A09();
                c0k4 = c39570IrK.A0A;
                ImagineCanvasParams imagineCanvasParamsA1932 = AbstractC36435HSq.A19(c0k4);
                return AbstractC41937Js4.A00(imagineCanvasParamsA1932, JHN.A00(anonymousClass473A09, imagineCanvasParamsA1932.A04));
        }
    }
}
