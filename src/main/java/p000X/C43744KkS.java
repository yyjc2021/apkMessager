package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.orca.R;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.messaging.peoplesummary.model.PeopleSummaryParams;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptSheetAIViewModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import com.meta.metaai.shared.litho.p129ui.feedback.FeedbackFragmentArgs;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkS */
/* loaded from: classes8.dex */
public final class C43744KkS extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2560$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43744KkS(Object obj, int i) {
        super(0);
        this.f2560$t = i;
        this.A00 = obj;
    }

    public static C43744KkS A00(Object obj, int i) {
        return new C43744KkS(obj, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x01e9, code lost:
    
        if (r0 == null) goto L162;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        C42310K2p c42310K2p;
        C42023Ju0 c42023Ju0A1E;
        C141626jv c141626jvA02;
        EnumC40018Iyh enumC40018Iyh;
        String str2;
        C39650Ise c39650Ise;
        C37463HrA c37463HrAA0J;
        C39651Isf c39651Isf;
        Function1 function1;
        Object objA0k;
        Object value;
        C41755Jn0 c41755Jn0;
        C37462Hr8 c37462Hr8;
        switch (this.f2560$t) {
            case 0:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                PeopleSummaryParams peopleSummaryParams = (PeopleSummaryParams) ((KL0) abstractC37438Hqe.A07()).A00.A01;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC37438Hqe);
                Context contextA08 = AbstractC22353AkE.A08(abstractC37438Hqe.requireContext());
                AnonymousClass473 anonymousClass473 = ((KL0) abstractC37438Hqe.A07()).A00.A00;
                AbstractC22360AkL.A1N(peopleSummaryParams, anonymousClass473);
                C42310K2p c42310K2p2 = new C42310K2p();
                c42310K2p2.A03 = peopleSummaryParams;
                c42310K2p2.A01 = lifecycleScope;
                c42310K2p2.A00 = contextA08;
                c42310K2p2.A02 = anonymousClass473;
                c42310K2p = c42310K2p2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42310K2p;
            case 1:
                ((C39666Isu) AbstractC36435HSq.A17(((AbstractC37436Hqc) this.A00).A02.getValue())).A03.invoke();
                return C0Es.A00;
            case 2:
                Fragment fragment = ((Fragment) this.A00).mParentFragment;
                C24750yX.A0K(fragment, "null cannot be cast to non-null type com.meta.metaai.p13ntransparency.core.impl.fragment.PersonalizationTransparencyFragment");
                c37463HrAA0J = ((C39651Isf) fragment).A0J();
                c37463HrAA0J.A03();
                return C0Es.A00;
            case 3:
                return new JTZ(C39603Irt.A00, new MetaAILoggingParams(EnumC40066Izg.MISC, null, C18P.A0i(), null, null, null, null, null, null, null, null), C0RG.A0j, "", ((C39666Isu) AbstractC36435HSq.A17(this.A00)).A02);
            case 4:
                AbstractC37438Hqe abstractC37438Hqe2 = (AbstractC37438Hqe) this.A00;
                return new C41715JmL(AbstractC36438HSt.A0N(abstractC37438Hqe2), abstractC37438Hqe2.requireContext(), ((C39666Isu) abstractC37438Hqe2.A07()).A00);
            case 5:
                return new C42023Ju0(null, null, null, null, null, null, null, null, C18N.A0t(((Fragment) this.A00).requireContext(), 2132026667), null, null, 16776878, false, true, false, false, false);
            case 6:
                C39651Isf c39651Isf2 = (C39651Isf) this.A00;
                FeedbackFragmentArgs feedbackFragmentArgs = new FeedbackFragmentArgs(((C39666Isu) c39651Isf2.A07()).A00, null, C0RG.A00, 2132030397, AbstractC40522JHp.A00());
                c39651Isf2.A0G(C42023Ju0.A00(null, c39651Isf2.A0E(), c39651Isf2.A0J().A02(), null, null, null, null, 16773119, 0L, false, false, false, false));
                InterfaceC44164Ks8 interfaceC44164Ks8A08 = c39651Isf2.A08();
                if (interfaceC44164Ks8A08 != null) {
                    Bundle bundleA00 = AbstractC37438Hqe.A0A.A00(feedbackFragmentArgs, interfaceC44164Ks8A08, ((C39666Isu) c39651Isf2.A07()).A00);
                    C0A7 c0a7A0H = AbstractC22360AkL.A0H(c39651Isf2);
                    c0a7A0H.A0S(C0A7.A00(bundleA00, c0a7A0H, C39419Ioj.class), null, R.id._name_removed__res_0x7f0b0e4b);
                    AbstractC36438HSt.A1F(c0a7A0H, C39419Ioj.class, true);
                }
                return C0Es.A00;
            case 7:
                C39651Isf c39651Isf3 = (C39651Isf) this.A00;
                AbstractC36439HSu.A1G(c39651Isf3);
                c42023Ju0A1E = AbstractC36435HSq.A1E(c39651Isf3.A04);
                c39651Isf = c39651Isf3;
                c39651Isf.A0G(c42023Ju0A1E);
                return C0Es.A00;
            case 8:
            case 23:
                ((AbstractC39424Ioo) this.A00).A0I(null);
                return C0Es.A00;
            case 9:
                C2H4 c2h4 = (C2H4) this.A00;
                return AbstractC10760Rg.A0b(AbstractC480029j.A08(c2h4, 2132030396), AbstractC480029j.A08(c2h4, 2132030398), ' ');
            case 10:
                C38511IOe c38511IOe = (C38511IOe) this.A00;
                long j = C38511IOe.A02;
                return C41744Jmp.A00(AbstractC10760Rg.A0Z("personalization_transparency_signal_", c38511IOe.A00.A01));
            case 11:
                c141626jvA02 = AbstractC41826JoJ.A02(((DeterministicThreadAIAskMetaAiViewModel) JHI.A00((Fragment) this.A00).A00.getValue()).A02.A01, true);
                c141626jvA02.A04(EnumC40018Iyh.A09, "104");
                enumC40018Iyh = EnumC40018Iyh.A05;
                str2 = "prompt_sheet";
                c141626jvA02.A04(enumC40018Iyh, str2);
                c141626jvA02.A03();
                return C0Es.A00;
            case 12:
            case 24:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return this.A00;
            case 13:
            case 25:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 14:
            case 26:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 15:
                AbstractC37438Hqe abstractC37438Hqe3 = (AbstractC37438Hqe) this.A00;
                Context contextA082 = AbstractC22353AkE.A08(abstractC37438Hqe3.requireContext());
                AnonymousClass473 anonymousClass473A09 = abstractC37438Hqe3.A09();
                C39668Isw c39668Isw = ((C42771KKs) abstractC37438Hqe3.A07()).A00;
                C24750yX.A0G(c39668Isw, 3);
                C42303K2i c42303K2i = new C42303K2i();
                c42303K2i.A00 = contextA082;
                c42303K2i.A01 = anonymousClass473A09;
                c42303K2i.A02 = c39668Isw;
                c42310K2p = c42303K2i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42310K2p;
            case 16:
                Fragment fragmentA0c = AbstractC36437HSs.A0c((Fragment) this.A00);
                if (!(fragmentA0c instanceof C39650Ise) || (c39650Ise = (C39650Ise) fragmentA0c) == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be DeterministicThreadFragment");
                }
                c141626jvA02 = AbstractC41826JoJ.A02(((DeterministicThreadAIViewModel) c39650Ise.A03.getValue()).A02.A01, true);
                c141626jvA02.A04(EnumC40018Iyh.A09, "101");
                enumC40018Iyh = EnumC40018Iyh.A05;
                str2 = "bottom_sheet_opened";
                c141626jvA02.A04(enumC40018Iyh, str2);
                c141626jvA02.A03();
                return C0Es.A00;
            case 17:
                AbstractC37438Hqe abstractC37438Hqe4 = (AbstractC37438Hqe) this.A00;
                return new C41715JmL(AbstractC36438HSt.A0N(abstractC37438Hqe4), abstractC37438Hqe4.requireContext(), ((C42773KKu) abstractC37438Hqe4.A07()).A00.A00);
            case 18:
                C39650Ise c39650Ise2 = (C39650Ise) this.A00;
                C37463HrA c37463HrA = c39650Ise2.A00;
                if (c37463HrA != null) {
                    C0K4 c0k4 = c39650Ise2.A03;
                    String str3 = DeterministicThreadAIViewModel.A00(c0k4).A02;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = DeterministicThreadAIViewModel.A00(c0k4).A01;
                    c37463HrA.A08(str4 != null ? str4 : "", str3, null);
                    return C0Es.A00;
                }
                str = "feedbackViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 19:
                c37463HrAA0J = ((C39650Ise) this.A00).A00;
                break;
            case 20:
                ((AbstractC39424Ioo) this.A00).A0H(null);
                return C0Es.A00;
            case 21:
                C39650Ise c39650Ise3 = (C39650Ise) this.A00;
                AnonymousClass473 anonymousClass4732 = ((C42773KKu) c39650Ise3.A07()).A00.A00;
                Integer num = C0RG.A00;
                C37463HrA c37463HrA2 = c39650Ise3.A00;
                if (c37463HrA2 != null) {
                    FeedbackFragmentArgs feedbackFragmentArgs2 = new FeedbackFragmentArgs(anonymousClass4732, ((C40940JYu) c37463HrA2.A06.getValue()).A00, num, null, AbstractC16250gj.A1H(new FeedbackBadOption(EnumC39840Ivl.A04, 2132026854), new FeedbackBadOption(EnumC39840Ivl.A05, 2132026855), new FeedbackBadOption(EnumC39840Ivl.A03, 2132026851), new FeedbackBadOption(EnumC39840Ivl.A07, 2132026859)));
                    InterfaceC44164Ks8 interfaceC44164Ks8A082 = c39650Ise3.A08();
                    if (interfaceC44164Ks8A082 != null) {
                        Bundle bundleA002 = AbstractC37438Hqe.A0A.A00(feedbackFragmentArgs2, interfaceC44164Ks8A082, ((C42773KKu) c39650Ise3.A07()).A00.A00);
                        C0A7 c0a7A0H2 = AbstractC22360AkL.A0H(c39650Ise3);
                        c0a7A0H2.A0S(C0A7.A00(bundleA002, c0a7A0H2, C39419Ioj.class), null, R.id._name_removed__res_0x7f0b0e4b);
                        AbstractC36438HSt.A1F(c0a7A0H2, C39419Ioj.class, true);
                    }
                    C37463HrA c37463HrA3 = c39650Ise3.A00;
                    if (c37463HrA3 != null) {
                        c42023Ju0A1E = c37463HrA3.A02();
                        c39651Isf = c39650Ise3;
                        c39651Isf.A0G(c42023Ju0A1E);
                        return C0Es.A00;
                    }
                }
                str = "feedbackViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 22:
                C39650Ise c39650Ise4 = (C39650Ise) this.A00;
                AbstractC36439HSu.A1G(c39650Ise4);
                c42023Ju0A1E = c39650Ise4.A0J();
                c39651Isf = c39650Ise4;
                c39651Isf.A0G(c42023Ju0A1E);
                return C0Es.A00;
            case 27:
                AbstractC37438Hqe abstractC37438Hqe5 = (AbstractC37438Hqe) this.A00;
                Context contextA083 = AbstractC22353AkE.A08(abstractC37438Hqe5.requireContext());
                AnonymousClass473 anonymousClass4733 = ((C42773KKu) abstractC37438Hqe5.A07()).A00.A00;
                C39667Isv c39667Isv = ((C42773KKu) abstractC37438Hqe5.A07()).A00;
                C24750yX.A0J(anonymousClass4733, c39667Isv);
                C42304K2j c42304K2j = new C42304K2j();
                c42304K2j.A00 = contextA083;
                c42304K2j.A01 = anonymousClass4733;
                c42304K2j.A02 = c39667Isv;
                c42310K2p = c42304K2j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42310K2p;
            case 28:
                ViewModel viewModel = (ViewModel) JHJ.A00((Fragment) this.A00).A02.getValue();
                C43329KdW.A02(viewModel, ViewModelKt.getViewModelScope(viewModel), 14);
                return C0Es.A00;
            case 32:
                C39641IsV c39641IsV = (C39641IsV) this.A00;
                Context contextA084 = AbstractC22353AkE.A08(c39641IsV.requireContext());
                AnonymousClass473 anonymousClass4734 = ((C42772KKt) c39641IsV.A07()).A00.A00;
                C40321J9q c40321J9q = ((C42772KKt) c39641IsV.A07()).A00.A01;
                JR5 jr5 = c39641IsV.A00;
                if (jr5 != null) {
                    C40203J4r c40203J4r = c39641IsV.A01;
                    if (c40203J4r != null) {
                        C24750yX.A0J(anonymousClass4734, c40321J9q);
                        C42311K2q c42311K2q = new C42311K2q();
                        c42311K2q.A00 = contextA084;
                        c42311K2q.A01 = anonymousClass4734;
                        c42311K2q.A04 = c40321J9q;
                        c42311K2q.A02 = jr5;
                        c42311K2q.A03 = c40203J4r;
                        c42310K2p = c42311K2q;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c42310K2p;
                    }
                    str = "promptSheetPerfLogger";
                } else {
                    str = "promptSheetLogger";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                throw AbstractC36436HSr.A0o();
            case 34:
                IMQ imq = (IMQ) this.A00;
                function1 = imq.A03;
                objA0k = AbstractC10760Rg.A0k(imq.A01, "\n\n", imq.A02);
                function1.invoke(objA0k);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return C36894Hf4.A00(this.A00);
            case 36:
                DeterministicThreadAIViewModel deterministicThreadAIViewModel = ((C38452ILx) this.A00).A00;
                C43329KdW.A02(deterministicThreadAIViewModel, ViewModelKt.getViewModelScope(deterministicThreadAIViewModel), 12);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C38536IPd c38536IPd = (C38536IPd) this.A00;
                long j2 = C38536IPd.A05;
                DeterministicThreadAIViewModel deterministicThreadAIViewModel2 = c38536IPd.A01;
                C39587Ird c39587Ird = c38536IPd.A02;
                Integer num2 = c39587Ird.A02;
                C24750yX.A0G(num2, 0);
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(deterministicThreadAIViewModel2.A02.A01);
                c141626jvA00.A04(EnumC40018Iyh.A09, "101");
                c141626jvA00.A04(EnumC40018Iyh.A05, C41611JkR.A00(num2));
                c141626jvA00.A03();
                if (num2 == C0RG.A0A) {
                    Function1 function12 = c38536IPd.A03;
                    C24750yX.A0G(function12, 1);
                    AbstractC42681u7.A02(null, null, new C43336Kdd(function12, deterministicThreadAIViewModel2, c39587Ird, (InterfaceC09350Kg) null, 25), ViewModelKt.getViewModelScope(deterministicThreadAIViewModel2), 3);
                } else {
                    c38536IPd.A03.invoke(c39587Ird);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C38579IQv c38579IQv = (C38579IQv) this.A00;
                long j3 = C38579IQv.A05;
                function1 = c38579IQv.A03;
                objA0k = c38579IQv.A02;
                function1.invoke(objA0k);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                DeterministicThreadAIViewModel deterministicThreadAIViewModel3 = (DeterministicThreadAIViewModel) this.A00;
                C0WC c0wc = deterministicThreadAIViewModel3.A05;
                String str5 = ((C41755Jn0) c0wc.getValue()).A02;
                if (str5 != null) {
                    C40933JYn.A00(EnumC40064Ize.LAST_RESPONSE_TOKEN_RECEIVED, deterministicThreadAIViewModel3.A02.A00, str5, C05A.A0E());
                }
                do {
                    value = c0wc.getValue();
                    c41755Jn0 = (C41755Jn0) value;
                } while (!c0wc.AH4(value, C41755Jn0.A00(c41755Jn0.A00, c41755Jn0.A01, c41755Jn0.A02, true)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                JR5.A00(((PromptSheetAIViewModel) this.A00).A02, null, 15);
                return C0Es.A00;
            case 44:
                MetaAIPsiQueryModel metaAIPsiQueryModel = ((C42774KKv) AbstractC36435HSq.A17(this.A00)).A00.A01;
                C24750yX.A0G(metaAIPsiQueryModel, 1);
                C42301K2g c42301K2g = new C42301K2g();
                c42301K2g.A00 = metaAIPsiQueryModel;
                c42310K2p = c42301K2g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42310K2p;
            case 45:
                c37462Hr8 = ((IMR) this.A00).A01;
                C37462Hr8.A00(C39593Irj.A00, c37462Hr8);
                return C0Es.A00;
            case 46:
                c37462Hr8 = ((IKL) this.A00).A00;
                C37462Hr8.A00(C39593Irj.A00, c37462Hr8);
                return C0Es.A00;
            case 47:
                return ((IL6) this.A00).A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                InterfaceC44640Kzz interfaceC44640Kzz = ((C41691Jls) this.A00).A03;
                if (interfaceC44640Kzz != null) {
                    interfaceC44640Kzz.C2L();
                }
                return C0Es.A00;
            case 49:
                ((InterfaceC44804L6j) this.A00).Bvw();
                return C0Es.A00;
        }
    }
}
