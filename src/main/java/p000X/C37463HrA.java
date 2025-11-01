package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrA */
/* loaded from: classes8.dex */
public final class C37463HrA extends ViewModel {
    public Application A00;
    public C41618JkY A01;
    public FeedbackRepository A02;
    public J1B A03;
    public C0WC A04;
    public C0WC A05;
    public C0WF A06;
    public C0WF A07;
    public boolean A08;

    private final void A00(EnumC39840Ivl enumC39840Ivl, String str, String str2, String str3) {
        AbstractC42681u7.A02(null, null, new C43316Kd8(this, enumC39840Ivl, str3, str2, str, null, 2), C102934rL.A00, 3);
    }

    public final C42023Ju0 A01() {
        String strA0t = C18N.A0t(this.A00, 2132026850);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0k;
        C43984Kob c43984KobA00 = C43984Kob.A00(this, 4);
        return new C42023Ju0(null, null, null, new C41778JnO(enumC40032Iyw, EnumC40032Iyw.A0m, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, c43984KobA00, 2132026849), null, null, null, null, strA0t, null, null, 16776878, false, true, false, false, false);
    }

    public final C42023Ju0 A02() {
        String strA0t = C18N.A0t(this.A00, 2132026858);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0k;
        C43984Kob c43984KobA00 = C43984Kob.A00(this, 5);
        return new C42023Ju0(null, null, null, new C41778JnO(enumC40032Iyw, EnumC40032Iyw.A0m, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, c43984KobA00, 2132026857), null, null, null, null, strA0t, null, null, 16776878, false, true, false, false, false);
    }

    public final void A03() {
        C0WC c0wc = this.A04;
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = ((C40940JYu) c0wc.getValue()).A00;
        C40940JYu c40940JYu = new C40940JYu();
        c40940JYu.A00 = feedbackSuggestionPreviewState;
        c40940JYu.A01 = "WriteWithAIBadReasonBottomSheet";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0wc.D60(c40940JYu);
        this.A05.D60(C42873KOv.A00);
    }

    public final void A04(EnumC39840Ivl enumC39840Ivl, String str, String str2, String str3) {
        int iA04 = AbstractC93754aD.A04(str, str2, 1);
        C41618JkY c41618JkY = this.A01;
        C41803Jns c41803Jns = c41618JkY.A00;
        EnumC56836SXz enumC56836SXzA01 = C41618JkY.A01(c41618JkY.A01);
        EnumC40067Izh enumC40067IzhA00 = C41618JkY.A00(c41618JkY.A03);
        AbstractC93754aD.A1N(enumC56836SXzA01, enumC40067IzhA00, iA04);
        C41803Jns.A01(enumC40067IzhA00, enumC56836SXzA01, c41803Jns, "feedback_submitted", null, "thumbs_down", C05A.A0E());
        A00(enumC39840Ivl, str, str2, str3);
        C0WC c0wc = this.A05;
        while (!c0wc.AH4(c0wc.getValue(), C42874KOw.A00)) {
        }
        while (!c0wc.AH4(c0wc.getValue(), C42869KOr.A00)) {
        }
    }

    public final void A05(Integer num, String str, Function0 function0) {
        C24750yX.A0G(num, 0);
        C41618JkY c41618JkY = this.A01;
        c41618JkY.A00.A05(C41618JkY.A00(c41618JkY.A03), C41618JkY.A01(c41618JkY.A01), null);
        if (this.A08) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        C0WC c0wc = this.A04;
        C40940JYu c40940JYu = (C40940JYu) c0wc.getValue();
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = new FeedbackSuggestionPreviewState(null, num, str);
        String str2 = c40940JYu.A01;
        C24750yX.A0G(str2, 1);
        C40940JYu c40940JYu2 = new C40940JYu();
        c40940JYu2.A00 = feedbackSuggestionPreviewState;
        c40940JYu2.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0wc.D60(c40940JYu2);
        this.A05.D60(C42872KOu.A00);
    }

    public final void A06(String str) {
        C0WC c0wc;
        Object obj;
        if (C24750yX.areEqual(str, "WriteWithAIFeedbackBottomSheet") || (C24750yX.areEqual(str, "WriteWithAIBadReasonBottomSheet") && this.A08)) {
            c0wc = this.A05;
            obj = C42869KOr.A00;
        } else {
            c0wc = this.A05;
            obj = C42871KOt.A00;
        }
        c0wc.D60(obj);
    }

    public final void A07(String str, String str2) {
        C24750yX.A0I(str, str2);
        C41618JkY c41618JkY = this.A01;
        c41618JkY.A00.A06(C41618JkY.A00(c41618JkY.A03), C41618JkY.A01(c41618JkY.A01), null);
        A00(EnumC39840Ivl.A02, str, str2, null);
    }

    public final void A08(String str, String str2, String str3) {
        C24750yX.A0I(str, str2);
        C41618JkY c41618JkY = this.A01;
        c41618JkY.A00.A09(C41618JkY.A00(c41618JkY.A03), C41618JkY.A01(c41618JkY.A01), null);
        A00(EnumC39840Ivl.A09, str, str2, str3);
        C0WC c0wc = this.A05;
        while (!c0wc.AH4(c0wc.getValue(), C42875KOx.A00)) {
        }
        while (!c0wc.AH4(c0wc.getValue(), C42869KOr.A00)) {
        }
    }
}
