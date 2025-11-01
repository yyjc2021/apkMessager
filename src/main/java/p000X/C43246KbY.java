package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.orca.R;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceUpdateMicIconEvent;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.KbY */
/* loaded from: classes8.dex */
public final class C43246KbY implements InterfaceC09210Jk, InterfaceC17470kT {

    /* renamed from: $t */
    public final int f2478$t;
    public final Object A00;

    @NeverInline
    public C43246KbY(Object obj, int i) {
        this.f2478$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:593:0x044d A[PHI: r1
      0x044d: PHI (r1v125 X.Hqt) = (r1v117 X.Hqt), (r1v131 X.Hqt) binds: [B:592:0x044b, B:545:0x0293] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:597:0x045f A[PHI: r1
      0x045f: PHI (r1v128 X.Hqt) = (r1v117 X.Hqt), (r1v131 X.Hqt) binds: [B:592:0x044b, B:545:0x0293] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:702:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:790:? A[LOOP:0: B:594:0x0451->B:790:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.Iyx] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.Iyt] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.Iyu] */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws JSONException {
        boolean z;
        C22606AoP c22606AoP;
        C22606AoP c22606AoP2;
        AiVoiceSessionStatusUpdateEvent aiVoiceSessionStatusUpdateEvent;
        boolean z2;
        boolean z3;
        List listA07;
        EnumC40032Iyw enumC40032Iyw;
        Function1 function1A01;
        EnumC40032Iyw enumC40032Iyw2;
        int i;
        View view;
        boolean z4;
        C0A7 c0a7A0H;
        int i2;
        Class cls;
        AbstractC37452Hqt abstractC37452HqtA1B;
        C0WC c0wc;
        boolean z5;
        boolean z6;
        String str;
        LifecycleCoroutineScope lifecycleScope;
        int i3;
        switch (this.f2478$t) {
            case 0:
                BQS bqs = (BQS) obj;
                C23156Ay8 c23156Ay8 = (C23156Ay8) this.A00;
                C22606AoP c22606AoP3 = ((BQS) c23156Ay8.A0E.getValue()).A04;
                C22606AoP c22606AoP4 = bqs.A04;
                boolean z7 = c22606AoP3.A0Q;
                boolean z8 = c22606AoP4.A0Q;
                if (z7 != z8) {
                    ((C27512CwT) C273418w.A0D(c23156Ay8.A02)).A00(!z8);
                }
                if (!((BQS) c23156Ay8.A0E.getValue()).A06 || !D1J.A01(bqs.A04.A08) || bqs.A06) {
                    boolean z9 = c22606AoP3.A0U;
                    z = c22606AoP4.A0U;
                    if (z9 != z) {
                        boolean z10 = !z;
                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c23156Ay8.A0B.A04;
                        if (metaAiRsysSdkRealTimeSession != null) {
                            metaAiRsysSdkRealTimeSession.A05(z10);
                        }
                    }
                    c22606AoP = ((BQS) c23156Ay8.A0E.getValue()).A04;
                    c22606AoP2 = bqs.A04;
                    if ((c22606AoP.A08 instanceof C25865CHl) || !bqs.A06) {
                        if (((BQS) c23156Ay8.A0E.getValue()).A06 || !D1J.A01(bqs.A04.A08) || bqs.A06) {
                            z2 = !AbstractC26254CaP.A00(c22606AoP) || AbstractC26254CaP.A00(c22606AoP2);
                            c23156Ay8.A0E.D60(bqs);
                            return C0Es.A00;
                        }
                        aiVoiceSessionStatusUpdateEvent = new AiVoiceSessionStatusUpdateEvent(true, false);
                        C23156Ay8.A07(c23156Ay8, aiVoiceSessionStatusUpdateEvent);
                        c23156Ay8.A0E.D60(bqs);
                        return C0Es.A00;
                    }
                    aiVoiceSessionStatusUpdateEvent = new AiVoiceSessionStatusUpdateEvent(z2, z2);
                    C23156Ay8.A07(c23156Ay8, aiVoiceSessionStatusUpdateEvent);
                    c23156Ay8.A0E.D60(bqs);
                    return C0Es.A00;
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = c23156Ay8.A0B.A04;
                if (metaAiRsysSdkRealTimeSession2 != null) {
                    metaAiRsysSdkRealTimeSession2.A05(true);
                }
                z = false;
                AiVoiceUpdateMicIconEvent aiVoiceUpdateMicIconEvent = new AiVoiceUpdateMicIconEvent();
                aiVoiceUpdateMicIconEvent.A00 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C23156Ay8.A07(c23156Ay8, aiVoiceUpdateMicIconEvent);
                c22606AoP = ((BQS) c23156Ay8.A0E.getValue()).A04;
                c22606AoP2 = bqs.A04;
                if (c22606AoP.A08 instanceof C25865CHl) {
                    if (((BQS) c23156Ay8.A0E.getValue()).A06) {
                    }
                    if (AbstractC26254CaP.A00(c22606AoP)) {
                        aiVoiceSessionStatusUpdateEvent = new AiVoiceSessionStatusUpdateEvent(z2, z2);
                        C23156Ay8.A07(c23156Ay8, aiVoiceSessionStatusUpdateEvent);
                    }
                    c23156Ay8.A0E.D60(bqs);
                }
                return C0Es.A00;
            case 1:
                ((AnonymousClass794) this.A00).A09(Integer.valueOf(AnonymousClass001.A01(obj)));
                return C0Es.A00;
            case 2:
            case 3:
            case 4:
            default:
                Object objCuo = ((InterfaceC89424Fb) this.A00).Cuo(obj, interfaceC09350Kg);
                if (objCuo == C0AY.A02) {
                    return objCuo;
                }
                return C0Es.A00;
            case 5:
                C40963JZs c40963JZs = (C40963JZs) obj;
                C39626IsG c39626IsG = (C39626IsG) this.A00;
                String strA0v = AbstractC22353AkE.A0v(c39626IsG.requireContext(), C18P.A1Z(c39626IsG.A01) ? 2132026480 : 2132026492);
                JZ2 jz2 = c40963JZs.A00;
                C42023Ju0 c42023Ju0A1E = AbstractC36435HSq.A1E(c39626IsG.A00);
                if (!c40963JZs.A08) {
                    Integer num = C0RG.A01;
                    String str2 = c40963JZs.A04;
                    if (str2 == null) {
                        str2 = strA0v;
                    }
                    if (jz2 == null || jz2.A02) {
                        z3 = false;
                        listA07 = C24750yX.A07(new C41775JnL(null, z3 ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1G, z3 ? EnumC40033Iyx.A2G : EnumC40033Iyx.A1G, EnumC40028Iys.A0P, str2, num, str2, C36628Had.A00(c39626IsG, 23), z3));
                    } else {
                        List list = jz2.A01;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (((C41906JrU) it.next()).A02 == num) {
                                    z3 = true;
                                    listA07 = C24750yX.A07(new C41775JnL(null, z3 ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1G, z3 ? EnumC40033Iyx.A2G : EnumC40033Iyx.A1G, EnumC40028Iys.A0P, str2, num, str2, C36628Had.A00(c39626IsG, 23), z3));
                                }
                            }
                            z3 = false;
                            listA07 = C24750yX.A07(new C41775JnL(null, z3 ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1G, z3 ? EnumC40033Iyx.A2G : EnumC40033Iyx.A1G, EnumC40028Iys.A0P, str2, num, str2, C36628Had.A00(c39626IsG, 23), z3));
                        }
                    }
                    return C0Es.A00;
                }
                listA07 = C17700kr.A00;
                boolean z11 = c40963JZs.A0A;
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1S;
                if (z11) {
                    enumC40032Iyw = EnumC40032Iyw.A0k;
                    function1A01 = C36646Hav.A00(c39626IsG, c40963JZs, 43);
                    enumC40032Iyw2 = null;
                    i = 2132026370;
                } else {
                    enumC40032Iyw = EnumC40032Iyw.A0r;
                    function1A01 = C43991Kom.A01(c39626IsG, 31);
                    enumC40032Iyw2 = null;
                    i = 2132026375;
                }
                C42023Ju0 c42023Ju0A00 = C42023Ju0.A00(null, null, c42023Ju0A1E, new C41778JnO(enumC40032Iyw, enumC40032Iyw2, enumC40033Iyx, enumC40032Iyw2, enumC40032Iyw2, enumC40032Iyw2, EnumC40028Iys.A02, enumC40032Iyw2, C0RG.A00, function1A01, i), null, enumC40032Iyw2, listA07, 16777023, 0L, false, false, false, false);
                C24750yX.A0G(c42023Ju0A00, 0);
                ((AbstractC39424Ioo) ((AbstractC37436Hqc) c39626IsG).A02.getValue()).A0G(c42023Ju0A00);
                return C0Es.A00;
            case 6:
                AbstractC40105J0u abstractC40105J0u = (AbstractC40105J0u) obj;
                C39626IsG c39626IsG2 = (C39626IsG) this.A00;
                if (abstractC40105J0u instanceof C39473Ipc) {
                    String str3 = ((C39473Ipc) abstractC40105J0u).A00;
                    C39570IrK c39570IrKA01 = AbstractC41823JoG.A01(c39626IsG2);
                    C21479AOh c21479AOh = new C21479AOh(str3, c39626IsG2, 2);
                    InterfaceC44183KsR interfaceC44183KsR = ((AbstractC39634IsO) c39570IrKA01).A00;
                    if (interfaceC44183KsR != null) {
                        KO1.A00(c39570IrKA01.requireContext(), EnumC56830SXs.A04, c21479AOh, interfaceC44183KsR, c39570IrKA01.A0A);
                    }
                } else {
                    if (abstractC40105J0u instanceof C39472Ipb) {
                        C39570IrK c39570IrKA012 = AbstractC41823JoG.A01(c39626IsG2);
                        C40966JZv c40966JZv = ((C39472Ipb) abstractC40105J0u).A00;
                        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(c39626IsG2, 5);
                        C24750yX.A0G(c40966JZv, 0);
                        boolean z12 = c40966JZv.A0E;
                        EnumC40013Iyc enumC40013Iyc = c40966JZv.A02;
                        EnumC40013Iyc enumC40013Iyc2 = EnumC40013Iyc.A04;
                        Integer num2 = z12 ? enumC40013Iyc == enumC40013Iyc2 ? C0RG.A0N : C0RG.A0C : enumC40013Iyc == enumC40013Iyc2 ? C0RG.A01 : C0RG.A00;
                        String str4 = c40966JZv.A0B;
                        String str5 = c40966JZv.A03;
                        String str6 = c40966JZv.A05;
                        C03R c03r = c40966JZv.A0D;
                        EditCanvasMediaParams editCanvasMediaParams = new EditCanvasMediaParams(null, null, num2, (Integer) c03r.first, (Integer) c03r.second, str4, str5, str6, c40966JZv.A09, c40966JZv.A08, C17700kr.A00);
                        C0K4 c0k4 = c39570IrKA012.A0A;
                        ImagineSource imagineSource = AbstractC36435HSq.A19(c0k4).A02;
                        String str7 = AbstractC36435HSq.A19(c0k4).A0E;
                        EnumC77263iL enumC77263iL = AbstractC36435HSq.A19(c0k4).A00;
                        String str8 = AbstractC36435HSq.A19(c0k4).A0F;
                        boolean z13 = AbstractC36435HSq.A19(c0k4).A0P;
                        boolean z14 = AbstractC36435HSq.A19(c0k4).A0J;
                        boolean z15 = AbstractC36435HSq.A19(c0k4).A0R;
                        boolean z16 = AbstractC36435HSq.A19(c0k4).A0Q;
                        boolean z17 = AbstractC36435HSq.A19(c0k4).A0O;
                        String strA0e = C18O.A0e();
                        ImagineEditCanvasParams imagineEditCanvasParams = new ImagineEditCanvasParams(enumC77263iL, EnumC39955Ixc.A02, editCanvasMediaParams, imagineSource, new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iL, strA0e, str7, null, null, null, null, null, null, null), null, strA0e, str7, null, str8, null, null, z16, z15, true, z14, z13, true, false, z17);
                        KOL kol = new KOL(c43345KdpA1L, 4);
                        C43991Kom c43991KomA01 = C43991Kom.A01(kol, 33);
                        InterfaceC44183KsR interfaceC44183KsR2 = ((AbstractC39634IsO) c39570IrKA012).A00;
                        if (interfaceC44183KsR2 != null) {
                            Context contextRequireContext = c39570IrKA012.requireContext();
                            KO1 ko1 = (KO1) interfaceC44183KsR2;
                            if (imagineEditCanvasParams.A0G) {
                                KKK kkkA0D = c39570IrKA012.A0D();
                                if (kkkA0D != null) {
                                    kkkA0D.A03(imagineEditCanvasParams, new C36486HVd(9, c43991KomA01, imagineEditCanvasParams, c39570IrKA012));
                                }
                            } else {
                                AbstractC42014Jtp.A01(contextRequireContext, null, null, ko1.A00, imagineEditCanvasParams, ko1, kol, C43886Kmw.A00);
                            }
                        }
                        return C0Es.A00;
                    }
                    if (!(abstractC40105J0u instanceof C39474Ipd)) {
                        throw C18N.A16();
                    }
                }
                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) c39626IsG2.A02.getValue();
                C24750yX.A0G(abstractC40105J0u, 0);
                C0WC c0wc2 = canvasCreationViewModel.A0I;
                if (C24750yX.areEqual(c0wc2.getValue(), abstractC40105J0u)) {
                    while (!c0wc2.AH4(c0wc2.getValue(), C39474Ipd.A00)) {
                    }
                }
                return C0Es.A00;
            case 7:
                C39656Isk.A03((C39656Isk) this.A00, (AbstractC40110J0z) obj);
                return C0Es.A00;
            case 8:
                C39656Isk.A02((C39656Isk) this.A00, (AbstractC40253J6q) obj);
                return C0Es.A00;
            case 9:
                C39656Isk c39656Isk = (C39656Isk) this.A00;
                if (obj instanceof C41727JmY) {
                    C39656Isk.A00(EnumC39807IvE.A04, c39656Isk, C18N.A0t(((AbstractC41978Jt9) c39656Isk).A00, 2132026686));
                } else if (obj instanceof C41726JmX) {
                    C43900KnA c43900KnA = C43900KnA.A00;
                    c39656Isk.A0D(c43900KnA);
                    C39656Isk.A00(EnumC39807IvE.A03, c39656Isk, C18N.A0t(((AbstractC41978Jt9) c39656Isk).A00, 2132026603));
                    if (c39656Isk.A09.A00.A0S() instanceof C39517IqK) {
                        c39656Isk.A0D(c43900KnA);
                    }
                }
                C37455Hqz c37455Hqz = c39656Isk.A0A;
                if (c37455Hqz == null) {
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                c37455Hqz.A0T.D60(C41725JmW.A00);
                return C0Es.A00;
            case 10:
            case 11:
                C41741Jmm c41741Jmm = (C41741Jmm) obj;
                C39656Isk c39656Isk2 = (C39656Isk) this.A00;
                if (C41969Jsg.A03(c39656Isk2) && c41741Jmm != null && (view = C41969Jsg.A00(c39656Isk2).mView) != null) {
                    c39656Isk2.A04.A00(null, view, new HK8(c41741Jmm, c39656Isk2, c41741Jmm.A01 != null ? ((AbstractC41978Jt9) c39656Isk2).A00.getString(2132026495) : null, 31));
                }
                return C0Es.A00;
            case 12:
                C39631IsL.A02((C39631IsL) this.A00, (C41995JtQ) obj);
                return C0Es.A00;
            case 13:
                J11 j11 = (J11) obj;
                C39631IsL c39631IsL = (C39631IsL) this.A00;
                if (j11 instanceof C39530IqX) {
                    String str9 = ((C39530IqX) j11).A00;
                    C39571IrL c39571IrLA00 = AbstractC41825JoI.A00(c39631IsL);
                    C21479AOh c21479AOh2 = new C21479AOh(str9, c39631IsL, 5);
                    InterfaceC44183KsR interfaceC44183KsR3 = ((AbstractC39634IsO) c39571IrLA00).A00;
                    if (interfaceC44183KsR3 != null) {
                        Context contextRequireContext2 = c39571IrLA00.requireContext();
                        EnumC56830SXs enumC56830SXs = EnumC56830SXs.A04;
                        C0K4 c0k42 = c39571IrLA00.A0E;
                        AbstractC42014Jtp.A05(contextRequireContext2, ((KO1) interfaceC44183KsR3).A00, new ImagineMEmuParams(enumC56830SXs, null, null, C0RG.A00, null, AbstractC36439HSu.A0k(c0k42).A0A, AbstractC36439HSu.A0k(c0k42).A06, null, null, null, C17700kr.A00, null, false, false, false, false, true, true), c21479AOh2);
                    }
                } else if (!(j11 instanceof C39531IqY)) {
                    throw C18N.A16();
                }
                C37453Hqx c37453Hqx = (C37453Hqx) c39631IsL.A03.getValue();
                C24750yX.A0G(j11, 0);
                C0WC c0wc3 = c37453Hqx.A0I;
                if (C24750yX.areEqual(c0wc3.getValue(), j11)) {
                    while (!c0wc3.AH4(c0wc3.getValue(), C39531IqY.A00)) {
                    }
                }
                return C0Es.A00;
            case 14:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C39631IsL c39631IsL2 = (C39631IsL) this.A00;
                c39631IsL2.A00 = zA1U;
                C39631IsL.A02(c39631IsL2, (C41995JtQ) ((C37453Hqx) c39631IsL2.A03.getValue()).A0M.getValue());
                return C0Es.A00;
            case 15:
                C39643IsX c39643IsX = (C39643IsX) this.A00;
                if (obj instanceof KNT) {
                    c0a7A0H = AbstractC22360AkL.A0H(c39643IsX);
                    c0a7A0H.A0G(null, C39537Iqe.class, R.id._name_removed__res_0x7f0b0e4b);
                    c0a7A0H.A0G = true;
                } else {
                    if (!(obj instanceof KNV)) {
                        if (obj instanceof KNW) {
                            C0A7 c0a7A0H2 = AbstractC22360AkL.A0H(c39643IsX);
                            c0a7A0H2.A0G(null, C39541Iqi.class, R.id._name_removed__res_0x7f0b0e4b);
                            c0a7A0H2.A0G = true;
                            c0a7A0H2.A06();
                            C41916Jrg.A02(EnumC40075Izp.A0A, (C41916Jrg) c39643IsX.A07.getValue());
                        } else if (obj instanceof C42830KNb) {
                            c0a7A0H = AbstractC22360AkL.A0H(c39643IsX);
                            i2 = R.id._name_removed__res_0x7f0b0e4b;
                            cls = C39540Iqh.class;
                        } else if (obj instanceof C42829KNa) {
                            c0a7A0H = AbstractC22360AkL.A0H(c39643IsX);
                            i2 = R.id._name_removed__res_0x7f0b0e4b;
                            cls = C39539Iqg.class;
                        } else {
                            if (obj instanceof KNZ) {
                                AbstractC37452Hqt abstractC37452HqtA1B2 = AbstractC36435HSq.A1B(c39643IsX.A0B);
                                InterfaceC60216UDy interfaceC60216UDyA00 = abstractC37452HqtA1B2 instanceof C39563Ir4 ? ((C39563Ir4) abstractC37452HqtA1B2).A0E : ((C39562Ir3) abstractC37452HqtA1B2).A0E;
                                Function1 function1 = c39643IsX.A00;
                                z4 = true;
                                if (function1 != null) {
                                    if (interfaceC60216UDyA00 == null) {
                                        interfaceC60216UDyA00 = TSj.A00(C17700kr.A00);
                                        C24750yX.A0G(interfaceC60216UDyA00, 1);
                                    }
                                    C27624Cyp c27624Cyp = new C27624Cyp();
                                    c27624Cyp.A00 = interfaceC60216UDyA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    JV2.A01(function1, c27624Cyp);
                                }
                            } else if (obj instanceof KNX) {
                                Function1 function12 = c39643IsX.A00;
                                if (function12 != null) {
                                    function12.invoke(new C39594Irk(null));
                                }
                                z4 = true;
                            }
                            c39643IsX.A01 = z4;
                            C39643IsX.A02(c39643IsX);
                        }
                        return C0Es.A00;
                    }
                    c0a7A0H = AbstractC22360AkL.A0H(c39643IsX);
                    i2 = R.id._name_removed__res_0x7f0b0e4b;
                    cls = C39538Iqf.class;
                    c0a7A0H.A0G(null, cls, i2);
                    c0a7A0H.A0G = true;
                    Map map = C08O.A03;
                    c0a7A0H.A0X(AbstractC069208n.A01(cls));
                }
                c0a7A0H.A06();
                return C0Es.A00;
            case 16:
                C39643IsX c39643IsX2 = (C39643IsX) this.A00;
                if (obj instanceof C41729Jma) {
                    C39643IsX.A02(c39643IsX2);
                } else if (obj instanceof C41731Jmc) {
                    c39643IsX2.getChildFragmentManager().A0v();
                }
                abstractC37452HqtA1B = AbstractC36435HSq.A1B(c39643IsX2.A0B);
                c0wc = abstractC37452HqtA1B instanceof C39563Ir4 ? ((C39563Ir4) abstractC37452HqtA1B).A0J : ((C39562Ir3) abstractC37452HqtA1B).A0K;
                while (!c0wc.AH4(c0wc.getValue(), C41730Jmb.A00)) {
                }
                return C0Es.A00;
            case 17:
                ((AbstractC41978Jt9) this.A00).A0C((C42023Ju0) obj);
                return C0Es.A00;
            case 18:
                InterfaceC44177KsL interfaceC44177KsL = (InterfaceC44177KsL) obj;
                C39654Isi c39654Isi = (C39654Isi) this.A00;
                if (interfaceC44177KsL instanceof KNV) {
                    AbstractC41978Jt9.A06(null, c39654Isi, new C41781JnR(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), EnumC39955Ixc.A02, C0RG.A0N, C43746KkU.A00(c39654Isi, 6), 48, true, false, false), "MEmuLiveCapture", C43989Kok.A01(c39654Isi, 16));
                } else if (interfaceC44177KsL instanceof KNW) {
                    JGO jgo = new JGO();
                    AbstractC41978Jt9.A06(null, c39654Isi, new C41781JnR(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), c39654Isi.A00, C0RG.A0N, C43752Kka.A00(jgo, c39654Isi, 10), 48, false, false, false), "ExtendedCaptureScreen", C43987Koe.A00(jgo, c39654Isi, 16));
                    C41916Jrg.A02(EnumC40075Izp.A0A, (C41916Jrg) c39654Isi.A05.getValue());
                } else if (interfaceC44177KsL instanceof KNT) {
                    AbstractC41978Jt9.A06(null, c39654Isi, new C41781JnR(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), EnumC39955Ixc.A02, C0RG.A0N, C43746KkU.A00(c39654Isi, 5), 48, true, false, false), "MEmuConsentScreen", C43989Kok.A01(c39654Isi, 13));
                } else if (interfaceC44177KsL instanceof C42830KNb) {
                    InterfaceC44179KsN interfaceC44179KsN = ((C42830KNb) interfaceC44177KsL).A00;
                    if ((interfaceC44179KsN instanceof C42842KNn) || (interfaceC44179KsN instanceof C42843KNo)) {
                        c39654Isi.A07.invoke();
                    }
                    AbstractC41978Jt9.A06(null, c39654Isi, new C41781JnR(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), EnumC39955Ixc.A02, C0RG.A0N, C43746KkU.A00(c39654Isi, 7), 48, true, false, false), "UploadingImagesScreen", C43989Kok.A01(c39654Isi, 17));
                } else if (interfaceC44177KsL instanceof C42829KNa) {
                    AbstractC41978Jt9.A06(null, c39654Isi, new C41781JnR(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), EnumC39955Ixc.A02, C0RG.A0N, C43746KkU.A00(c39654Isi, 8), 48, true, false, false), "PreviewImagesScreen", C43989Kok.A01(c39654Isi, 18));
                } else if (interfaceC44177KsL instanceof KNZ) {
                    InterfaceC60216UDy interfaceC60216UDyA002 = ((C39562Ir3) c39654Isi.A06.getValue()).A0E;
                    Function1 function13 = c39654Isi.A08;
                    if (interfaceC60216UDyA002 == null) {
                        interfaceC60216UDyA002 = TSj.A00(C17700kr.A00);
                        C24750yX.A0G(interfaceC60216UDyA002, 1);
                    }
                    C27624Cyp c27624Cyp2 = new C27624Cyp();
                    c27624Cyp2.A00 = interfaceC60216UDyA002;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    JV2.A01(function13, c27624Cyp2);
                    c39654Isi.A0E = true;
                    c39654Isi.A0A();
                } else if (interfaceC44177KsL instanceof KNX) {
                    c39654Isi.A08.invoke(new C39594Irk(null));
                    c39654Isi.A0E = true;
                    if (c39654Isi.A03.A0C) {
                        KP3 kp3 = c39654Isi.A09().A03;
                        if (kp3 != null) {
                            kp3.A03(C43762Kkk.A01(kp3, 37));
                        }
                    } else {
                        c39654Isi.A0A();
                    }
                }
                return C0Es.A00;
            case 19:
                C39654Isi c39654Isi2 = (C39654Isi) this.A00;
                if (obj instanceof C41729Jma) {
                    if (c39654Isi2.A03.A0C) {
                        KP3 kp32 = c39654Isi2.A09().A03;
                        if (kp32 != null) {
                            kp32.A03(C43762Kkk.A01(kp32, 37));
                        }
                    } else {
                        c39654Isi2.A0A();
                    }
                } else if (obj instanceof C41731Jmc) {
                    c39654Isi2.A0D(null);
                }
                abstractC37452HqtA1B = AbstractC36435HSq.A1B(c39654Isi2.A06);
                if (abstractC37452HqtA1B instanceof C39563Ir4) {
                }
                while (!c0wc.AH4(c0wc.getValue(), C41730Jmb.A00)) {
                }
                return C0Es.A00;
            case 20:
                C39562Ir3 c39562Ir3 = (C39562Ir3) this.A00;
                boolean z18 = obj instanceof C42830KNb;
                if (z18 || (obj instanceof C42829KNa) || ((obj instanceof KNW) && !c39562Ir3.A0P)) {
                    C41916Jrg.A02(EnumC40075Izp.A0I, c39562Ir3.A04);
                }
                if (!z18) {
                    z5 = true;
                    if (!(obj instanceof C42829KNa)) {
                        if (obj instanceof KNW) {
                            C41907JrW c41907JrW = c39562Ir3.A06;
                            C41902JrN c41902JrN = c41907JrW.A00;
                            C17700kr c17700kr = C17700kr.A00;
                            C41749Jmu c41749Jmu = c41902JrN.A00;
                            C24750yX.A0G(c17700kr, 1);
                            C41902JrN c41902JrN2 = new C41902JrN();
                            c41902JrN2.A00 = c41749Jmu;
                            c41902JrN2.A01 = c17700kr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c39562Ir3.A06 = new C41907JrW(c41902JrN2, c41907JrW.A01, c17700kr);
                        } else {
                            if (obj instanceof KNV) {
                                C41916Jrg.A02(EnumC40075Izp.A0B, c39562Ir3.A04);
                            }
                            c39562Ir3.A06 = new C41907JrW(null, null, null, null, 7);
                            InterfaceC880948m interfaceC880948m = c39562Ir3.A0J;
                            if (interfaceC880948m != null) {
                                interfaceC880948m.ADv(null);
                            }
                            InterfaceC880948m interfaceC880948m2 = c39562Ir3.A0H;
                            if (interfaceC880948m2 != null) {
                                interfaceC880948m2.ADv(null);
                            }
                            InterfaceC880948m interfaceC880948m3 = c39562Ir3.A0G;
                            if (interfaceC880948m3 != null) {
                                interfaceC880948m3.ADv(null);
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C41916Jrg.A02(EnumC40075Izp.A0C, c39562Ir3.A04);
                z5 = false;
                if (!z5 && (c39562Ir3.A06.A02.isEmpty() || c39562Ir3.A06.A03)) {
                    InterfaceC880948m interfaceC880948m4 = c39562Ir3.A0J;
                    if (interfaceC880948m4 == null || !interfaceC880948m4.BV1()) {
                    }
                    return C0Es.A00;
                }
                InterfaceC880948m interfaceC880948m5 = c39562Ir3.A0J;
                if (interfaceC880948m5 != null) {
                    interfaceC880948m5.ADv(null);
                }
                if (c39562Ir3.A0P || c39562Ir3.A06.A00.A00 != null) {
                    C41907JrW c41907JrW2 = c39562Ir3.A06;
                    if (c41907JrW2.A04 && (c41907JrW2.A02.isEmpty() || c39562Ir3.A06.A03)) {
                        C39562Ir3.A02(c39562Ir3, true, true);
                    } else {
                        c39562Ir3.A0J = AbstractC22353AkE.A16(AbstractC42501to.A00, new C43331KdY(c39562Ir3, null, 49), ViewModelKt.getViewModelScope(c39562Ir3));
                    }
                } else {
                    C39562Ir3.A01(c39562Ir3, (short) 3);
                }
                return C0Es.A00;
            case 21:
                C39563Ir4 c39563Ir4 = (C39563Ir4) this.A00;
                boolean z19 = obj instanceof C42830KNb;
                if (z19 || (obj instanceof C42829KNa) || ((obj instanceof KNW) && !c39563Ir4.A0O)) {
                    C41916Jrg.A02(EnumC40075Izp.A0I, c39563Ir4.A04);
                }
                if (!z19) {
                    z6 = true;
                    if (!(obj instanceof C42829KNa)) {
                        if (obj instanceof KNW) {
                            C41907JrW c41907JrW3 = c39563Ir4.A06;
                            C41902JrN c41902JrN3 = c41907JrW3.A00;
                            C17700kr c17700kr2 = C17700kr.A00;
                            C41749Jmu c41749Jmu2 = c41902JrN3.A00;
                            C24750yX.A0G(c17700kr2, 1);
                            C41902JrN c41902JrN4 = new C41902JrN();
                            c41902JrN4.A00 = c41749Jmu2;
                            c41902JrN4.A01 = c17700kr2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c39563Ir4.A06 = new C41907JrW(c41902JrN4, c41907JrW3.A01, c17700kr2);
                        } else {
                            if (obj instanceof KNV) {
                                C41916Jrg.A02(EnumC40075Izp.A0B, c39563Ir4.A04);
                            }
                            c39563Ir4.A06 = new C41907JrW(null, null, null, null, 7);
                            InterfaceC880948m interfaceC880948m6 = c39563Ir4.A0I;
                            if (interfaceC880948m6 != null) {
                                interfaceC880948m6.ADv(null);
                            }
                            InterfaceC880948m interfaceC880948m7 = c39563Ir4.A0H;
                            if (interfaceC880948m7 != null) {
                                interfaceC880948m7.ADv(null);
                            }
                            InterfaceC880948m interfaceC880948m8 = c39563Ir4.A0G;
                            if (interfaceC880948m8 != null) {
                                interfaceC880948m8.ADv(null);
                            }
                            InterfaceC880948m interfaceC880948m9 = c39563Ir4.A0F;
                            if (interfaceC880948m9 != null) {
                                interfaceC880948m9.ADv(null);
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C41916Jrg.A02(EnumC40075Izp.A0C, c39563Ir4.A04);
                z6 = false;
                if (!z6 && (c39563Ir4.A06.A02.isEmpty() || c39563Ir4.A06.A03)) {
                    InterfaceC880948m interfaceC880948m10 = c39563Ir4.A0H;
                    if (interfaceC880948m10 == null || !interfaceC880948m10.BV1()) {
                    }
                    return C0Es.A00;
                }
                InterfaceC880948m interfaceC880948m11 = c39563Ir4.A0H;
                if (interfaceC880948m11 != null) {
                    interfaceC880948m11.ADv(null);
                }
                if (c39563Ir4.A0O || c39563Ir4.A06.A00.A00 != null) {
                    C41907JrW c41907JrW4 = c39563Ir4.A06;
                    if (c41907JrW4.A04 && (c41907JrW4.A02.isEmpty() || c39563Ir4.A06.A03)) {
                        C39563Ir4.A04(c39563Ir4, true);
                    } else {
                        c39563Ir4.A0H = AbstractC22353AkE.A16(AbstractC42501to.A00, new C36564HYr(c39563Ir4, null, 3), ViewModelKt.getViewModelScope(c39563Ir4));
                    }
                } else {
                    C39563Ir4.A03(c39563Ir4, (short) 3);
                }
                return C0Es.A00;
            case 22:
                C42023Ju0 c42023Ju0 = (C42023Ju0) obj;
                AbstractC37436Hqc abstractC37436Hqc = (AbstractC37436Hqc) this.A00;
                C24750yX.A0G(c42023Ju0, 0);
                ((AbstractC39424Ioo) abstractC37436Hqc.A02.getValue()).A0G(c42023Ju0);
                return C0Es.A00;
            case 23:
                InterfaceC44165Ks9 interfaceC44165Ks9 = (InterfaceC44165Ks9) obj;
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                List list2 = null;
                if (interfaceC44165Ks9 instanceof KLQ) {
                    lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC37438Hqe);
                    i3 = 30;
                } else {
                    if (!(interfaceC44165Ks9 instanceof C28549Dcd)) {
                        if (interfaceC44165Ks9 instanceof KLP) {
                            InterfaceC22272Ais.A00.A00(abstractC37438Hqe.requireContext(), abstractC37438Hqe.A09(), C0RG.A00, C0RG.A01, ((KLP) interfaceC44165Ks9).A00);
                        } else {
                            if (!(interfaceC44165Ks9 instanceof KLR)) {
                                throw C18N.A16();
                            }
                            Context contextRequireContext3 = abstractC37438Hqe.requireContext();
                            KLR klr = (KLR) interfaceC44165Ks9;
                            C40316J9l c40316J9l = klr.A01;
                            if (c40316J9l != null) {
                                str = c40316J9l.A00;
                                list2 = c40316J9l.A01;
                            } else {
                                str = null;
                            }
                            AbstractC41147Jcw.A01(abstractC37438Hqe.requireContext(), abstractC37438Hqe.requireActivity(), null, new KOL(abstractC37438Hqe, 7), new C39669Isx(abstractC37438Hqe.A09(), AbstractC41142Jcr.A00(contextRequireContext3, klr.A00, str, list2)), "META_AI_PSI_MESSAGES_IMPLEMENTATION", true);
                        }
                        return C0Es.A00;
                    }
                    lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC37438Hqe);
                    i3 = 32;
                }
                C36564HYr.A00(interfaceC44165Ks9, abstractC37438Hqe, lifecycleScope, i3);
                return C0Es.A00;
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC17470kT) && (obj instanceof InterfaceC09210Jk)) {
            return AbstractC22358AkJ.A1b(obj, getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        Class cls;
        String str;
        int i;
        int i2;
        String str2;
        int i3 = this.f2478$t;
        Object obj = this.A00;
        switch (i3) {
            case 0:
                cls = C23156Ay8.class;
                str = "updateUiState(Lcom/facebook/messaging/aibot/botpicker/ugcbot/immersive/activemode/viewmodel/AiBotImmersiveActiveViewModel$UiState;)V";
                i = 4;
                i2 = 2;
                str2 = "updateUiState";
                break;
            case 1:
                cls = CH0.class;
                str = "notifyPinnedMessageCountChanged(I)V";
                i = 4;
                i2 = 2;
                str2 = "notifyPinnedMessageCountChanged";
                break;
            case 2:
            case 3:
            case 4:
            default:
                return new C0L1(2, obj, C4KY.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            case 5:
                cls = C39626IsG.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/canvas/model/CanvasCreationUiState;)V";
                i = 4;
                i2 = 2;
                str2 = "handleUiUpdate";
                break;
            case 6:
                cls = C39626IsG.class;
                str = "handleNavigationUpdate(Lcom/meta/metaai/imagine/canvas/model/CanvasNavigationDestination;)V";
                i = 4;
                i2 = 2;
                str2 = "handleNavigationUpdate";
                break;
            case 7:
                cls = C39656Isk.class;
                str = "handleNavigation(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineTopLevelNavigationState;)V";
                i = 4;
                i2 = 2;
                str2 = "handleNavigation";
                break;
            case 8:
                cls = C39656Isk.class;
                str = "handleCreationHeader(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineScreenNavigationState;)V";
                i = 4;
                i2 = 2;
                str2 = "handleCreationHeader";
                break;
            case 9:
                cls = C39656Isk.class;
                str = "handleFeedbackUiEffect(Lcom/meta/metaai/imagine/creation/impl/viewmodel/FeedbackUiEffect;)V";
                i = 4;
                i2 = 2;
                str2 = "handleFeedbackUiEffect";
                break;
            case 10:
            case 11:
                cls = C39656Isk.class;
                str = "showUserMessage(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ErrorMessage;)V";
                i = 4;
                i2 = 2;
                str2 = "showUserMessage";
                break;
            case 12:
                cls = C39631IsL.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/edit/viewmodel/EditCanvasLandingPageUiState;)V";
                i = 4;
                i2 = 2;
                str2 = "handleUiUpdate";
                break;
            case 13:
                cls = C39631IsL.class;
                str = "handleNavigationUpdate(Lcom/meta/metaai/imagine/edit/viewmodel/EditCanvasNavigationDestination;)V";
                i = 4;
                i2 = 2;
                str2 = "handleNavigationUpdate";
                break;
            case 14:
                cls = C39631IsL.class;
                str = "handleKeyboardVisibilityUpdate(Z)V";
                i = 4;
                i2 = 2;
                str2 = "handleKeyboardVisibilityUpdate";
                break;
            case 15:
                cls = C39643IsX.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                str2 = "handleUiUpdate";
                break;
            case 16:
                cls = C39643IsX.class;
                str = "handleBottomSheetAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuBottomSheetAction;)V";
                i = 4;
                i2 = 2;
                str2 = "handleBottomSheetAction";
                break;
            case 17:
                cls = C39654Isi.class;
                str = "updateBottomSheetConfig(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiBottomSheetConfig;)V";
                i = 4;
                i2 = 2;
                str2 = "updateBottomSheetConfig";
                break;
            case 18:
                cls = C39654Isi.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                str2 = "handleUiUpdate";
                break;
            case 19:
                cls = C39654Isi.class;
                str = "handleBottomSheetAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuBottomSheetAction;)V";
                i = 4;
                i2 = 2;
                str2 = "handleBottomSheetAction";
                break;
            case 20:
                cls = C39562Ir3.class;
                str = "onScreenChanged(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                str2 = "onScreenChanged";
                break;
            case 21:
                cls = C39563Ir4.class;
                str = "onScreenChanged(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                str2 = "onScreenChanged";
                break;
            case 22:
                cls = C39632IsM.class;
                str = "updateHeaderConfig(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiBottomSheetConfig;)V";
                i = 4;
                i2 = 2;
                str2 = "updateHeaderConfig";
                break;
            case 23:
                cls = C25859CHf.class;
                str = "handleUiEffect(Lcom/meta/metaai/components/voice/uieffect/MetaAIVoiceUIEffect;)V";
                i = 4;
                i2 = 2;
                str2 = "handleUiEffect";
                break;
        }
        return new AnonymousClass110(i2, obj, cls, str2, str, i);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
