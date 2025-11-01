package p000X;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43758Kkg extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2574$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43758Kkg(Object obj, int i) {
        super(0);
        this.f2574$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43758Kkg(obj, i));
    }

    public static C43758Kkg A01(Object obj, int i) {
        return new C43758Kkg(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0290  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C41778JnO c41778JnO;
        MediaEditParams mediaEditParams;
        C37478HrT c37478HrT;
        String str;
        switch (this.f2574$t) {
            case 0:
                C37447Hqo c37447Hqo = (C37447Hqo) this.A00;
                SpotlightItem spotlightItem = c37447Hqo.A08;
                if (spotlightItem != null) {
                    c37447Hqo.A00(spotlightItem);
                    return C0Es.A00;
                }
                str = "spotlightItem";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                return AbstractC41825JoI.A00((Fragment) this.A00).A0E();
            case 2:
                C39631IsL c39631IsL = (C39631IsL) this.A00;
                boolean z = AbstractC41825JoI.A02(c39631IsL).A0J;
                return C42023Ju0.A00(null, c39631IsL.A03(), AbstractC36437HSs.A0u(c39631IsL), new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026375), EnumC40033Iyx.A1i, C18N.A0t(c39631IsL.requireContext(), z ? 2132026522 : 2132026523), AbstractC16250gj.A1F(C39631IsL.A01(c39631IsL, false)), 16771626, AbstractC22352AkD.A05(z ? 2 : 4), false, z, true, false);
            case 3:
            case 4:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            default:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    return AbstractC22353AkE.A0t(this.A00);
                }
                throw AbstractC36439HSu.A0m(threadCurrentThread);
            case 5:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return this.A00;
            case 6:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 7:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC22360AkL.A0I(this.A00);
            case 8:
                Fragment fragment = (Fragment) this.A00;
                Application application = (Application) AbstractC22361AkM.A04(fragment);
                AnonymousClass473 anonymousClass473A09 = AbstractC41825JoI.A00(fragment).A09();
                ImagineEditCanvasParams imagineEditCanvasParamsA02 = AbstractC41825JoI.A02(fragment);
                ImagineEditCanvasRepository imagineEditCanvasRepository = (ImagineEditCanvasRepository) AbstractC41825JoI.A00(fragment).A0F.getValue();
                C41857Jqc c41857Jqc = (C41857Jqc) AbstractC41825JoI.A00(fragment).A0D.getValue();
                C41689Jlq c41689Jlq = AbstractC41825JoI.A00(fragment).A09;
                InterfaceC17500kW interfaceC17500kW = ((C42884KPg) AbstractC41825JoI.A00(fragment).A0C.getValue()).A01;
                C43346Kdu c43346Kdu = new C43346Kdu(AbstractC41825JoI.A00(fragment), 9);
                C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(AbstractC41825JoI.A00(fragment), 30);
                C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(AbstractC41825JoI.A00(fragment), 31);
                C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(AbstractC41825JoI.A00(fragment), 13);
                C43346Kdu c43346Kdu2 = new C43346Kdu(AbstractC41825JoI.A00(fragment), 10);
                C43344Kdo c43344KdoA1M2 = AbstractC36435HSq.A1M(AbstractC41825JoI.A00(fragment), 14);
                C43344Kdo c43344KdoA1M3 = AbstractC36435HSq.A1M(fragment, 15);
                C43345Kdp c43345KdpA1L3 = AbstractC36435HSq.A1L(AbstractC41825JoI.A00(fragment), 32);
                C24750yX.A0G(application, 1);
                AbstractC22363AkO.A0u(3, imagineEditCanvasParamsA02, imagineEditCanvasRepository, c41857Jqc, c41689Jlq);
                C24750yX.A0G(interfaceC17500kW, 7);
                C37478HrT c37478HrT2 = new C37478HrT(application);
                c37478HrT2.A00 = application;
                c37478HrT2.A01 = anonymousClass473A09;
                c37478HrT2.A04 = imagineEditCanvasParamsA02;
                c37478HrT2.A03 = imagineEditCanvasRepository;
                c37478HrT2.A02 = c41857Jqc;
                c37478HrT2.A05 = c41689Jlq;
                c37478HrT2.A0E = interfaceC17500kW;
                c37478HrT2.A0D = c43346Kdu;
                c37478HrT2.A0B = c43345KdpA1L;
                c37478HrT2.A09 = c43345KdpA1L2;
                c37478HrT2.A07 = c43344KdoA1M;
                c37478HrT2.A0C = c43346Kdu2;
                c37478HrT2.A06 = c43344KdoA1M2;
                c37478HrT2.A08 = c43344KdoA1M3;
                c37478HrT2.A0A = c43345KdpA1L3;
                c37478HrT = c37478HrT2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37478HrT;
            case 9:
                return AbstractC36439HSu.A0k(((C39571IrL) this.A00).A0E).A01;
            case 10:
                C39571IrL c39571IrL = (C39571IrL) this.A00;
                AnonymousClass473 anonymousClass473A092 = c39571IrL.A09();
                C0K4 c0k4 = c39571IrL.A0E;
                ImagineEditCanvasParams imagineEditCanvasParamsA0k = AbstractC36439HSu.A0k(c0k4);
                EnumC40059IzZ enumC40059IzZA00 = AbstractC40495JGo.A00(AbstractC36439HSu.A0k(c0k4));
                C41803Jns c41803JnsA00 = JHN.A00(anonymousClass473A092, imagineEditCanvasParamsA0k.A04);
                C24750yX.A0J(enumC40059IzZA00, c41803JnsA00);
                C41857Jqc c41857Jqc2 = new C41857Jqc();
                c41857Jqc2.A02 = imagineEditCanvasParamsA0k;
                c41857Jqc2.A01 = enumC40059IzZA00;
                c41857Jqc2.A03 = c41803JnsA00;
                InterfaceC12540aG interfaceC12540aG = JJP.A00;
                C24750yX.A0C(interfaceC12540aG);
                c41857Jqc2.A00 = interfaceC12540aG;
                c41857Jqc2.A04 = C18N.A10();
                c37478HrT = c41857Jqc2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37478HrT;
            case 11:
                C39571IrL c39571IrL2 = (C39571IrL) this.A00;
                C39571IrL.A03(c39571IrL2, C43990Kol.A01(c39571IrL2, 28));
                return C0Es.A00;
            case 12:
                return AbstractC36435HSq.A17(this.A00);
            case 13:
                C0K4 c0k42 = ((C39571IrL) this.A00).A0E;
                return new C42000JtW(AbstractC36439HSu.A0k(c0k42).A03.value, AbstractC36439HSu.A0k(c0k42).A09, AbstractC36439HSu.A0k(c0k42).A0A, AbstractC36439HSu.A0k(c0k42).A06);
            case 14:
                C39571IrL c39571IrL3 = (C39571IrL) this.A00;
                AnonymousClass473 anonymousClass473A093 = c39571IrL3.A09();
                Context applicationContext = c39571IrL3.requireContext().getApplicationContext();
                String strA00 = AnonymousClass000.A00(2);
                C24750yX.A0K(applicationContext, strA00);
                Application application2 = (Application) applicationContext;
                Context contextRequireContext = c39571IrL3.requireContext();
                AnonymousClass473 anonymousClass473A094 = c39571IrL3.A09();
                C0K4 c0k43 = c39571IrL3.A0E;
                ImagineSource imagineSource = AbstractC36439HSu.A0k(c0k43).A03;
                String str2 = AbstractC36439HSu.A0k(c0k43).A09;
                String str3 = AbstractC36439HSu.A0k(c0k43).A0A;
                ImagineEditCanvasNetworkService imagineEditCanvasNetworkService = new ImagineEditCanvasNetworkService();
                imagineEditCanvasNetworkService.A01 = contextRequireContext;
                imagineEditCanvasNetworkService.A03 = anonymousClass473A094;
                imagineEditCanvasNetworkService.A04 = imagineSource;
                imagineEditCanvasNetworkService.A06 = str2;
                imagineEditCanvasNetworkService.A07 = str3;
                Integer num = C0RG.A00;
                imagineEditCanvasNetworkService.A02 = AbstractC99564kv.A00(contextRequireContext, anonymousClass473A094, num);
                ImagineSharedNetworkService imagineSharedNetworkService = new ImagineSharedNetworkService();
                imagineSharedNetworkService.A00 = contextRequireContext;
                imagineSharedNetworkService.A02 = anonymousClass473A094;
                imagineSharedNetworkService.A03 = imagineSource;
                imagineSharedNetworkService.A04 = str2;
                imagineSharedNetworkService.A01 = AbstractC99564kv.A00(contextRequireContext, anonymousClass473A094, num);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                imagineEditCanvasNetworkService.A05 = imagineSharedNetworkService;
                imagineEditCanvasNetworkService.A00 = C42031JuB.A00(anonymousClass473A094);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Context applicationContext2 = c39571IrL3.requireContext().getApplicationContext();
                C24750yX.A0K(applicationContext2, strA00);
                MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService((Application) applicationContext2, c39571IrL3.A09());
                boolean z2 = AbstractC36439HSu.A0k(c0k43).A0H;
                boolean z3 = AbstractC36439HSu.A0k(c0k43).A0I;
                C24750yX.A0G(application2, 2);
                ImagineEditCanvasRepository imagineEditCanvasRepository2 = new ImagineEditCanvasRepository();
                imagineEditCanvasRepository2.A01 = anonymousClass473A093;
                imagineEditCanvasRepository2.A00 = application2;
                imagineEditCanvasRepository2.A03 = imagineEditCanvasNetworkService;
                imagineEditCanvasRepository2.A04 = metaAIFeedbackNetworkService;
                imagineEditCanvasRepository2.A07 = z2;
                imagineEditCanvasRepository2.A08 = z3;
                C39487Ipq c39487Ipq = new C39487Ipq();
                imagineEditCanvasRepository2.A02 = c39487Ipq;
                C0VW c0vwA10 = AbstractC22352AkD.A10(new C41742Jmn(AnonymousClass001.A0t(), -1));
                imagineEditCanvasRepository2.A05 = c0vwA10;
                imagineEditCanvasRepository2.A06 = c0vwA10;
                application2.registerComponentCallbacks(c39487Ipq);
                if (imagineEditCanvasRepository2.A08) {
                    AnonymousClass473 anonymousClass473 = imagineEditCanvasRepository2.A01;
                    C24750yX.A0G(anonymousClass473, 0);
                    C41742Jmn c41742Jmn = ((JPB) AbstractC36439HSu.A0o(anonymousClass473, JPB.class, C43609KiF.A00)).A00;
                    if (c41742Jmn != null) {
                        imagineEditCanvasRepository2.A05.D60(c41742Jmn);
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return imagineEditCanvasRepository2;
            case 21:
                return C39647Isb.A02((C39647Isb) this.A00);
            case 22:
                ImagineEditParams imagineEditParamsA1C = AbstractC36435HSq.A1C(((C39647Isb) this.A00).A0C);
                C24750yX.A0G(imagineEditParamsA1C, 0);
                return imagineEditParamsA1C.A0F ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
            case 23:
                C39647Isb c39647Isb = (C39647Isb) this.A00;
                C42023Ju0 c42023Ju0A1E = AbstractC36435HSq.A1E(((AbstractC39424Ioo) c39647Isb).A02);
                C0K4 c0k44 = c39647Isb.A0C;
                if (AbstractC36435HSq.A1C(c0k44).A0H) {
                    EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0r;
                    c41778JnO = new C41778JnO(enumC40032Iyw, enumC40032Iyw, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43990Kol.A01(c39647Isb, 30), 2132026532);
                } else {
                    c41778JnO = null;
                }
                return C42023Ju0.A00(null, null, c42023Ju0A1E, c41778JnO, null, null, C24750yX.A07(C39647Isb.A02(c39647Isb)), 16776767, 0L, false, false, AbstractC36435HSq.A1C(c0k44).A0H, false);
            case 24:
                C39647Isb c39647Isb2 = (C39647Isb) this.A00;
                AnonymousClass473 anonymousClass473A095 = c39647Isb2.A09();
                C0K4 c0k45 = c39647Isb2.A0C;
                return AbstractC41937Js4.A02(JH5.A00(AbstractC36435HSq.A1C(c0k45)), anonymousClass473A095, AbstractC36435HSq.A1C(c0k45));
            case 25:
                C39647Isb c39647Isb3 = (C39647Isb) this.A00;
                C39647Isb.A03(c39647Isb3, C43990Kol.A01(c39647Isb3, 33));
                return C0Es.A00;
            case 26:
                return AbstractC36435HSq.A17(this.A00);
            case 27:
                C0K4 c0k46 = ((C39647Isb) this.A00).A0C;
                return new C42000JtW(AbstractC36435HSq.A1C(c0k46).A03.value, AbstractC36435HSq.A1C(c0k46).A0C, AbstractC36435HSq.A1C(c0k46).A0D, AbstractC36435HSq.A1C(c0k46).A0B);
            case 28:
                C39647Isb c39647Isb4 = (C39647Isb) this.A00;
                c39647Isb4.A09();
                C1BN.A0A();
                boolean z4 = false;
                boolean z5 = C18N.A1X(C1CO.A08(), 36324217755293078L) || ((mediaEditParams = AbstractC36435HSq.A1C(c39647Isb4.A0C).A04) != null && mediaEditParams.A0D);
                C0K4 c0k47 = c39647Isb4.A0C;
                MediaEditParams mediaEditParams2 = AbstractC36435HSq.A1C(c0k47).A04;
                Integer num2 = mediaEditParams2 != null ? mediaEditParams2.A02 : null;
                Integer num3 = C0RG.A01;
                boolean z6 = AbstractC36435HSq.A1C(c0k47).A0G;
                if (num2 == num3) {
                    if (z6) {
                        z6 = true;
                        if (!C42031JuB.A03(c39647Isb4.A09())) {
                            z6 = false;
                        }
                    }
                }
                if (z5 && z6) {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 29:
                C39647Isb c39647Isb5 = (C39647Isb) this.A00;
                AnonymousClass473 anonymousClass473A096 = c39647Isb5.A09();
                Application applicationA0N = AbstractC36438HSt.A0N(c39647Isb5);
                Context contextRequireContext2 = c39647Isb5.requireContext();
                AnonymousClass473 anonymousClass473A097 = c39647Isb5.A09();
                C0K4 c0k48 = c39647Isb5.A0C;
                return new ImagineEditRepository(applicationA0N, anonymousClass473A096, (C42000JtW) c39647Isb5.A0D.getValue(), AbstractC36435HSq.A1C(c0k48).A01, new ImagineNetworkService(contextRequireContext2, anonymousClass473A097, AbstractC36435HSq.A1C(c0k48).A03, AbstractC36435HSq.A1C(c0k48).A0C, AbstractC36435HSq.A1C(c0k48).A0D), new MetaAIFeedbackNetworkService(AbstractC36438HSt.A0N(c39647Isb5), c39647Isb5.A09()), A01(c39647Isb5, 28), LifecycleOwnerKt.getLifecycleScope(c39647Isb5.requireActivity()), AbstractC36435HSq.A1C(c0k48).A0J, AbstractC36435HSq.A1C(c0k48).A0K);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Fragment fragment2 = (Fragment) this.A00;
                Application applicationA0N2 = AbstractC36438HSt.A0N(fragment2);
                AnonymousClass473 anonymousClass473A098 = AbstractC40494JGn.A00(fragment2).A09();
                ImagineEditRepository imagineEditRepository = (ImagineEditRepository) AbstractC40494JGn.A00(fragment2).A0E.getValue();
                ImagineEditParams imagineEditParamsA1C2 = AbstractC36435HSq.A1C(AbstractC40494JGn.A00(fragment2).A0C);
                JT5 jt5 = (JT5) AbstractC40494JGn.A00(fragment2).A0B.getValue();
                C42000JtW c42000JtW = (C42000JtW) AbstractC40494JGn.A00(fragment2).A0D.getValue();
                C41689Jlq c41689Jlq2 = AbstractC40494JGn.A00(fragment2).A06;
                JTa jTa = AbstractC40494JGn.A00(fragment2).A02;
                if (jTa == null) {
                    str = "keyboardVisibilityChangeDetector";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                InterfaceC17500kW interfaceC17500kW2 = jTa.A03;
                C43345Kdp c43345KdpA1L4 = AbstractC36435HSq.A1L(AbstractC40494JGn.A00(fragment2), 33);
                C43344Kdo c43344KdoA1M4 = AbstractC36435HSq.A1M(AbstractC40494JGn.A00(fragment2), 16);
                C43346Kdu c43346Kdu3 = new C43346Kdu(AbstractC40494JGn.A00(fragment2), 13);
                AbstractC22363AkO.A0u(3, imagineEditRepository, imagineEditParamsA1C2, jt5, c42000JtW);
                AbstractC22360AkL.A1Q(c41689Jlq2, interfaceC17500kW2);
                C37475HrQ c37475HrQ = new C37475HrQ(applicationA0N2);
                c37475HrQ.A00 = applicationA0N2;
                c37475HrQ.A01 = anonymousClass473A098;
                c37475HrQ.A04 = imagineEditRepository;
                c37475HrQ.A05 = imagineEditParamsA1C2;
                c37475HrQ.A02 = jt5;
                c37475HrQ.A03 = c42000JtW;
                c37475HrQ.A06 = c41689Jlq2;
                c37475HrQ.A0A = interfaceC17500kW2;
                c37475HrQ.A08 = c43345KdpA1L4;
                c37475HrQ.A07 = c43344KdoA1M4;
                c37475HrQ.A09 = c43346Kdu3;
                c37478HrT = c37475HrQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37478HrT;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C38469IMo c38469IMo = (C38469IMo) this.A00;
                C41995JtQ c41995JtQ = c38469IMo.A02;
                if (c41995JtQ.A05 != null) {
                    return null;
                }
                List list = c41995JtQ.A08;
                if (list.isEmpty()) {
                    return null;
                }
                Function1 function1 = c38469IMo.A03;
                String str4 = ((C40331JAa) list.get(0)).A03;
                String str5 = ((C40331JAa) list.get(0)).A04;
                EnumC39904Iwn enumC39904Iwn = ((C40331JAa) list.get(0)).A02;
                C18Q.A0W(str4, str5, enumC39904Iwn);
                C28554Dci c28554Dci = new C28554Dci();
                c28554Dci.A02 = str4;
                c28554Dci.A03 = str5;
                c28554Dci.A01 = enumC39904Iwn;
                c28554Dci.A00 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c28554Dci);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((C38469IMo) this.A00).A03.invoke(KN1.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C38469IMo) this.A00).A03.invoke(KN9.A00);
                return C0Es.A00;
            case 44:
                ((INO) this.A00).A03.invoke(KN5.A00);
                return C0Es.A00;
            case 45:
                INO ino = (INO) this.A00;
                Function1 function12 = ino.A03;
                String string = ino.A00.A01().toString();
                C24750yX.A0G(string, 1);
                C42822KMt c42822KMt = new C42822KMt();
                c42822KMt.A00 = string;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(c42822KMt);
                return C0Es.A00;
            case 46:
                C479229a c479229a = (C479229a) this.A00;
                return AbstractC480029j.A08(c479229a, AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0c) ? 2132026525 : 2132026524);
            case 47:
                int iOrdinal = ((IL0) this.A00).A01.A04.A03.ordinal();
                boolean z7 = true;
                if (iOrdinal != 68 && iOrdinal != 56 && iOrdinal != 76) {
                    z7 = false;
                }
                return Boolean.valueOf(z7);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C479229a c479229a2 = (C479229a) this.A00;
                return Integer.valueOf(AbstractC36439HSu.A09(c479229a2) - AbstractC165637oT.A05(c479229a2, 24.0d));
            case 49:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A0B));
        }
    }
}
