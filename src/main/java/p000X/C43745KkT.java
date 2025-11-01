package p000X;

import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkT */
/* loaded from: classes8.dex */
public final class C43745KkT extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2561$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43745KkT(Object obj, int i) {
        super(0);
        this.f2561$t = i;
        this.A00 = obj;
    }

    public static C43745KkT A00(Object obj, int i) {
        return new C43745KkT(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0210  */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.Hqe] */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.Iop] */
    /* JADX WARN: Type inference failed for: r8v12, types: [X.1H4, X.IKQ] */
    /* JADX WARN: Type inference failed for: r8v17, types: [X.1H4, X.IRK] */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.1H4, X.IPq] */
    /* JADX WARN: Type inference failed for: r8v5, types: [X.K2u, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C39423Ion c39423Ion;
        IKP ikp;
        IOZ ioz;
        String strBGD;
        KL5 kl5A01;
        Object value;
        HT5 ht5A0l;
        C39678It6 c39678It6;
        Function1 function1A01;
        CQF cqf;
        C27762D2x c27762D2x;
        CQG cqg;
        switch (this.f2561$t) {
            case 0:
            case 6:
            case 14:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return this.A00;
            case 1:
            case 7:
            case 15:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 2:
            case 8:
            case 16:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 3:
                kl5A01 = C39423Ion.A01((C39423Ion) this.A00);
                kl5A01.A00(null);
                return C0Es.A00;
            case 4:
                C39423Ion c39423Ion2 = (C39423Ion) this.A00;
                c39423Ion2.A00 = true;
                c39423Ion = c39423Ion2;
                Context contextA08 = AbstractC22353AkE.A08(c39423Ion.requireContext());
                AnonymousClass473 anonymousClass473 = KL3.A00(c39423Ion).A00;
                C40982JaC c40982JaC = KL3.A00(c39423Ion).A02;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(c39423Ion);
                ?? c42315K2u = new C42315K2u();
                c42315K2u.A00 = contextA08;
                c42315K2u.A02 = anonymousClass473;
                c42315K2u.A03 = c40982JaC;
                c42315K2u.A01 = lifecycleScope;
                ikp = c42315K2u;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikp;
            case 5:
                C43745KkT c43745KkTA00 = A00(this.A00, 11);
                IKP ikp2 = new IKP();
                ikp2.A00 = c43745KkTA00;
                ikp = ikp2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikp;
            case 9:
            case 10:
                kl5A01 = C39422Iom.A01((C39422Iom) this.A00);
                kl5A01.A00(null);
                return C0Es.A00;
            case 11:
                C39422Iom c39422Iom = (C39422Iom) this.A00;
                TaskViewModel.A09((TaskViewModel) c39422Iom.A00.getValue(), A00(c39422Iom, 9), A00(c39422Iom, 10));
                return C0Es.A00;
            case 12:
                c39423Ion = (AbstractC37438Hqe) this.A00;
                Context contextA082 = AbstractC22353AkE.A08(c39423Ion.requireContext());
                AnonymousClass473 anonymousClass4732 = KL3.A00(c39423Ion).A00;
                C40982JaC c40982JaC2 = KL3.A00(c39423Ion).A02;
                LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(c39423Ion);
                ?? c42315K2u2 = new C42315K2u();
                c42315K2u2.A00 = contextA082;
                c42315K2u2.A02 = anonymousClass4732;
                c42315K2u2.A03 = c40982JaC2;
                c42315K2u2.A01 = lifecycleScope2;
                ikp = c42315K2u2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikp;
            case 13:
                C39425Iop c39425Iop = (C39425Iop) this.A00;
                TaskViewModel taskViewModel = (TaskViewModel) c39425Iop.A01.getValue();
                String strA0t = C18N.A0t(c39425Iop.requireContext(), 2132026749);
                IOZ ioz2 = new IOZ(new C42023Ju0(null, null, null, EnumC39955Ixc.A02, C39671Isz.A00(c39425Iop).A09 ? new C41778JnO(EnumC40032Iyw.A0V, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026744) : null, C39671Isz.A00(c39425Iop).A02, null, null, EnumC40028Iys.A0F, strA0t, null, null, C39671Isz.A00(c39425Iop).A06 ? C24750yX.A07(C41775JnL.A00(EnumC40032Iyw.A1h, null, C0RG.A00, C18N.A0t(c39425Iop.requireContext(), 2132026745), new C36488HVg(c39425Iop, 13))) : C17700kr.A00, AbstractC165627oS.A0H(), false, false, false, true, true, false, false, false, true, false), new KP2(c39425Iop, 3));
                float f = C39671Isz.A00(c39425Iop).A00;
                C43982KoZ c43982KoZA00 = C43982KoZ.A00(c39425Iop, 9);
                C43982KoZ c43982KoZA002 = C43982KoZ.A00(c39425Iop, 10);
                C43745KkT c43745KkTA002 = A00(c39425Iop, 17);
                C24750yX.A0G(taskViewModel, 1);
                ?? c38549IPq = new C38549IPq();
                c38549IPq.A02 = taskViewModel;
                c38549IPq.A01 = ioz2;
                c38549IPq.A00 = f;
                c38549IPq.A05 = c43982KoZA00;
                c38549IPq.A04 = c43982KoZA002;
                c38549IPq.A03 = c43745KkTA002;
                ikp = c38549IPq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikp;
            case 17:
                C39425Iop.A02((C39425Iop) this.A00, null, false);
                return C0Es.A00;
            case 18:
                ?? r4 = (C39425Iop) this.A00;
                r4.A00 = true;
                c39423Ion = r4;
                Context contextA0822 = AbstractC22353AkE.A08(c39423Ion.requireContext());
                AnonymousClass473 anonymousClass47322 = KL3.A00(c39423Ion).A00;
                C40982JaC c40982JaC22 = KL3.A00(c39423Ion).A02;
                LifecycleCoroutineScope lifecycleScope22 = LifecycleOwnerKt.getLifecycleScope(c39423Ion);
                ?? c42315K2u22 = new C42315K2u();
                c42315K2u22.A00 = contextA0822;
                c42315K2u22.A02 = anonymousClass47322;
                c42315K2u22.A03 = c40982JaC22;
                c42315K2u22.A01 = lifecycleScope22;
                ikp = c42315K2u22;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikp;
            case 19:
            case 21:
                ((IR1) this.A00).A03.invoke(null);
                return C0Es.A00;
            case 20:
                IR1 ir1 = (IR1) this.A00;
                TaskViewModel taskViewModel2 = ir1.A02;
                C43745KkT c43745KkTA003 = A00(ir1, 19);
                C0WC c0wc = taskViewModel2.A06;
                C40945JZa c40945JZaA00 = HT5.A00(c0wc);
                if (c40945JZaA00 != null) {
                    C22384Akk c22384Akk = taskViewModel2.A02;
                    C22384Akk.A01(C4SO.A02, C22384Akk.A00(c22384Akk.A02.A01), EnumC40070Izk.A06, EnumC26019CNt.BOTTOM_SHEET, CO1.A09, c22384Akk, c40945JZaA00.A03, null, c40945JZaA00.A04, null);
                    do {
                        value = c0wc.getValue();
                        ht5A0l = AbstractC36436HSr.A0l(c0wc);
                        KPG kpg = new KPG();
                        kpg.A00 = c40945JZaA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c39678It6 = new C39678It6();
                        c39678It6.A00 = kpg;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!c0wc.AH4(value, HT5.A01(null, c39678It6, null, null, null, ht5A0l, null, null, 509)));
                    TaskViewModel.A06(taskViewModel2);
                    AbstractC42681u7.A02(null, null, new C29049DmB(taskViewModel2, c43745KkTA003, null, 42), taskViewModel2.A00, 3);
                }
                return C0Es.A00;
            case 22:
                IR1 ir12 = (IR1) this.A00;
                TaskViewModel taskViewModel3 = ir12.A02;
                C36564HYr.A00(A00(ir12, 21), taskViewModel3, taskViewModel3.A00, 28);
                return C0Es.A00;
            case 23:
                C479229a c479229a = (C479229a) this.A00;
                EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A24;
                C24750yX.A0I(c479229a, enumC40032Iyw);
                return AbstractC42038JuL.A09(c479229a, enumC40032Iyw, null, null);
            case 24:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 25:
            case 26:
                ((C08Q) this.A00).invoke(null, C18N.A0g(), null, null);
                return C0Es.A00;
            case 27:
            case 28:
                AbstractC165617oR.A1Z((Function1) this.A00, false);
                return C0Es.A00;
            case 29:
                ((C38566IQh) this.A00).A00.A07();
                return C0Es.A00;
            case 30:
                return ((IQK) this.A00).A01;
            case 31:
                ((Handler) this.A00).removeCallbacksAndMessages(null);
                return C0Es.A00;
            case 32:
                C2JG c2jg = (C2JG) this.A00;
                AbstractC22355AkG.A1P(c2jg, AnonymousClass001.A1O(AbstractC165627oS.A1Y(c2jg) ? 1 : 0));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Object obj = this.A00;
                C41778JnO c41778JnO = new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A1T, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026375);
                C29Y c29y = C29X.A02;
                return new IOZ(new C42023Ju0(null, C61682qx.A00(null, C0RG.A02, 1, AbstractC165627oS.A0H()), null, c41778JnO, null, null, null, null, "Voice Card Debug", null, null, 16776622, false, false, false, false, false), new KP2(obj, 4));
            case 34:
                function1A01 = (Function1) this.A00;
                CIE cie = new CIE();
                cie.A00 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                cqg = cie;
                c27762D2x = new C27762D2x(CI0.A00, cqg);
                JV2.A01(function1A01, c27762D2x);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                return new C41781JnR(null, null, AbstractC40517JHk.A00(abstractC37438Hqe.requireContext(), EnumC40033Iyx.A40), null, CdsBottomSheetDimmingBehaviour.Default.A00, new C49952O5p(1.0f, false), ((C28545DcZ) abstractC37438Hqe.A07()).A00.A03 ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02, C0RG.A0N, null, 48, true, false, false);
            case 36:
                function1A01 = C28545DcZ.A01((AbstractC37438Hqe) this.A00);
                cqf = CI2.A00;
                c27762D2x = new C27762D2x(cqf, CIG.A00);
                JV2.A01(function1A01, c27762D2x);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function1A01 = C28545DcZ.A01((AbstractC37438Hqe) this.A00);
                cqf = CI1.A00;
                c27762D2x = new C27762D2x(cqf, CIG.A00);
                JV2.A01(function1A01, c27762D2x);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C1v0(((Fragment) this.A00).requireContext());
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C23154Ay6 c23154Ay6A0l = AbstractC22355AkG.A0l((C25859CHf) this.A00);
                C24750yX.A0G(c23154Ay6A0l, 1);
                ?? ikq = new IKQ();
                ikq.A00 = c23154Ay6A0l;
                ikp = ikq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikp;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25859CHf c25859CHf = (C25859CHf) this.A00;
                AnonymousClass473 anonymousClass4733 = ((C28545DcZ) c25859CHf.A07()).A01.A00;
                C23154Ay6 c23154Ay6A0l2 = AbstractC22355AkG.A0l(c25859CHf);
                boolean z = C28545DcZ.A00(c25859CHf).A03.A03;
                if (C28545DcZ.A00(c25859CHf).A03.A06) {
                    C40956JZl c40956JZl = C28545DcZ.A00(c25859CHf).A03;
                    if (c25859CHf.A08() != null) {
                        boolean z2 = c40956JZl.A03;
                        EnumC40032Iyw enumC40032Iyw2 = c40956JZl.A00;
                        boolean z3 = c40956JZl.A07;
                        EnumC40033Iyx enumC40033Iyx = c40956JZl.A02;
                        if (enumC40032Iyw2 == null) {
                            enumC40032Iyw2 = c40956JZl.A03 ? EnumC40032Iyw.A0W : EnumC40032Iyw.A0r;
                        }
                        Integer num = C0RG.A00;
                        C41778JnO c41778JnO2 = new C41778JnO(enumC40032Iyw2, null, enumC40033Iyx, null, null, null, EnumC40028Iys.A02, null, num, C43955Ko3.A00, 2132026375);
                        String strA0t2 = C18N.A0t(c25859CHf.requireContext(), 2132026583);
                        c25859CHf.A09();
                        C1BN.A0A();
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        if (mobileConfigUnsafeContext.Ac4(36321052385625301L)) {
                            strBGD = mobileConfigUnsafeContext.BGD(36884002339096067L);
                            C24750yX.A0C(strBGD);
                        } else {
                            strBGD = mobileConfigUnsafeContext.BGD(1189805506936309245L);
                            C24750yX.A0C(strBGD);
                            if (strBGD.length() == 0) {
                                strBGD = mobileConfigUnsafeContext.BGD(36884002324153848L);
                                C24750yX.A0F(strBGD);
                            }
                        }
                        C24750yX.A0C(strBGD);
                        C29Y c29y2 = C29X.A02;
                        C29X c29xA00 = C61682qx.A00(null, C0RG.A02, 1, AbstractC165627oS.A0H());
                        boolean z4 = c40956JZl.A05;
                        boolean z5 = c40956JZl.A04;
                        C43745KkT c43745KkTA004 = A00(c25859CHf, 36);
                        C43745KkT c43745KkTA005 = A00(c25859CHf, 37);
                        C43724Kk8 c43724Kk8 = C43724Kk8.A00;
                        C43725Kk9 c43725Kk9 = C43725Kk9.A00;
                        AbstractC22361AkM.A0z(3, num, c43724Kk8, c43725Kk9);
                        INW inw = new INW();
                        inw.A06 = z4;
                        inw.A05 = z5;
                        inw.A00 = num;
                        inw.A03 = c43745KkTA004;
                        inw.A02 = c43745KkTA005;
                        inw.A01 = c43724Kk8;
                        inw.A04 = c43725Kk9;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ioz = new IOZ(new C42023Ju0(inw, c29xA00, null, c41778JnO2, c40956JZl.A01, null, null, null, strA0t2, strBGD, null, 16538798, z3, z2, false, true, false), new KP2(c25859CHf, 5));
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return ikp;
                }
                ioz = null;
                C0WF c0wf = C28545DcZ.A00(c25859CHf).A0G;
                C25871CHr c25871CHr = new C25871CHr(c25859CHf);
                c25859CHf.A07();
                c25859CHf.A09();
                FbUserSession fbUserSessionA02 = C1BN.A02();
                C272118f.A01(67782);
                boolean z6 = C40501pk.A04(fbUserSessionA02) ? false : true;
                c25859CHf.A09();
                FbUserSession fbUserSessionA022 = C1BN.A02();
                C272118f.A01(67782);
                boolean z7 = C18N.A1X(C1CO.A0B(fbUserSessionA022, 0), 36323964351435793L) || C18N.A1X(C1CO.A03(), 72341950938357744L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA023 = C1BN.A02();
                C272118f.A01(67782);
                boolean z8 = C40501pk.A04(fbUserSessionA023) ? false : true;
                c25859CHf.A09();
                FbUserSession fbUserSessionA024 = C1BN.A02();
                C272118f.A01(67782);
                boolean z9 = C40501pk.A04(fbUserSessionA024) ? false : true;
                c25859CHf.A09();
                FbUserSession fbUserSessionA025 = C1BN.A02();
                C272118f.A01(67782);
                boolean z10 = C18N.A1X(C1CO.A0B(fbUserSessionA025, 0), 36323964353074210L) || C18N.A1X(C1CO.A03(), 72341950939340793L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA026 = C1BN.A02();
                C272118f.A01(67782);
                boolean z11 = C18N.A1X(C1CO.A0B(fbUserSessionA026, 0), 36323964353991727L) || C18N.A1X(C1CO.A03(), 72341950940389380L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA027 = C1BN.A02();
                C272118f.A01(67782);
                boolean z12 = C18N.A1X(C1CO.A0B(fbUserSessionA027, 0), 2342166973567554605L) || C18N.A1X(C1CO.A03(), 2378184960154017795L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA028 = C1BN.A02();
                C272118f.A01(67782);
                boolean z13 = C18N.A1X(C1CO.A0B(fbUserSessionA028, 0), 36323964352615453L) || C18N.A1X(C1CO.A03(), 72341950938685429L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA029 = C1BN.A02();
                C272118f.A01(67782);
                boolean z14 = C18N.A1X(C1CO.A0B(fbUserSessionA029, 0), 36323964353139747L) || C18N.A1X(C1CO.A03(), 72341950939471866L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA0210 = C1BN.A02();
                C272118f.A01(67782);
                boolean z15 = C18N.A1X(C1CO.A0B(fbUserSessionA0210, 0), 36323964353532968L) || C18N.A1X(C1CO.A03(), 72341950940127232L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA0211 = C1BN.A02();
                C272118f.A01(67782);
                boolean z16 = C18N.A1X(C1CO.A0B(fbUserSessionA0211, 0), 36323964353008673L) || C18N.A1X(C1CO.A03(), 72341950940585989L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA0212 = C1BN.A02();
                C272118f.A01(67782);
                boolean zA04 = C40501pk.A04(fbUserSessionA0212);
                c25859CHf.A09();
                FbUserSession fbUserSessionA0213 = C1BN.A02();
                C272118f.A01(67782);
                boolean z17 = C18N.A1X(C1CO.A0B(fbUserSessionA0213, 0), 36323964354188337L) || C18N.A1X(C1CO.A03(), 72341950941175821L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA0214 = C1BN.A02();
                C272118f.A01(67782);
                boolean zA1X = C18N.A1X(C1CO.A0B(fbUserSessionA0214, 0), 36323964354384946L);
                String str = C28545DcZ.A00(c25859CHf).A0B;
                c25859CHf.A09();
                C272118f.A01(67762);
                boolean zA1X2 = C18N.A1X(C1CO.A08(), 36325665161239239L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA0215 = C1BN.A02();
                C272118f.A01(67782);
                boolean zA1X3 = C18N.A1X(C1CO.A0B(fbUserSessionA0215, 0), 36323964355499065L);
                c25859CHf.A09();
                FbUserSession fbUserSessionA0216 = C1BN.A02();
                C272118f.A01(67782);
                boolean zA1X4 = C18N.A1X(C1CO.A0B(fbUserSessionA0216, 0), 36326528446913678L);
                C40970JZz c40970JZz = new C40970JZz();
                c40970JZz.A03 = z6;
                c40970JZz.A04 = z7;
                c40970JZz.A05 = z8;
                c40970JZz.A0A = z9;
                c40970JZz.A0C = z10;
                c40970JZz.A0B = z11;
                c40970JZz.A0H = z12;
                c40970JZz.A0I = z13;
                c40970JZz.A0D = z14;
                c40970JZz.A0F = z15;
                c40970JZz.A00 = 350L;
                c40970JZz.A08 = z16;
                c40970JZz.A0E = zA04;
                c40970JZz.A02 = z17;
                c40970JZz.A09 = zA1X;
                c40970JZz.A01 = str;
                c40970JZz.A0G = zA1X2;
                c40970JZz.A06 = zA1X3;
                c40970JZz.A07 = zA1X4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C2ON c2on = C28545DcZ.A00(c25859CHf).A01;
                C41803Jns c41803JnsA00 = JHN.A00(((C28545DcZ) c25859CHf.A07()).A01.A00, null);
                C29101DnA c29101DnAA1N = AbstractC36435HSq.A1N(c25859CHf, 2);
                C18O.A1N(c23154Ay6A0l2, 2, c0wf);
                C24750yX.A0G(c41803JnsA00, 10);
                ?? irk = new IRK();
                irk.A01 = anonymousClass4733;
                irk.A03 = c23154Ay6A0l2;
                irk.A09 = z;
                irk.A05 = ioz;
                irk.A08 = c0wf;
                irk.A02 = c25871CHr;
                irk.A06 = c40970JZz;
                irk.A00 = c2on;
                irk.A04 = c41803JnsA00;
                irk.A07 = c29101DnAA1N;
                ikp = irk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikp;
            case 44:
                function1A01 = C28545DcZ.A01((AbstractC37438Hqe) this.A00);
                cqg = C39697ItP.A00;
                c27762D2x = new C27762D2x(CI0.A00, cqg);
                JV2.A01(function1A01, c27762D2x);
                return C0Es.A00;
            case 45:
                ((C28545DcZ) AbstractC36435HSq.A17(this.A00)).A00.A00();
                return C0Es.A00;
            case 46:
                C25859CHf c25859CHf2 = (C25859CHf) this.A00;
                C0K4 c0k4 = c25859CHf2.A0A;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = ((C23154Ay6) c0k4.getValue()).A04;
                if (metaAiRsysSdkRealTimeSession != null) {
                    metaAiRsysSdkRealTimeSession.A05(true);
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = ((C23154Ay6) c0k4.getValue()).A04;
                if (metaAiRsysSdkRealTimeSession2 != null) {
                    metaAiRsysSdkRealTimeSession2.A04(true);
                }
                c25859CHf2.A07.A00((short) 2);
                return C0Es.A00;
            case 47:
                C25859CHf c25859CHf3 = (C25859CHf) this.A00;
                JV2.A01(C28545DcZ.A01(c25859CHf3), new C27762D2x(CI3.A00, CIG.A00));
                C0K4 c0k42 = c25859CHf3.A0A;
                ((C23154Ay6) c0k42.getValue()).A08(CK0.A04);
                ((C23154Ay6) c0k42.getValue()).A06();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function1A01 = C28545DcZ.A01((AbstractC37438Hqe) this.A00);
                cqg = C39699ItR.A00;
                c27762D2x = new C27762D2x(CI0.A00, cqg);
                JV2.A01(function1A01, c27762D2x);
                return C0Es.A00;
            case 49:
                function1A01 = C28545DcZ.A01((AbstractC37438Hqe) this.A00);
                cqg = C39698ItQ.A00;
                c27762D2x = new C27762D2x(CI0.A00, cqg);
                JV2.A01(function1A01, c27762D2x);
                return C0Es.A00;
        }
    }
}
