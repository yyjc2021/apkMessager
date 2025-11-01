package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.facebook.dsp.core.ColorData;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KoZ */
/* loaded from: classes8.dex */
public final class C43982KoZ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2600$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43982KoZ(Object obj, int i) {
        super(1);
        this.f2600$t = i;
        this.A00 = obj;
    }

    public static C43982KoZ A00(Object obj, int i) {
        return new C43982KoZ(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        String str;
        Function0 function0;
        C39701ItT c39701ItT;
        int size;
        Function1 function1A01;
        boolean zA1U;
        C25859CHf c25859CHf;
        C39423Ion c39423Ion;
        SpannableStringBuilder spannableStringBuilder;
        Object objA0U;
        Object value;
        C41903JrO c41903JrO;
        Object c27762D2x = obj;
        switch (this.f2600$t) {
            case 0:
                Boolean bool = (Boolean) c27762D2x;
                C0WC c0wc = ((C38528IOv) this.A00).A01.A0B;
                do {
                    value = c0wc.getValue();
                    J1D j1d = ((C41903JrO) value).A00;
                    c41903JrO = new C41903JrO();
                    c41903JrO.A00 = j1d;
                    c41903JrO.A01 = bool;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!c0wc.AH4(value, c41903JrO));
                return C0Es.A00;
            case 1:
            case 3:
                spannableStringBuilder = (SpannableStringBuilder) c27762D2x;
                C24750yX.A0G(spannableStringBuilder, 0);
                objA0U = this.A00;
                spannableStringBuilder.append((CharSequence) ((C03R) objA0U).first);
                return C0Es.A00;
            case 2:
                spannableStringBuilder = (SpannableStringBuilder) c27762D2x;
                C24750yX.A0G(spannableStringBuilder, 0);
                objA0U = AbstractC12100Xa.A0U((List) this.A00);
                spannableStringBuilder.append((CharSequence) ((C03R) objA0U).first);
                return C0Es.A00;
            case 4:
                c39423Ion = (C39423Ion) this.A00;
                C39423Ion.A01(c39423Ion).A00(null);
                return C0Es.A00;
            case 5:
                boolean zA1U2 = AnonymousClass001.A1U(c27762D2x);
                c39423Ion = (C39423Ion) this.A00;
                String str2 = KL3.A00(c39423Ion).A02.A0B;
                C200109dD c200109dD = new C200109dD();
                c200109dD.A01 = zA1U2;
                c200109dD.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((KL3) c39423Ion.A07()).A01.invoke(new C25875CHv(c200109dD));
                C39423Ion.A01(c39423Ion).A00(null);
                return C0Es.A00;
            case 6:
                Integer num = (Integer) c27762D2x;
                C39423Ion c39423Ion2 = (C39423Ion) this.A00;
                TaskViewModel taskViewModelA0v = AbstractC36437HSs.A0v(c39423Ion2);
                C43745KkT c43745KkTA00 = C43745KkT.A00(c39423Ion2, 3);
                C43704Kjm c43704Kjm = C43704Kjm.A00;
                C24750yX.A0G(c43704Kjm, 2);
                C0WC c0wc2 = taskViewModelA0v.A06;
                while (!c0wc2.AH4(c0wc2.getValue(), HT5.A01(null, null, null, null, null, AbstractC36436HSr.A0l(c0wc2), null, num, 495))) {
                }
                TaskViewModel.A09(taskViewModelA0v, c43745KkTA00, c43704Kjm);
                return C0Es.A00;
            case 7:
                TaskViewModel taskViewModelA0v2 = AbstractC36437HSs.A0v((C39423Ion) this.A00);
                C43329KdW.A02(taskViewModelA0v2, taskViewModelA0v2.A00, 33);
                return C0Es.A00;
            case 8:
                C24750yX.A0G(c27762D2x, 0);
                TaskViewModel taskViewModel = (TaskViewModel) ((C39425Iop) this.A00).A01.getValue();
                C0WC c0wc3 = taskViewModel.A06;
                if (((HT5) c0wc3.getValue()).A05 instanceof C39685ItD) {
                    Iterator it = HT5.A04(c0wc3).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            InterfaceC44398Kw1 interfaceC44398Kw1 = (InterfaceC44398Kw1) next;
                            if ((interfaceC44398Kw1 instanceof KPK) && C24750yX.areEqual(((KPK) interfaceC44398Kw1).A01.A03, c27762D2x)) {
                                if (next != null) {
                                    C36564HYr.A00(next, taskViewModel, taskViewModel.A00, 27);
                                }
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 9:
                C39425Iop.A02((C39425Iop) this.A00, Integer.valueOf(AnonymousClass001.A01(c27762D2x)), true);
                return C0Es.A00;
            case 10:
                int iA01 = AnonymousClass001.A01(c27762D2x);
                C39425Iop c39425Iop = (C39425Iop) this.A00;
                C0WC c0wc4 = ((TaskViewModel) c39425Iop.A01.getValue()).A06;
                while (!c0wc4.AH4(c0wc4.getValue(), HT5.A01(null, null, null, null, null, AbstractC36436HSr.A0l(c0wc4), null, Integer.valueOf(iA01), 495))) {
                }
                Context contextRequireContext = c39425Iop.requireContext();
                AnonymousClass473 anonymousClass473A09 = c39425Iop.A09();
                C49952O5p c49952O5p = new C49952O5p(1.0f, false);
                ColorData colorDataA00 = AbstractC40517JHk.A00(c39425Iop.requireContext(), EnumC40033Iyx.A1i);
                EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
                LFq lFq = LG4.A0b;
                AbstractC47449MiJ.A00(contextRequireContext, AbstractC44828L7k.A01(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, null, LEA.A03, LG4.A0a, lFq, c49952O5p, enumC39955Ixc, null, null, false, true), new KL3(KL3.A00(c39425Iop), ((KL3) c39425Iop.A07()).A01), anonymousClass473A09, C43705Kjn.A00);
                return C0Es.A00;
            case 11:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 12:
                function0 = ((C38549IPq) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 13:
            case 14:
                C38582IQy c38582IQy = (C38582IQy) this.A00;
                long j = C38582IQy.A07;
                function0 = c38582IQy.A03;
                function0.invoke();
                return C0Es.A00;
            case 15:
            case 16:
                return C0Es.A00;
            case 17:
                IR7 ir7 = (IR7) this.A00;
                C29X c29x = IR7.A0F;
                function0 = ir7.A08;
                function0.invoke();
                return C0Es.A00;
            case 18:
                zA1U = AnonymousClass001.A1U(c27762D2x);
                c25859CHf = (C25859CHf) this.A00;
                C25859CHf.A04(c25859CHf, zA1U);
                return C0Es.A00;
            case 19:
                zA1U = AnonymousClass001.A1U(c27762D2x);
                c25859CHf = (C25859CHf) this.A00;
                c25859CHf.A03 = false;
                C25859CHf.A04(c25859CHf, zA1U);
                return C0Es.A00;
            case 20:
                C23154Ay6 c23154Ay6 = ((IRK) this.A00).A03;
                C43334Kdb.A03(c23154Ay6, AbstractC42631u1.A00, AbstractC36435HSq.A1O(c23154Ay6), 18);
                return C0Es.A00;
            case 21:
                C133776Qc c133776Qc = (C133776Qc) c27762D2x;
                C24750yX.A0G(c133776Qc, 0);
                if (c133776Qc.A00().getAction() == 0) {
                    ((IRK) this.A00).A07.invoke();
                }
                return false;
            case 22:
                ((IRK) this.A00).A03.A09(AbstractC22356AkH.A0v(c27762D2x));
                return C0Es.A00;
            case 23:
                String strA0v = AbstractC22356AkH.A0v(c27762D2x);
                D9q d9q = ((MessengerMetaAiRealTimeSessionController) ((IRK) this.A00).A03.A02).A09;
                if (d9q != null) {
                    D9q.A03(d9q, true);
                    D9q.A02(d9q, strA0v);
                }
                return C0Es.A00;
            case 24:
                ((IRK) this.A00).A03.A09("");
                return C0Es.A00;
            case 25:
                IRG irg = (IRG) this.A00;
                long j2 = IRG.A06;
                C25859CHf c25859CHf2 = ((C25871CHr) irg.A00).A00;
                c25859CHf2.A0A.getValue();
                C27479Cvo c27479Cvo = c25859CHf2.A07;
                QuickPerformanceLogger quickPerformanceLogger = c27479Cvo.A00;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerPoint(894512288, "keyboard_tap");
                }
                c27479Cvo.A00((short) 4);
                Function1 function1A012 = C28545DcZ.A01(c25859CHf2);
                C39695ItN c39695ItN = new C39695ItN();
                c39695ItN.A00 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                JV2.A01(function1A012, new C27762D2x(c39695ItN, CIG.A00));
                function1A01 = C28545DcZ.A01(c25859CHf2);
                c27762D2x = new C27762D2x(CI0.A00, CIA.A00);
                JV2.A01(function1A01, c27762D2x);
                return C0Es.A00;
            case 26:
                ((AbstractC40954JZj) this.A00).A01();
                return C0Es.A00;
            case 27:
                AbstractC22352AkD.A1V(this.A00, c27762D2x);
                return C0Es.A00;
            case 28:
                boolean zA1U3 = AnonymousClass001.A1U(c27762D2x);
                C23152Ay4 c23152Ay4 = (C23152Ay4) this.A00;
                if (zA1U3) {
                    c23152Ay4.A05 = true;
                    c23152Ay4.A03.A03(c23152Ay4.A01, true);
                    C23152Ay4.A02(c23152Ay4);
                } else {
                    c23152Ay4.A05 = false;
                    c23152Ay4.A03.A03(c23152Ay4.A01, false);
                    C23152Ay4.A00(c23152Ay4);
                }
                return C0Es.A00;
            case 29:
                C40333JAc c40333JAc = (C40333JAc) c27762D2x;
                C24750yX.A0G(c40333JAc, 0);
                return new Object[]{c40333JAc.A05, c40333JAc.A04, ((C45441zC) ((List) this.A00).get(c40333JAc.A00)).A00};
            case 30:
                C40333JAc c40333JAc2 = (C40333JAc) c27762D2x;
                C24750yX.A0G(c40333JAc2, 0);
                ((C120855mo) this.A00).A02(C0RG.A0Y, c40333JAc2.A00, 0);
                return C0Es.A00;
            case 31:
                C41803Jns.A00(null, EnumC77263iL.A01, null, (C41803Jns) this.A00, null, null, 1, 76, 7);
                return C0Es.A00;
            case 32:
                int iA012 = AnonymousClass001.A01(c27762D2x);
                C23146Axx c23146Axx = ((IOO) this.A00).A00;
                if (iA012 == 0) {
                    C23146Axx.A00(c23146Axx);
                    if (AnonymousClass001.A1U(c23146Axx.A0A.getValue())) {
                        C23146Axx.A01(c23146Axx);
                    }
                } else if (iA012 == 1 || iA012 == 2) {
                    C23146Axx.A00(c23146Axx);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C39652Isg.A03((C39652Isg) this.A00);
                return C0Es.A00;
            case 34:
                C24750yX.A0G(c27762D2x, 0);
                function1A01 = ((C42775KKw) AbstractC36435HSq.A17(this.A00)).A01;
                JV2.A01(function1A01, c27762D2x);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C39658Ism c39658Ism = (C39658Ism) this.A00;
                WriteWithAICreationViewModel writeWithAICreationViewModel = c39658Ism.A06;
                if (writeWithAICreationViewModel == null) {
                    str = "viewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C36488HVg c36488HVg = new C36488HVg(c39658Ism, 17);
                C29101DnA c29101DnAA1N = AbstractC36435HSq.A1N(c39658Ism, 46);
                C29101DnA c29101DnAA1N2 = AbstractC36435HSq.A1N(c39658Ism, 47);
                boolean zA01 = C42031JuB.A01();
                C38477IMw c38477IMw = new C38477IMw();
                c38477IMw.A00 = writeWithAICreationViewModel;
                c38477IMw.A03 = c36488HVg;
                c38477IMw.A02 = c29101DnAA1N;
                c38477IMw.A01 = c29101DnAA1N2;
                c38477IMw.A04 = zA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38477IMw;
            case 36:
                C39658Ism.A04((C39658Ism) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(c27762D2x, 0);
                function1A01 = ((C39658Ism) this.A00).A09;
                if (function1A01 != null) {
                    JV2.A01(function1A01, c27762D2x);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C39658Ism c39658Ism2 = (C39658Ism) this.A00;
                C37463HrA c37463HrA = c39658Ism2.A02;
                if (c37463HrA != null) {
                    c37463HrA.A08(C39658Ism.A00(c39658Ism2), C39658Ism.A01(c39658Ism2), null);
                    return C0Es.A00;
                }
                str = "feedbackViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C37463HrA c37463HrA2 = ((C39658Ism) this.A00).A02;
                if (c37463HrA2 != null) {
                    c37463HrA2.A03();
                    return C0Es.A00;
                }
                str = "feedbackViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Object obj2 = this.A00;
                C43982KoZ c43982KoZA00 = A00(obj2, 38);
                C43982KoZ c43982KoZA002 = A00(obj2, 39);
                C29Y c29y = C29X.A02;
                C18O.A1O(c43982KoZA002, 3, c29y);
                C38548IPp c38548IPp = new C38548IPp();
                c38548IPp.A01 = null;
                c38548IPp.A04 = c43982KoZA00;
                c38548IPp.A03 = c43982KoZA002;
                c38548IPp.A02 = null;
                c38548IPp.A00 = c29y;
                c38548IPp.A05 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38548IPp;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                List listA00 = AbstractC40522JHp.A00();
                C39658Ism c39658Ism3 = (C39658Ism) this.A00;
                C37463HrA c37463HrA3 = c39658Ism3.A02;
                if (c37463HrA3 != null) {
                    return new IQ9(C29X.A02, ((C40940JYu) c37463HrA3.A06.getValue()).A00, null, listA00, new HZH(c39658Ism3, 3), new HZH(c39658Ism3, 4), new C36488HVg(c39658Ism3, 18), false);
                }
                str = "feedbackViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24750yX.A0G(c27762D2x, 0);
                AbstractC22352AkD.A1V(this.A00, c27762D2x);
                return C0Es.A00;
            case 44:
                String strA0v2 = AbstractC22356AkH.A0v(c27762D2x);
                WriteWithAICreationViewModel writeWithAICreationViewModel2 = ((C38477IMw) this.A00).A00;
                String strA03 = WriteWithAICreationViewModel.A03(writeWithAICreationViewModel2);
                C41862Jqi c41862Jqi = writeWithAICreationViewModel2.A02;
                C0WF c0wf = writeWithAICreationViewModel2.A0D;
                C41862Jqi.A01(EnumC40063Izd.SUGGESTED_CONTENT, EnumC40065Izf.PILL_CLICK, c41862Jqi, ((C40959JZo) c0wf.getValue()).A04.BIU(), writeWithAICreationViewModel2.A07);
                WriteWithAICreationViewModel.A06(writeWithAICreationViewModel2, ((C40959JZo) c0wf.getValue()).A04, strA03, strA0v2);
                return C0Es.A00;
            case 45:
                int iA013 = AnonymousClass001.A01(c27762D2x);
                WriteWithAICreationViewModel writeWithAICreationViewModel3 = ((C38477IMw) this.A00).A00;
                AbstractC40255J6s abstractC40255J6s = AbstractC36435HSq.A1F(writeWithAICreationViewModel3.A0A).A01;
                if ((abstractC40255J6s instanceof C39701ItT) && (c39701ItT = (C39701ItT) abstractC40255J6s) != null) {
                    String str3 = c39701ItT.A01;
                    List list = c39701ItT.A04;
                    if (list != null && (size = list.size()) > 0 && size - 1 == iA013 && !writeWithAICreationViewModel3.A0F) {
                        writeWithAICreationViewModel3.A0F = true;
                        C41862Jqi c41862Jqi2 = writeWithAICreationViewModel3.A02;
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A03(), 72342835700966587L)) {
                            C40933JYn c40933JYn = c41862Jqi2.A03;
                            c40933JYn.A02(str3);
                            c40933JYn.A03(str3);
                        }
                    }
                }
                return C0Es.A00;
            case 46:
                int iA014 = AnonymousClass001.A01(c27762D2x);
                C41862Jqi c41862Jqi3 = ((C38477IMw) this.A00).A00.A02;
                Set set = c41862Jqi3.A06;
                Integer numValueOf = Integer.valueOf(iA014);
                if (!set.contains(numValueOf)) {
                    set.add(numValueOf);
                    C41862Jqi.A00(null, EnumC40065Izf.SUGGESTED_PROMPT, c41862Jqi3, null, "prompt_suggestion_pill_impression", null, null, c41862Jqi3.A05.A02.A03);
                }
                return C0Es.A00;
            case 47:
                KPZ kpz = (KPZ) c27762D2x;
                C24750yX.A0G(kpz, 0);
                WriteWithAICreationViewModel writeWithAICreationViewModel4 = ((C38477IMw) this.A00).A00;
                String strA032 = WriteWithAICreationViewModel.A03(writeWithAICreationViewModel4);
                C41862Jqi.A01(EnumC40063Izd.SUGGESTED, EnumC40065Izf.PILL_CLICK, writeWithAICreationViewModel4.A02, kpz.A03, writeWithAICreationViewModel4.A07);
                WriteWithAICreationViewModel.A06(writeWithAICreationViewModel4, kpz, strA032, null);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function0 = ((IQL) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 49:
                return C36894Hf4.A00(this.A00);
        }
    }
}
