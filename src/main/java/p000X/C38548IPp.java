package p000X;

import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IPp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38548IPp extends C1H4 {
    public C29X A00;
    public FeedbackSuggestionPreviewState A01;
    public Function1 A02;
    public Function1 A03;
    public Function1 A04;
    public boolean A05;

    public static final IQN A05(InterfaceC881248q interfaceC881248q, EnumC40032Iyw enumC40032Iyw, EnumC40032Iyw enumC40032Iyw2, String str, String str2) {
        C29X c29xA0T;
        int iA03 = AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A2Q, null);
        if (str2 != null) {
            C29Y c29y = C29X.A02;
            c29xA0T = AbstractC165637oT.A0T(null, C0RG.A08, str2);
        } else {
            c29xA0T = C29X.A02;
        }
        return new IQN(c29xA0T, enumC40032Iyw, enumC40032Iyw2, null, Integer.valueOf(iA03), str, null, 12, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        IKO iko;
        C24750yX.A0G(c479229a, 0);
        int iA03 = AbstractC42038JuL.A03(c479229a, this.A05 ? AbstractC41565Jjh.A0A : AbstractC41565Jjh.A09, null);
        int iA032 = AbstractC42038JuL.A03(c479229a, AbstractC41565Jjh.A0B, null);
        C29Y c29y = C29X.A02;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC41565Jjh.A00), 0, AbstractC41565Jjh.A01);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0L, num, 0.0f, 1);
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A01;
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
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, C0RG.A00, AbstractC41565Jjh.A00(c2h4A0V, Integer.valueOf(iA032), 16.0f, iA03), 2), C0RG.A08, 0, AbstractC41565Jjh.A03), C0RG.A0I, 0, AbstractC41565Jjh.A02);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Integer num3 = null;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (feedbackSuggestionPreviewState != null) {
            num3 = feedbackSuggestionPreviewState.A01;
        }
        if (num3 == C0RG.A01) {
            c2h4A0V2.A00(new IPZ(A05(c2h4A0V2, EnumC40032Iyw.A14, null, AbstractC480029j.A08(c2h4A0V2, 2132026461), null), null, c29xA00, AbstractC480029j.A08(c2h4A0V2, 2132026707), C43765Kkn.A03(this, 20)));
        } else {
            if ((feedbackSuggestionPreviewState != null ? feedbackSuggestionPreviewState.A01 : null) == num) {
            }
        }
        c2h4A0V2.A00(new IPZ(A05(c2h4A0V2, EnumC40032Iyw.A1M, null, AbstractC480029j.A08(c2h4A0V2, 2132026464), null), null, c29xA00, AbstractC480029j.A08(c2h4A0V2, 2132026466), C43765Kkn.A03(this, 21)));
        AbstractC165627oS.A1I(new IPZ(A05(c2h4A0V2, EnumC40032Iyw.A1K, null, AbstractC480029j.A08(c2h4A0V2, 2132026463), null), A05(c2h4A0V2, EnumC40032Iyw.A0m, EnumC40032Iyw.A0k, AbstractC480029j.A08(c2h4A0V2, 2132026460), "feedback_right_chevron_button"), c29xA00, AbstractC480029j.A08(c2h4A0V2, 2132026371), C43765Kkn.A03(this, 22)), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29x);
    }
}
