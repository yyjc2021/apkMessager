package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kki */
/* loaded from: classes8.dex */
public final class C43760Kki extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2576$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43760Kki(Object obj, int i) {
        super(0);
        this.f2576$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43760Kki(obj, i));
    }

    public static C43760Kki A01(Object obj, int i) {
        return new C43760Kki(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d0  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
        C39642IsW c39642IsWA00;
        C43760Kki c43760KkiA01;
        Function1 function1;
        Object c25875CHv;
        C40343JAm c40343JAm;
        String str;
        float fA03;
        C25812CDy c25812CDy;
        switch (this.f2576$t) {
            case 0:
                function1 = (Function1) this.A00;
                c25875CHv = C42781KLe.A00;
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 1:
            case 2:
                KKK kkkA0D = JHB.A00((Fragment) this.A00).A0D();
                if (kkkA0D != null) {
                    kkkA0D.A04(null);
                }
                return C0Es.A00;
            case 3:
                C39632IsM c39632IsM = (C39632IsM) this.A00;
                AbstractC36437HSs.A0t(c39632IsM).A0N(A01(c39632IsM, 2));
                return C0Es.A00;
            case 4:
                C39672It0 c39672It0 = C39672It0.A00;
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1i;
                AbstractC37436Hqc abstractC37436Hqc = (AbstractC37436Hqc) this.A00;
                return AbstractC22352AkD.A10(new C42023Ju0(null, null, abstractC37436Hqc.A03(), new C41778JnO(EnumC40032Iyw.A2b, null, EnumC40033Iyx.A3e, EnumC40033Iyx.A3d, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43986Kod.A00(abstractC37436Hqc, 13), 2132026375), c39672It0, enumC40033Iyx, null, null, "", null, null, 16640686, false, true, false, false, false));
            case 5:
            case 12:
            case 13:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (!C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    throw AbstractC36439HSu.A0m(threadCurrentThread);
                }
                return AbstractC22353AkE.A0t(this.A00);
            case 6:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 47:
                return this.A00;
            case 7:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 8:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 9:
                C39632IsM c39632IsM2 = (C39632IsM) this.A00;
                return new C37480HrV(c39632IsM2.requireActivity().getApplication(), c39632IsM2);
            case 10:
                return ((ImagineVideoParams) ((C39567IrH) this.A00).A02.getValue()).A00;
            case 11:
                return AbstractC36435HSq.A17(this.A00);
            case 14:
                C39629IsJ c39629IsJ = (C39629IsJ) this.A00;
                C39629IsJ.A01(c39629IsJ, null);
                ImagineVideoViewModel imagineVideoViewModel = JHC.A00(c39629IsJ).A02;
                if (imagineVideoViewModel != null) {
                    C40343JAm c40343JAm2 = JHC.A00(c39629IsJ).A01;
                    if (c40343JAm2 != null) {
                        ImagineVideoViewModel.A05(c40343JAm2, imagineVideoViewModel);
                        return C0Es.A00;
                    }
                    str = "promptPiece";
                } else {
                    str = "viewModel";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                ((C53903QiJ) this.A00).A03();
                return C0Es.A00;
            case 16:
                C479229a c479229a = (C479229a) this.A00;
                return Integer.valueOf(AbstractC36439HSu.A09(c479229a) - AbstractC165637oT.A05(c479229a, 62.0d));
            case 17:
                C479229a c479229a2 = (C479229a) this.A00;
                Integer num = C0RG.A00;
                C24750yX.A0I(c479229a2, num);
                Object objA0M = c479229a2.A06.A0M(JAC.class);
                if (objA0M != null) {
                    return Integer.valueOf(((JAC) objA0M).A01.B8X(num));
                }
                throw AnonymousClass001.A0O();
            case 18:
                return Long.valueOf(AbstractC93754aD.A0A(((IL3) this.A00).A00));
            case 19:
                int iA05 = AbstractC165637oT.A05((C479229a) this.A00, 20.0d);
                return new C37262Hm3(iA05, iA05, iA05, iA05);
            case 20:
                AbstractC41456Jhw.A00((C2JG) this.A00, AnonymousClass001.A0K());
                return C0Es.A00;
            case 21:
                return new PorterDuffColorFilter(AbstractC42038JuL.A03((C479229a) this.A00, EnumC40033Iyx.A3l, null), PorterDuff.Mode.DST_ATOP);
            case 22:
                C38474IMt c38474IMt = (C38474IMt) this.A00;
                if (c38474IMt.A03 && (c40343JAm = c38474IMt.A01) != null) {
                    c38474IMt.A02.invoke(c40343JAm);
                }
                return C0Es.A00;
            case 23:
                return Integer.valueOf(AbstractC22358AkJ.A0J(((C479229a) this.A00).A06).widthPixels);
            case 24:
                return new KAN((C2JG) this.A00);
            case 25:
            case 44:
                ((C36894Hf4) this.A00).A03();
                return C0Es.A00;
            case 26:
                return AbstractC22352AkD.A0K(A01(this.A00, 25));
            case 27:
                C39572IrM c39572IrM = (C39572IrM) this.A00;
                ((ImagineVideoViewModel) c39572IrM).A03 = AbstractC22353AkE.A16(AbstractC42501to.A00, new C36564HYr(c39572IrM.A00, c39572IrM, (InterfaceC09350Kg) null, 11), ViewModelKt.getViewModelScope(c39572IrM));
                return C0Es.A00;
            case 28:
                ImagineVideoViewModel.A0B((ImagineVideoViewModel) this.A00);
                return C0Es.A00;
            case 29:
                ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) this.A00;
                Application application = imagineVideoViewModel2.A0B;
                C4D0 viewModelScope = ViewModelKt.getViewModelScope(imagineVideoViewModel2);
                long jA0C = AbstractC22358AkJ.A0C(imagineVideoViewModel2.A0I);
                C37450Hqr c37450Hqr = new C37450Hqr(application);
                c37450Hqr.A06 = viewModelScope;
                c37450Hqr.A03 = jA0C;
                int iA07 = AbstractC36435HSq.A07(AbstractC36437HSs.A00(jA0C));
                U5H u5h = U5H.A01;
                C24750yX.A0G(u5h, 3);
                JZY jzy = new JZY();
                jzy.A01 = 0.0f;
                jzy.A00 = 0.0f;
                jzy.A04 = u5h;
                jzy.A02 = iA07;
                jzy.A03 = 0L;
                jzy.A05 = false;
                C0VW c0vwA11 = AbstractC22355AkG.A11(jzy);
                c37450Hqr.A09 = c0vwA11;
                c37450Hqr.A0A = AbstractC22352AkD.A0z(c0vwA11);
                C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 1);
                c37450Hqr.A08 = c07370AoA00;
                C0B1.A03(viewModelScope, AbstractC22355AkG.A0c(new C43330KdX(c37450Hqr, null, 18), C0Qt.A00(c07370AoA00, 100L)));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37450Hqr;
            case 30:
                C39642IsW c39642IsW = (C39642IsW) this.A00;
                return AbstractC26542CfQ.A00(((C42770KKr) c39642IsW.A07()).A00.A01.A00, new C28303DTx(), c39642IsW.A02);
            case 31:
                C39642IsW c39642IsW2 = (C39642IsW) this.A00;
                function1 = ((C42770KKr) c39642IsW2.A07()).A01;
                String strA00 = ((C23105AxC) c39642IsW2.A03.getValue()).A08.A00();
                C24750yX.A0C(strA00);
                C40182J3w c40182J3w = new C40182J3w();
                c40182J3w.A01 = true;
                c40182J3w.A00 = strA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25875CHv = new C25875CHv(c40182J3w);
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c39642IsWA00 = JHH.A00((Fragment) this.A00);
                c43760KkiA01 = null;
                ((C42770KKr) c39642IsWA00.A07()).A01.invoke(new C39594Irk(null));
                c39642IsWA00.A0H(c43760KkiA01);
                return C0Es.A00;
            case 36:
                c39642IsWA00 = JHH.A00((Fragment) this.A00);
                c43760KkiA01 = null;
                c39642IsWA00.A0H(c43760KkiA01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c39642IsWA00 = JHH.A00((Fragment) this.A00);
                c43760KkiA01 = A01(c39642IsWA00, 31);
                c39642IsWA00.A0H(c43760KkiA01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) this.A00;
                if (!(interfaceC30055E6s instanceof C25812CDy) || (c25812CDy = (C25812CDy) interfaceC30055E6s) == null) {
                    fA03 = AbstractC36438HSt.A03(interfaceC30055E6s instanceof C25806CDs ? 1 : 0);
                } else {
                    fA03 = c25812CDy.A00();
                    if (Float.valueOf(fA03) == null) {
                    }
                }
                return Float.valueOf(fA03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BL_TR;
                int[] iArrA1Z = AbstractC36435HSq.A1Z();
                // fill-array-data instruction
                iArrA1Z[0] = -15461356;
                iArrA1Z[1] = -14474461;
                C62O c62o = new C62O(orientation, iArrA1Z);
                c62o.setShape(1);
                return c62o;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                ContextualTaskParams contextualTaskParams = (ContextualTaskParams) ((KL0) abstractC37438Hqe.A07()).A00.A01;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC37438Hqe);
                Context contextA08 = AbstractC22353AkE.A08(abstractC37438Hqe.requireContext());
                AnonymousClass473 anonymousClass473 = ((KL0) abstractC37438Hqe.A07()).A00.A00;
                AbstractC22360AkL.A1N(contextualTaskParams, anonymousClass473);
                C42309K2o c42309K2o = new C42309K2o();
                c42309K2o.A03 = contextualTaskParams;
                c42309K2o.A01 = lifecycleScope;
                c42309K2o.A00 = contextA08;
                c42309K2o.A02 = anonymousClass473;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42309K2o;
            case 45:
                return C36894Hf4.A00(this.A00);
            case 46:
                return AbstractC42038JuL.A0A((C479229a) this.A00, EnumC40032Iyw.A1h, EnumC40033Iyx.A2u);
        }
    }
}
