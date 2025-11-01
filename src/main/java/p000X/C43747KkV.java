package p000X;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.MEmuClientInteractionParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkV */
/* loaded from: classes8.dex */
public final class C43747KkV extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2563$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43747KkV(Object obj, int i) {
        super(0);
        this.f2563$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43747KkV(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C37476HrR c37476HrR;
        switch (this.f2563$t) {
            case 0:
                C39570IrK c39570IrK = (C39570IrK) this.A00;
                C39570IrK.A02(c39570IrK, C43991Kom.A01(c39570IrK, 36));
                return C0Es.A00;
            case 1:
            case 49:
                return AbstractC36435HSq.A17(this.A00);
            case 2:
            case 3:
            case 4:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    return AbstractC22353AkE.A0t(this.A00);
                }
                throw AbstractC36439HSu.A0m(threadCurrentThread);
            case 5:
                ImagineCreateParams imagineCreateParamsA1A = AbstractC36435HSq.A1A(((C39644IsY) this.A00).A0E);
                C24750yX.A0G(imagineCreateParamsA1A, 0);
                return imagineCreateParamsA1A.A0S ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
            case 6:
                C39644IsY c39644IsY = (C39644IsY) this.A00;
                Application applicationA0N = AbstractC36438HSt.A0N(c39644IsY);
                ImagineNetworkService imagineNetworkService = (ImagineNetworkService) c39644IsY.A09.getValue();
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(c39644IsY);
                C0K4 c0k4 = c39644IsY.A0E;
                ImageAspectRatio imageAspectRatio = AbstractC36435HSq.A1A(c0k4).A04;
                C42000JtW c42000JtW = (C42000JtW) c39644IsY.A0F.getValue();
                c0k4.getValue();
                return new JYL(applicationA0N, c42000JtW, imageAspectRatio, imagineNetworkService, lifecycleScope);
            case 7:
                return new C41854JqZ(AbstractC36435HSq.A1A(((C39644IsY) this.A00).A0E));
            case 8:
                C39644IsY c39644IsY2 = (C39644IsY) this.A00;
                Context contextRequireContext = c39644IsY2.requireContext();
                AnonymousClass473 anonymousClass473A09 = c39644IsY2.A09();
                C0K4 c0k42 = c39644IsY2.A0E;
                return new ImagineNetworkService(contextRequireContext, anonymousClass473A09, AbstractC36435HSq.A1A(c0k42).A06, AbstractC36435HSq.A1A(c0k42).A0L, AbstractC36435HSq.A1A(c0k42).A0M);
            case 9:
                C39644IsY c39644IsY3 = (C39644IsY) this.A00;
                LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(c39644IsY3.requireActivity());
                AnonymousClass473 anonymousClass473A092 = c39644IsY3.A09();
                Application applicationA0N2 = AbstractC36438HSt.A0N(c39644IsY3);
                ImagineNetworkService imagineNetworkService2 = (ImagineNetworkService) c39644IsY3.A09.getValue();
                C0K4 c0k43 = c39644IsY3.A0E;
                ImageAspectRatio imageAspectRatio2 = AbstractC36435HSq.A1A(c0k43).A04;
                C42000JtW c42000JtW2 = (C42000JtW) c39644IsY3.A0F.getValue();
                MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(AbstractC36438HSt.A0N(c39644IsY3), c39644IsY3.A09());
                boolean z = AbstractC36435HSq.A1A(c0k43).A0c;
                boolean z2 = AbstractC36435HSq.A1A(c0k43).A0d;
                PromptParams promptParams = AbstractC36435HSq.A1A(c0k43).A09;
                String str = promptParams != null ? promptParams.A01 : null;
                boolean z3 = AbstractC36435HSq.A1A(c0k43).A0X;
                boolean z4 = AbstractC36435HSq.A1A(c0k43).A0Y;
                boolean zA1W = C18O.A1W(AbstractC36435HSq.A1A(c0k43).A05, ImagineFeature.A07);
                boolean z5 = AbstractC36435HSq.A1A(c0k43).A0W;
                MEmuClientInteractionParams mEmuClientInteractionParams = AbstractC36435HSq.A1A(c0k43).A03;
                return new ImagineGenerationImageRepository(applicationA0N2, mEmuClientInteractionParams != null ? mEmuClientInteractionParams.A01 : null, anonymousClass473A092, c42000JtW2, AbstractC36435HSq.A1A(c0k43).A02, imageAspectRatio2, imagineNetworkService2, metaAIFeedbackNetworkService, str, lifecycleScope2, z, z2, z3, z4, zA1W, z5);
            case 10:
                C39644IsY c39644IsY4 = (C39644IsY) this.A00;
                AnonymousClass473 anonymousClass473A093 = c39644IsY4.A09();
                ImagineCreateParams imagineCreateParamsA1A2 = AbstractC36435HSq.A1A(c39644IsY4.A0E);
                return AbstractC41937Js4.A01(imagineCreateParamsA1A2, JHN.A00(anonymousClass473A093, imagineCreateParamsA1A2.A0A));
            case 11:
                C39644IsY c39644IsY5 = (C39644IsY) this.A00;
                C0K4 c0k44 = c39644IsY5.A0E;
                MEmuClientInteractionParams mEmuClientInteractionParams2 = AbstractC36435HSq.A1A(c0k44).A03;
                if (mEmuClientInteractionParams2 != null) {
                    AnonymousClass473 anonymousClass473A094 = c39644IsY5.A09();
                    EnumC56836SXz enumC56836SXzA00 = TIM.A00(AbstractC36435HSq.A1A(c0k44).A06);
                    EnumC40037IzD enumC40037IzD = mEmuClientInteractionParams2.A01;
                    if (enumC40037IzD != null) {
                        String str2 = AbstractC36435HSq.A1A(c0k44).A0M;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = AbstractC36435HSq.A1A(c0k44).A0H;
                        EnumC40058IzY enumC40058IzY = mEmuClientInteractionParams2.A02;
                        EnumC77263iL enumC77263iL = mEmuClientInteractionParams2.A00;
                        String str4 = mEmuClientInteractionParams2.A03;
                        C40267J7i c40267J7i = new C40267J7i();
                        c40267J7i.A05 = anonymousClass473A094;
                        c40267J7i.A04 = enumC56836SXzA00;
                        c40267J7i.A02 = enumC40037IzD;
                        c40267J7i.A07 = str2;
                        c40267J7i.A06 = str3;
                        c40267J7i.A03 = enumC40058IzY;
                        c40267J7i.A01 = enumC77263iL;
                        c40267J7i.A08 = str4;
                        InterfaceC12540aG interfaceC12540aG = JJP.A00;
                        C24750yX.A0C(interfaceC12540aG);
                        c40267J7i.A00 = interfaceC12540aG;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c40267J7i;
                    }
                }
                return null;
            case 12:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                return new MetaAINuxRepository(AbstractC36438HSt.A0N(abstractC37438Hqe), abstractC37438Hqe.A09());
            case 13:
                return AbstractC36435HSq.A17(this.A00);
            case 14:
                C0K4 c0k45 = ((C39644IsY) this.A00).A0E;
                return new C42000JtW(AbstractC36435HSq.A1A(c0k45).A06.value, AbstractC36435HSq.A1A(c0k45).A0L, AbstractC36435HSq.A1A(c0k45).A0M, AbstractC36435HSq.A1A(c0k45).A0H);
            case 25:
                C42814KMl c42814KMl = (C42814KMl) this.A00;
                ImagineCreateParams imagineCreateParams = c42814KMl.A03;
                Function1 function1 = c42814KMl.A06;
                Function1 function12 = c42814KMl.A05;
                Function1 function13 = c42814KMl.A04;
                C24750yX.A0G(imagineCreateParams, 0);
                C18Q.A0W(function1, function12, function13);
                C39644IsY c39644IsY6 = new C39644IsY();
                AbstractC22362AkN.A19(c39644IsY6, "fragment_props", imagineCreateParams);
                c39644IsY6.A03 = function1;
                c39644IsY6.A02 = function12;
                c39644IsY6.A01 = function13;
                c42814KMl.A02 = c39644IsY6;
                return c39644IsY6;
            case 26:
            case 30:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 44:
                return this.A00;
            case 27:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 45:
                return AbstractC22353AkE.A0t(this.A00);
            case 28:
            case 32:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 46:
                return AbstractC22360AkL.A0I(this.A00);
            case 29:
                Fragment fragment = (Fragment) this.A00;
                Application applicationA0N3 = AbstractC36438HSt.A0N(fragment);
                AnonymousClass473 anonymousClass473A095 = AbstractC40490JGj.A00(fragment).A09();
                ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) AbstractC40490JGj.A00(fragment).A0A.getValue();
                ImagineCreateParams imagineCreateParamsA1A3 = AbstractC36435HSq.A1A(AbstractC40490JGj.A00(fragment).A0E);
                C41805Jnw c41805Jnw = (C41805Jnw) AbstractC40490JGj.A00(fragment).A0B.getValue();
                C41854JqZ c41854JqZ = (C41854JqZ) AbstractC40490JGj.A00(fragment).A08.getValue();
                C42000JtW c42000JtW3 = (C42000JtW) AbstractC40490JGj.A00(fragment).A0F.getValue();
                C40267J7i c40267J7i2 = (C40267J7i) AbstractC40490JGj.A00(fragment).A0C.getValue();
                C43342Kdm c43342Kdm = new C43342Kdm(AbstractC40490JGj.A00(fragment), 2);
                C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment), 10);
                C43342Kdm c43342Kdm2 = new C43342Kdm(AbstractC40490JGj.A00(fragment), 3);
                C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment), 11);
                C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(AbstractC40490JGj.A00(fragment), 5);
                C18O.A1M(imagineGenerationImageRepository, 3, imagineCreateParamsA1A3);
                C24750yX.A0G(c41805Jnw, 5);
                AbstractC22360AkL.A1P(c41854JqZ, c42000JtW3);
                C37476HrR c37476HrR2 = new C37476HrR(applicationA0N3);
                c37476HrR2.A00 = applicationA0N3;
                c37476HrR2.A01 = anonymousClass473A095;
                c37476HrR2.A05 = imagineGenerationImageRepository;
                c37476HrR2.A06 = imagineCreateParamsA1A3;
                c37476HrR2.A02 = c41805Jnw;
                c37476HrR2.A03 = c41854JqZ;
                c37476HrR2.A04 = c42000JtW3;
                c37476HrR2.A07 = c40267J7i2;
                c37476HrR2.A09 = c43342Kdm;
                c37476HrR2.A0B = c43345KdpA1L;
                c37476HrR2.A0A = c43342Kdm2;
                c37476HrR2.A0C = c43345KdpA1L2;
                c37476HrR2.A08 = c43344KdoA1M;
                c37476HrR = c37476HrR2;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Fragment fragment2 = (Fragment) this.A00;
                Application applicationA0N4 = AbstractC36438HSt.A0N(fragment2);
                AnonymousClass473 anonymousClass473A096 = AbstractC40490JGj.A00(fragment2).A09();
                JYL jyl = (JYL) AbstractC40490JGj.A00(fragment2).A07.getValue();
                ImagineCreateParams imagineCreateParamsA1A4 = AbstractC36435HSq.A1A(AbstractC40490JGj.A00(fragment2).A0E);
                C41805Jnw c41805Jnw2 = (C41805Jnw) AbstractC40490JGj.A00(fragment2).A0B.getValue();
                C41854JqZ c41854JqZ2 = (C41854JqZ) AbstractC40490JGj.A00(fragment2).A08.getValue();
                C42000JtW c42000JtW4 = (C42000JtW) AbstractC40490JGj.A00(fragment2).A0F.getValue();
                C43346Kdu c43346Kdu = new C43346Kdu(AbstractC40490JGj.A00(fragment2), 4);
                C24750yX.A0G(jyl, 3);
                C24750yX.A0G(imagineCreateParamsA1A4, 4);
                AbstractC93764aE.A14(c41805Jnw2, c41854JqZ2, c42000JtW4);
                C37473HrO c37473HrO = new C37473HrO(applicationA0N4);
                c37473HrO.A00 = applicationA0N4;
                c37473HrO.A01 = anonymousClass473A096;
                c37473HrO.A05 = jyl;
                c37473HrO.A06 = imagineCreateParamsA1A4;
                c37473HrO.A02 = c41805Jnw2;
                c37473HrO.A03 = c41854JqZ2;
                c37473HrO.A04 = c42000JtW4;
                c37473HrO.A07 = c43346Kdu;
                c37476HrR = c37473HrO;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Fragment fragment3 = (Fragment) this.A00;
                Application applicationA0N5 = AbstractC36438HSt.A0N(fragment3);
                AnonymousClass473 anonymousClass473A097 = AbstractC40490JGj.A00(fragment3).A09();
                ImagineGenerationImageRepository imagineGenerationImageRepository2 = (ImagineGenerationImageRepository) AbstractC40490JGj.A00(fragment3).A0A.getValue();
                ImagineCreateParams imagineCreateParamsA1A5 = AbstractC36435HSq.A1A(AbstractC40490JGj.A00(fragment3).A0E);
                C41805Jnw c41805Jnw3 = (C41805Jnw) AbstractC40490JGj.A00(fragment3).A0B.getValue();
                C41854JqZ c41854JqZ3 = (C41854JqZ) AbstractC40490JGj.A00(fragment3).A08.getValue();
                C42000JtW c42000JtW5 = (C42000JtW) AbstractC40490JGj.A00(fragment3).A0F.getValue();
                C41688Jlp c41688Jlp = AbstractC40490JGj.A00(fragment3).A04;
                C43345Kdp c43345KdpA1L3 = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment3), 12);
                C43344Kdo c43344KdoA1M2 = AbstractC36435HSq.A1M(AbstractC40490JGj.A00(fragment3), 6);
                C43342Kdm c43342Kdm3 = new C43342Kdm(AbstractC40490JGj.A00(fragment3), 4);
                C43345Kdp c43345KdpA1L4 = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment3), 13);
                C43345Kdp c43345KdpA1L5 = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment3), 14);
                C24750yX.A0G(imagineGenerationImageRepository2, 3);
                C18O.A1N(imagineCreateParamsA1A5, 4, c41805Jnw3);
                AbstractC22361AkM.A0z(6, c41854JqZ3, c42000JtW5, c41688Jlp);
                C37477HrS c37477HrS = new C37477HrS(applicationA0N5);
                c37477HrS.A00 = applicationA0N5;
                c37477HrS.A01 = anonymousClass473A097;
                c37477HrS.A05 = imagineGenerationImageRepository2;
                c37477HrS.A07 = imagineCreateParamsA1A5;
                c37477HrS.A02 = c41805Jnw3;
                c37477HrS.A03 = c41854JqZ3;
                c37477HrS.A04 = c42000JtW5;
                c37477HrS.A06 = c41688Jlp;
                c37477HrS.A0C = c43345KdpA1L3;
                c37477HrS.A08 = c43344KdoA1M2;
                c37477HrS.A0A = c43342Kdm3;
                c37477HrS.A0B = c43345KdpA1L4;
                c37477HrS.A09 = c43345KdpA1L5;
                c37476HrR = c37477HrS;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Fragment fragment4 = (Fragment) this.A00;
                Application applicationA0N6 = AbstractC36438HSt.A0N(fragment4);
                AnonymousClass473 anonymousClass473A098 = AbstractC40490JGj.A00(fragment4).A09();
                ImagineGenerationImageRepository imagineGenerationImageRepository3 = (ImagineGenerationImageRepository) AbstractC40490JGj.A00(fragment4).A0A.getValue();
                MetaAINuxRepository metaAINuxRepository = (MetaAINuxRepository) AbstractC40490JGj.A00(fragment4).A0D.getValue();
                ImagineCreateParams imagineCreateParamsA1A6 = AbstractC36435HSq.A1A(AbstractC40490JGj.A00(fragment4).A0E);
                C41805Jnw c41805Jnw4 = (C41805Jnw) AbstractC40490JGj.A00(fragment4).A0B.getValue();
                C41854JqZ c41854JqZ4 = (C41854JqZ) AbstractC40490JGj.A00(fragment4).A08.getValue();
                C42000JtW c42000JtW6 = (C42000JtW) AbstractC40490JGj.A00(fragment4).A0F.getValue();
                C41688Jlp c41688Jlp2 = AbstractC40490JGj.A00(fragment4).A04;
                C43345Kdp c43345KdpA1L6 = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment4), 15);
                C43344Kdo c43344KdoA1M3 = AbstractC36435HSq.A1M(AbstractC40490JGj.A00(fragment4), 7);
                C43342Kdm c43342Kdm4 = new C43342Kdm(AbstractC40490JGj.A00(fragment4), 5);
                C43345Kdp c43345KdpA1L7 = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment4), 16);
                C43345Kdp c43345KdpA1L8 = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment4), 17);
                C43345Kdp c43345KdpA1L9 = AbstractC36435HSq.A1L(AbstractC40490JGj.A00(fragment4), 18);
                C43342Kdm c43342Kdm5 = new C43342Kdm(AbstractC40490JGj.A00(fragment4), 6);
                C43344Kdo c43344KdoA1M4 = AbstractC36435HSq.A1M(AbstractC40490JGj.A00(fragment4), 8);
                AbstractC22360AkL.A1O(imagineGenerationImageRepository3, metaAINuxRepository);
                C24750yX.A0G(imagineCreateParamsA1A6, 5);
                C24750yX.A0G(c41805Jnw4, 6);
                C24750yX.A0G(c41854JqZ4, 7);
                C18O.A1Q(c42000JtW6, 8, c41688Jlp2);
                C37479HrU c37479HrU = new C37479HrU(applicationA0N6);
                c37479HrU.A00 = applicationA0N6;
                c37479HrU.A01 = anonymousClass473A098;
                c37479HrU.A05 = imagineGenerationImageRepository3;
                c37479HrU.A08 = metaAINuxRepository;
                c37479HrU.A07 = imagineCreateParamsA1A6;
                c37479HrU.A02 = c41805Jnw4;
                c37479HrU.A03 = c41854JqZ4;
                c37479HrU.A04 = c42000JtW6;
                c37479HrU.A06 = c41688Jlp2;
                c37479HrU.A0G = c43345KdpA1L6;
                c37479HrU.A0A = c43344KdoA1M3;
                c37479HrU.A0C = c43342Kdm4;
                c37479HrU.A0D = c43345KdpA1L7;
                c37479HrU.A0B = c43345KdpA1L8;
                c37479HrU.A0F = c43345KdpA1L9;
                c37479HrU.A0E = c43342Kdm5;
                c37479HrU.A09 = c43344KdoA1M4;
                c37476HrR = c37479HrU;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC37436Hqc abstractC37436Hqc = (AbstractC37436Hqc) this.A00;
                return C42023Ju0.A00(null, null, AbstractC36437HSs.A0u(abstractC37436Hqc), null, null, C18N.A0t(abstractC37436Hqc.requireContext(), 2132026501), null, 16777214, 0L, false, false, false, false);
            case 47:
                Fragment fragment5 = (Fragment) this.A00;
                Application applicationA0N7 = AbstractC36438HSt.A0N(fragment5);
                AnonymousClass473 anonymousClass473A099 = AbstractC40491JGk.A00(fragment5).A09();
                ImagineCanvasParams imagineCanvasParamsA19 = AbstractC36435HSq.A19(AbstractC40491JGk.A00(fragment5).A08);
                C41789Jna c41789Jna = (C41789Jna) AbstractC40491JGk.A00(fragment5).A07.getValue();
                C42884KPg c42884KPg = (C42884KPg) AbstractC40491JGk.A00(fragment5).A06.getValue();
                C43346Kdu c43346Kdu2 = new C43346Kdu(fragment5, 5);
                C43345Kdp c43345KdpA1L10 = AbstractC36435HSq.A1L(AbstractC40491JGk.A00(fragment5), 21);
                AbstractC22360AkL.A1O(imagineCanvasParamsA19, c41789Jna);
                C24750yX.A0G(c42884KPg, 5);
                C37470HrL c37470HrL = new C37470HrL(applicationA0N7);
                c37470HrL.A00 = applicationA0N7;
                c37470HrL.A01 = anonymousClass473A099;
                c37470HrL.A03 = imagineCanvasParamsA19;
                c37470HrL.A02 = c41789Jna;
                c37470HrL.A04 = c42884KPg;
                c37470HrL.A06 = c43346Kdu2;
                c37470HrL.A05 = c43345KdpA1L10;
                c37476HrR = c37470HrL;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C39645IsZ c39645IsZ = (C39645IsZ) this.A00;
                AnonymousClass473 anonymousClass473A0910 = c39645IsZ.A09();
                ImagineCanvasParams imagineCanvasParamsA192 = AbstractC36435HSq.A19(c39645IsZ.A08);
                return AbstractC41937Js4.A00(imagineCanvasParamsA192, JHN.A00(anonymousClass473A0910, imagineCanvasParamsA192.A04));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37476HrR;
    }
}
