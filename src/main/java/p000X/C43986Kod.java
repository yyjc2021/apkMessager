package p000X;

import android.animation.ValueAnimator;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kod */
/* loaded from: classes8.dex */
public final class C43986Kod extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2604$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43986Kod(Object obj, int i) {
        super(1);
        this.f2604$t = i;
        this.A00 = obj;
    }

    public static C43986Kod A00(Object obj, int i) {
        return new C43986Kod(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0;
        C141626jv c141626jvA02;
        EnumC40018Iyh enumC40018Iyh;
        String strA00;
        String str;
        Function1 function1;
        Object c25875CHv;
        C39650Ise c39650Ise;
        int i;
        C39589Irf c39589Irf;
        View viewA00;
        Object value;
        C38578IQu c38578IQu;
        Function2 function2;
        C40342JAl c40342JAl;
        int i2;
        IPB ipb;
        boolean zA1Y;
        CharSequence charSequenceA01;
        switch (this.f2604$t) {
            case 0:
                function1 = ((C40816JTr) this.A00).A03;
                c25875CHv = C39550Iqr.A00;
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 1:
                C40816JTr c40816JTr = (C40816JTr) this.A00;
                boolean z = c40816JTr.A01.A0F;
                function1 = c40816JTr.A03;
                c25875CHv = z ? C39550Iqr.A00 : C39559Ir0.A00;
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 2:
                ipb = (IPB) this.A00;
                function2 = ipb.A02;
                c40342JAl = ipb.A01;
                i2 = ipb.A00;
                function2.invoke(c40342JAl, Integer.valueOf(i2));
                return C0Es.A00;
            case 3:
                ipb = (IPB) this.A00;
                function2 = ipb.A03;
                c40342JAl = ipb.A01;
                i2 = ipb.A00;
                function2.invoke(c40342JAl, Integer.valueOf(i2));
                return C0Es.A00;
            case 4:
                charSequenceA01 = ((C38498INr) this.A00).A02.A01();
                zA1Y = AbstractC18130li.A0Q(charSequenceA01);
                return AbstractC22353AkE.A0q(zA1Y);
            case 5:
                return ((C38498INr) this.A00).A02.A01();
            case 6:
                C38503INw c38503INw = (C38503INw) this.A00;
                function1 = c38503INw.A04;
                c25875CHv = c38503INw.A02;
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 7:
                C0BU c0bu = (C0BU) obj;
                StringBuilder sbA13 = ECI.A13(c0bu);
                AbstractC36440HSv.A1D(sbA13, ((J9S) c0bu.A01).A00);
                sbA13.append(c0bu.A00 == ((C38561IQc) this.A00).A02.size() - 1);
                return sbA13.toString();
            case 8:
                C0BU c0bu2 = (C0BU) obj;
                C24750yX.A0G(c0bu2, 0);
                return new Object[]{this.A00, ((J9S) c0bu2.A01).A01};
            case 9:
                IQ8 iq8 = (IQ8) this.A00;
                function1 = iq8.A04;
                c25875CHv = iq8.A02;
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 10:
                IQ8 iq82 = (IQ8) this.A00;
                function1 = iq82.A05;
                if (function1 != null) {
                    c25875CHv = iq82.A03;
                    function1.invoke(c25875CHv);
                }
                return C0Es.A00;
            case 11:
                c38578IQu = (C38578IQu) this.A00;
                long j = C38578IQu.A07;
                function2 = c38578IQu.A03;
                c40342JAl = c38578IQu.A02;
                i2 = c38578IQu.A00;
                function2.invoke(c40342JAl, Integer.valueOf(i2));
                return C0Es.A00;
            case 12:
                c38578IQu = (C38578IQu) this.A00;
                long j2 = C38578IQu.A07;
                function2 = c38578IQu.A04;
                c40342JAl = c38578IQu.A02;
                i2 = c38578IQu.A00;
                function2.invoke(c40342JAl, Integer.valueOf(i2));
                return C0Es.A00;
            case 13:
                ((AbstractC37436Hqc) this.A00).A05();
                return C0Es.A00;
            case 14:
                C42034JuE c42034JuE = (C42034JuE) this.A00;
                Long l = c42034JuE.A0C;
                Long l2 = c42034JuE.A0D;
                IL3 il3 = new IL3();
                il3.A00 = l;
                il3.A01 = l2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return il3;
            case 15:
                C24750yX.A0G(obj, 0);
                C18960nH.A0F("ImagineVideoViewModel", "Open prompting is not enabled, but a prompt was provided");
                return C0Es.A00;
            case 16:
                C41626Jkh c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                C41626Jkh c41626Jkh2 = (C41626Jkh) this.A00;
                c41626Jkh.A00 = c41626Jkh2.A00;
                c41626Jkh.A03 = c41626Jkh2.A03;
                c41626Jkh.A04 = c41626Jkh2.A04;
                c41626Jkh.A02 = c41626Jkh2.A02;
                c41626Jkh.A06 = c41626Jkh2.A06;
                c41626Jkh.A01 = c41626Jkh2.A01;
                c41626Jkh.A05 = c41626Jkh2.A05;
                return C0Es.A00;
            case 17:
                return this.A00;
            case 18:
                ((Number) obj).floatValue();
                Object animatedValue = ((ValueAnimator) this.A00).getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                return animatedValue;
            case 19:
            case 20:
                AbstractC41456Jhw.A00((C2JG) this.A00, obj);
                return C0Es.A00;
            case 21:
                function0 = ((C38562IQd) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case 22:
                function0 = ((C38562IQd) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 23:
                function0 = ((C38562IQd) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 24:
                function0 = ((C38562IQd) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 25:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A00;
                imagineVideoViewModel.A0K(imagineVideoViewModel.A0H.A01(C43760Kki.A01(imagineVideoViewModel, 28)));
                C0WC c0wc = imagineVideoViewModel.A0O;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -65537, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case 26:
                P13 p13 = (P13) obj;
                C24750yX.A0G(p13, 0);
                C40181J3v c40181J3v = ((C39642IsW) this.A00).A00;
                if (c40181J3v != null) {
                    C53881Qhs.A00.A01(c40181J3v.A00, p13);
                    return C0Es.A00;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 27:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                charSequenceA01 = AbstractC18130li.A0A(((C36894Hf4) this.A00).A01());
                zA1Y = AbstractC18130li.A0Q(charSequenceA01);
                return AbstractC22353AkE.A0q(zA1Y);
            case 28:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                C24750yX.A0G(spannableStringBuilder, 0);
                spannableStringBuilder.append((CharSequence) AbstractC480029j.A08((C2H4) this.A00, 2132026641));
                return C0Es.A00;
            case 29:
                String strA0v = AbstractC22356AkH.A0v(obj);
                Fragment fragment = (Fragment) this.A00;
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(((DeterministicThreadAIAskMetaAiViewModel) JHI.A00(fragment).A00.getValue()).A02.A01);
                c141626jvA00.A04(EnumC40018Iyh.A09, "104");
                c141626jvA00.A04(EnumC40018Iyh.A05, "prompt_sheet");
                c141626jvA00.A03();
                function1 = ((C42771KKs) JHI.A00(fragment).A07()).A01;
                J93 j93 = new J93();
                j93.A00 = strA0v;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25875CHv = new C25875CHv(j93);
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 30:
                J19 j19 = (J19) obj;
                C24750yX.A0G(j19, 0);
                Fragment fragmentA0c = AbstractC36437HSs.A0c((Fragment) this.A00);
                if (!(fragmentA0c instanceof C39650Ise) || (c39650Ise = (C39650Ise) fragmentA0c) == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be DeterministicThreadFragment");
                }
                InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(c39650Ise.requireContext());
                KKK kkkA0D = c39650Ise.A0D();
                inputMethodManagerA07.hideSoftInputFromWindow((kkkA0D == null || (viewA00 = kkkA0D.A00()) == null) ? null : viewA00.getWindowToken(), 0);
                C43744KkS c43744KkSA00 = C43744KkS.A00(c39650Ise, 20);
                if (j19 instanceof C39585Irb) {
                    C39585Irb c39585Irb = (C39585Irb) j19;
                    String str2 = c39585Irb.A01;
                    String str3 = c39585Irb.A00;
                    Integer num = C0RG.A03;
                    C0K4 c0k4 = c39650Ise.A03;
                    String str4 = DeterministicThreadAIViewModel.A00(c0k4).A01;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = DeterministicThreadAIViewModel.A00(c0k4).A02;
                    if (str5 == null) {
                        str5 = "";
                    }
                    C18Q.A0W(str2, str3, num);
                    C39590Irg c39590Irg = new C39590Irg();
                    ((AbstractC40140J2e) c39590Irg).A00 = c43744KkSA00;
                    i = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39590Irg.A04 = str2;
                    c39590Irg.A03 = str3;
                    c39590Irg.A00 = num;
                    c39590Irg.A01 = str4;
                    c39590Irg.A02 = str5;
                    c39590Irg.A05 = c43744KkSA00;
                    c39589Irf = c39590Irg;
                } else if (j19 instanceof C39587Ird) {
                    C39587Ird c39587Ird = (C39587Ird) j19;
                    String str6 = c39587Ird.A03;
                    String str7 = c39587Ird.A04;
                    Integer num2 = c39587Ird.A02;
                    C18P.A1J(str6, num2);
                    C39588Ire c39588Ire = new C39588Ire();
                    ((AbstractC40140J2e) c39588Ire).A00 = c43744KkSA00;
                    i = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39588Ire.A01 = str6;
                    c39588Ire.A02 = str7;
                    c39588Ire.A00 = num2;
                    c39588Ire.A03 = c43744KkSA00;
                    c39589Irf = c39588Ire;
                } else {
                    if (!(j19 instanceof C39586Irc)) {
                        throw C18N.A16();
                    }
                    C39586Irc c39586Irc = (C39586Irc) j19;
                    J9V j9v = c39586Irc.A00;
                    String str8 = c39586Irc.A02;
                    String str9 = c39586Irc.A03;
                    Integer num3 = c39586Irc.A01;
                    AbstractC165637oT.A1P(j9v, str8, num3);
                    C39589Irf c39589Irf2 = new C39589Irf();
                    ((AbstractC40140J2e) c39589Irf2).A00 = c43744KkSA00;
                    i = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39589Irf2.A00 = j9v;
                    c39589Irf2.A02 = str8;
                    c39589Irf2.A03 = str9;
                    c39589Irf2.A01 = num3;
                    c39589Irf2.A04 = c43744KkSA00;
                    c39589Irf = c39589Irf2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = i;
                function1 = ((C42773KKu) c39650Ise.A07()).A01;
                c25875CHv = new C25875CHv(c39589Irf);
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 31:
                JAI jai = (JAI) obj;
                C24750yX.A0G(jai, 0);
                Fragment fragment2 = (Fragment) this.A00;
                JR5 jr5 = JHJ.A00(fragment2).A00;
                if (jr5 == null) {
                    str = "promptSheetLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                String str10 = jai.A02;
                C24750yX.A0G(str10, 0);
                JR5.A00(jr5, str10, 0);
                C39641IsV c39641IsVA00 = JHJ.A00(fragment2);
                c39641IsVA00.A0H(null);
                function1 = ((C42772KKt) c39641IsVA00.A07()).A01;
                c25875CHv = new C25875CHv(jai);
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 32:
                ((AbstractC39424Ioo) this.A00).A0H(null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("promptSheetLogger");
            case 34:
                throw AbstractC36436HSr.A0o();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                throw AnonymousClass001.A0R("closeBottomSheet");
            case 36:
                function0 = ((C38451ILw) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                IRR irr = (IRR) this.A00;
                long j3 = IRR.A05;
                c141626jvA02 = AbstractC41826JoJ.A00(irr.A01.A02.A01);
                c141626jvA02.A04(EnumC40018Iyh.A09, "101");
                enumC40018Iyh = EnumC40018Iyh.A05;
                strA00 = AbstractC76793hO.A00(198);
                c141626jvA02.A04(enumC40018Iyh, strA00);
                c141626jvA02.A03();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                IRR irr2 = (IRR) this.A00;
                long j4 = IRR.A05;
                irr2.A01.A02();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                zA1Y = AbstractC165627oS.A1Y((C2JG) this.A00);
                return AbstractC22353AkE.A0q(zA1Y);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C2JG c2jg = (C2JG) this.A00;
                c2jg.A05(A00(c2jg, 41));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                function0 = ((C38452ILx) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 44:
                C38536IPd c38536IPd = (C38536IPd) this.A00;
                long j5 = C38536IPd.A05;
                DeterministicThreadAIViewModel deterministicThreadAIViewModel = c38536IPd.A01;
                Integer num4 = c38536IPd.A02.A02;
                C24750yX.A0G(num4, 0);
                c141626jvA02 = AbstractC41826JoJ.A02(deterministicThreadAIViewModel.A02.A01, true);
                c141626jvA02.A04(EnumC40018Iyh.A09, "101");
                enumC40018Iyh = EnumC40018Iyh.A05;
                strA00 = C41611JkR.A00(num4);
                c141626jvA02.A04(enumC40018Iyh, strA00);
                c141626jvA02.A03();
                return C0Es.A00;
            case 45:
                function0 = ((IL4) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 46:
                Fragment fragment3 = ((Fragment) this.A00).mParentFragment;
                C24750yX.A0K(fragment3, "null cannot be cast to non-null type com.meta.metaai.psi.fragment.MetaAIPsiBaseLauncherFragment");
                ((C39636IsQ) fragment3).A0J();
                return C0Es.A00;
            case 47:
                return C18N.A0g();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                AbstractC40919JXw abstractC40919JXw = (AbstractC40919JXw) this.A00;
                boolean zOnTouchEvent = false;
                if (abstractC40919JXw.A02) {
                    abstractC40919JXw.A00 = c112665Pu.A01();
                    zOnTouchEvent = abstractC40919JXw.A01.onTouchEvent(c112665Pu.A00());
                }
                return Boolean.valueOf(zOnTouchEvent);
            case 49:
                ((AbstractC40919JXw) this.A00).A01(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
        }
    }
}
