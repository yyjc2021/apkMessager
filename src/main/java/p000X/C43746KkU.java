package p000X;

import android.animation.AnimatorSet;
import android.app.Application;
import android.os.Build;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkU */
/* loaded from: classes8.dex */
public final class C43746KkU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2562$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43746KkU(Object obj, int i) {
        super(0);
        this.f2562$t = i;
        this.A00 = obj;
    }

    public static C43746KkU A00(Object obj, int i) {
        return new C43746KkU(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0191  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C37467HrI c37467HrI;
        float fA02;
        boolean z;
        Function1 function1;
        Object c39548Iqp;
        AbstractC37452Hqt abstractC37452Hqt;
        InterfaceC44176KsK interfaceC44176KsK;
        C38503INw c38503INw;
        switch (this.f2562$t) {
            case 0:
                return this.A00;
            case 1:
                return AbstractC22353AkE.A0t(this.A00);
            case 2:
                return AbstractC22360AkL.A0I(this.A00);
            case 3:
                C39643IsX c39643IsX = (C39643IsX) this.A00;
                boolean zA1Z = C18P.A1Z(c39643IsX.A06);
                Application application = c39643IsX.requireActivity().getApplication();
                C24750yX.A0C(application);
                AnonymousClass473 anonymousClass473A09 = c39643IsX.A09();
                C41916Jrg c41916Jrg = (C41916Jrg) c39643IsX.A07.getValue();
                boolean zA1Z2 = C18P.A1Z(c39643IsX.A05);
                ImagineMEmuParams imagineMEmuParamsA0l = AbstractC36439HSu.A0l(c39643IsX.A0A);
                if (zA1Z) {
                    C18O.A1N(c41916Jrg, 3, imagineMEmuParamsA0l);
                    C37468HrJ c37468HrJ = new C37468HrJ(application);
                    c37468HrJ.A00 = application;
                    c37468HrJ.A01 = anonymousClass473A09;
                    c37468HrJ.A02 = c41916Jrg;
                    c37468HrJ.A04 = zA1Z2;
                    c37468HrJ.A03 = imagineMEmuParamsA0l;
                    c37467HrI = c37468HrJ;
                } else {
                    C24750yX.A0J(anonymousClass473A09, c41916Jrg);
                    C24750yX.A0G(imagineMEmuParamsA0l, 5);
                    C37467HrI c37467HrI2 = new C37467HrI(application);
                    c37467HrI2.A00 = application;
                    c37467HrI2.A01 = anonymousClass473A09;
                    c37467HrI2.A02 = c41916Jrg;
                    c37467HrI2.A04 = zA1Z2;
                    c37467HrI2.A03 = imagineMEmuParamsA0l;
                    c37467HrI = c37467HrI2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37467HrI;
            case 4:
                Function1 function12 = (Function1) this.A00;
                C24750yX.A0G(function12, 0);
                C39643IsX c39643IsX2 = new C39643IsX();
                c39643IsX2.A00 = function12;
                return c39643IsX2;
            case 5:
            case 6:
            case 7:
            case 8:
                AbstractC36435HSq.A1B(((C39654Isi) this.A00).A06).A08(C39550Iqr.A00);
                return AnonymousClass001.A0K();
            case 9:
            case 15:
                return ((AbstractC41978Jt9) this.A00).A09().A04().getViewModelStore();
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            default:
                throw AnonymousClass001.A0R("getValue");
            case 16:
                function1 = ((IP9) this.A00).A02;
                c39548Iqp = C39554Iqv.A00;
                function1.invoke(c39548Iqp);
                return C0Es.A00;
            case 17:
                abstractC37452Hqt = ((IKG) this.A00).A00;
                abstractC37452Hqt.A08(C39561Ir2.A00);
                return C0Es.A00;
            case 18:
                function1 = ((C38446ILr) this.A00).A02;
                function1.invoke(C39553Iqu.A00);
                interfaceC44176KsK = KNQ.A00;
                c39548Iqp = new C39548Iqp(interfaceC44176KsK);
                function1.invoke(c39548Iqp);
                return C0Es.A00;
            case 19:
                function1 = ((C38446ILr) this.A00).A02;
                function1.invoke(C39557Iqy.A00);
                interfaceC44176KsK = KNS.A00;
                c39548Iqp = new C39548Iqp(interfaceC44176KsK);
                function1.invoke(c39548Iqp);
                return C0Es.A00;
            case 20:
                List list = ((C38446ILr) this.A00).A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    InterfaceC44174KsI interfaceC44174KsI = (InterfaceC44174KsI) obj;
                    C24750yX.A0G(interfaceC44174KsI, 2);
                    J9Q j9q = new J9Q();
                    j9q.A00 = i;
                    j9q.A01 = interfaceC44174KsI;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(j9q);
                    i = i2;
                }
                return arrayListA1R;
            case 21:
                C37300Hmo c37300Hmo = (C37300Hmo) this.A00;
                c37300Hmo.A0E = false;
                AnimatorSet animatorSet = c37300Hmo.A00;
                if (animatorSet.isStarted()) {
                    animatorSet.end();
                }
                animatorSet.removeAllListeners();
                return C0Es.A00;
            case 22:
                ((C38447ILs) this.A00).A02.invoke();
                return C0Es.A00;
            case 23:
                C479229a c479229a = (C479229a) this.A00;
                C50202Iy c50202Iy = C50202Iy.A01;
                C24750yX.A0C(c50202Iy);
                return AbstractC42038JuL.A08(c479229a, c50202Iy.A01(C2J0.A02));
            case 24:
                C479229a c479229a2 = (C479229a) this.A00;
                C50202Iy c50202Iy2 = C50202Iy.A01;
                C24750yX.A0C(c50202Iy2);
                return AbstractC42038JuL.A08(c479229a2, c50202Iy2.A01(C2J0.A03));
            case 25:
                C479229a c479229a3 = (C479229a) this.A00;
                C50202Iy c50202Iy3 = C50202Iy.A01;
                C24750yX.A0C(c50202Iy3);
                return AbstractC42038JuL.A08(c479229a3, c50202Iy3.A01(C2J0.A04));
            case 26:
            case 29:
                ((C52886Pv8) this.A00).A00.disconnect();
                return C0Es.A00;
            case 27:
                C479229a c479229a4 = (C479229a) this.A00;
                EnumC39812IvJ enumC39812IvJ = EnumC39812IvJ.A03;
                C24750yX.A0G(c479229a4, 0);
                Object objA0M = c479229a4.AgU().A0M(JAC.class);
                if (objA0M != null) {
                    return ((JAC) objA0M).A01.Akb(AbstractC480329m.A00(c479229a4), enumC39812IvJ);
                }
                throw AnonymousClass001.A0O();
            case 28:
                abstractC37452Hqt = null;
                abstractC37452Hqt.A08(C39561Ir2.A00);
                return C0Es.A00;
            case 30:
                C2JG c2jg = (C2JG) this.A00;
                if (AbstractC165627oS.A1Y(c2jg)) {
                    c2jg.A02();
                }
                return C0Es.A00;
            case 31:
                return AbstractC22352AkD.A0K(A00(this.A00, 30));
            case 32:
                return false;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (!AbstractC33121bL.A0P()) {
                    C1BN.A0A();
                    z = C18N.A1X(C1CO.A08(), 36324071726797999L);
                }
                return Boolean.valueOf(z);
            case 34:
                long jA06 = AbstractC165617oR.A06();
                return Ca6.A00((C479229a) this.A00, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0G()), AbstractC22352AkD.A0f(jA06), AbstractC22352AkD.A0f(jA06));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return Float.valueOf(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A0L));
            case 36:
                return Float.valueOf(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A0V));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                throw AnonymousClass001.A0R("currentPage");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((C2JG) this.A00).A05(C43934Kni.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                fA02 = AbstractC42038JuL.A02((C479229a) this.A00, EnumC40030Iyu.A0D);
                return AbstractC36438HSt.A0n(fA02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C479229a c479229a5 = (C479229a) this.A00;
                EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A12;
                C24750yX.A0I(c479229a5, enumC40032Iyw);
                return AbstractC42038JuL.A09(c479229a5, enumC40032Iyw, null, null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return Integer.valueOf(AbstractC165627oS.A1Y((C2JG) this.A00) ? 8 : 1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC165627oS.A1Y((C2JG) this.A00) ? EnumC40029Iyt.A0C : EnumC40029Iyt.A0B;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c38503INw = (C38503INw) this.A00;
                function1 = c38503INw.A05;
                c39548Iqp = c38503INw.A02;
                function1.invoke(c39548Iqp);
                return C0Es.A00;
            case 44:
                c38503INw = (C38503INw) this.A00;
                function1 = c38503INw.A07;
                c39548Iqp = c38503INw.A02;
                function1.invoke(c39548Iqp);
                return C0Es.A00;
            case 45:
                c38503INw = (C38503INw) this.A00;
                function1 = c38503INw.A06;
                c39548Iqp = c38503INw.A02;
                function1.invoke(c39548Iqp);
                return C0Es.A00;
            case 46:
                if (Build.VERSION.SDK_INT < 33) {
                    InterfaceC44260Kth interfaceC44260Kth = ((C38503INw) this.A00).A01;
                    if (((KAA) interfaceC44260Kth).A00 != 0) {
                        interfaceC44260Kth.requestPermission();
                        return C0Es.A00;
                    }
                }
                c38503INw = (C38503INw) this.A00;
                function1 = c38503INw.A08;
                c39548Iqp = c38503INw.A02;
                function1.invoke(c39548Iqp);
                return C0Es.A00;
            case 47:
                fA02 = AbstractC42038JuL.A01((C479229a) this.A00, EnumC40029Iyt.A0w);
                return AbstractC36438HSt.A0n(fA02);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC42038JuL.A07((C479229a) this.A00, EnumC40033Iyx.A3H);
            case 49:
                C2H4 c2h4 = (C2H4) this.A00;
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA0Q = AbstractC165637oT.A0Q(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0), num, AbstractC42038JuL.A03(c2h4, EnumC40033Iyx.A31, null), 2);
                C41681s6 c41681s6 = c2h4.A00;
                return C2H5.A0Y(c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0Q);
        }
    }
}
