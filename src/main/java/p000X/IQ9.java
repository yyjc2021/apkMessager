package p000X;

import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQ9 extends C1H4 {
    public final FeedbackSuggestionPreviewState A00;
    public final Function0 A01;
    public final Function2 A02;
    public final C29X A03;
    public final Integer A04;
    public final List A05;
    public final Function0 A06;
    public final boolean A07;

    public IQ9(C29X c29x, FeedbackSuggestionPreviewState feedbackSuggestionPreviewState, Integer num, List list, Function0 function0, Function0 function02, Function2 function2, boolean z) {
        C18P.A1J(list, function2);
        this.A05 = list;
        this.A00 = feedbackSuggestionPreviewState;
        this.A02 = function2;
        this.A06 = function0;
        this.A01 = function02;
        this.A03 = c29x;
        this.A07 = z;
        this.A04 = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IKO iko;
        C24750yX.A0G(c479229a, 0);
        int iA03 = AbstractC42038JuL.A03(c479229a, this.A07 ? AbstractC41565Jjh.A0A : AbstractC41565Jjh.A09, null);
        int iA032 = AbstractC42038JuL.A03(c479229a, AbstractC41565Jjh.A0B, null);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC41565Jjh.A00), 0, AbstractC41565Jjh.A01), C0RG.A0C, 1.0f, 1);
        C2JI.A00(c479229a, C43765Kkn.A03(this, 15), AbstractC22352AkD.A1a());
        C29X c29x = this.A03;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num = this.A04;
        Function0 function0 = this.A06;
        C38507IOa c38507IOa = new C38507IOa();
        c38507IOa.A00 = num;
        c38507IOa.A01 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38507IOa);
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A00;
        if (feedbackSuggestionPreviewState != null) {
            Integer num2 = feedbackSuggestionPreviewState.A01;
            int iIntValue = num2.intValue();
            C1GB c1gbA0P = null;
            c1gbA0P = null;
            if (iIntValue != 0) {
                if (iIntValue == 1 || iIntValue == 2) {
                    FeedbackMedia feedbackMedia = feedbackSuggestionPreviewState.A00;
                    if (feedbackMedia != null) {
                        ILD ild = new ILD();
                        ild.A00 = feedbackMedia;
                        ild.A01 = num2;
                        iko = ild;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c1gbA0P = iko;
                    }
                } else {
                    c1gbA0P = AbstractC22352AkD.A0P();
                }
                c2h4A0V.A00(c1gbA0P);
            } else {
                String str = feedbackSuggestionPreviewState.A02;
                if (str != null) {
                    IKO iko2 = new IKO();
                    iko2.A00 = str;
                    iko = iko2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1gbA0P = iko;
                }
                c2h4A0V.A00(c1gbA0P);
            }
        }
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0T(null, C0RG.A00, AbstractC41565Jjh.A00(c2h4A0V, Integer.valueOf(iA032), 16.0f, iA03)), C0RG.A08, 0, AbstractC41565Jjh.A03), C0RG.A0I, 0, AbstractC41565Jjh.A02);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        for (FeedbackBadOption feedbackBadOption : this.A05) {
            c2h4A0V2.A00(new IPZ(null, null, c29xA00, AbstractC480029j.A08(c2h4A0V2, feedbackBadOption.A00), C43763Kkl.A00(feedbackBadOption, this, 5)));
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29x);
    }
}
