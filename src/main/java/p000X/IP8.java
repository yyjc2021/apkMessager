package p000X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class IP8 extends C1H4 {
    public final FeedbackSuggestionPreviewState A00;
    public final Function0 A01;
    public final Function2 A02;
    public final boolean A03;

    public IP8(FeedbackSuggestionPreviewState feedbackSuggestionPreviewState, Function0 function0, Function2 function2, boolean z) {
        this.A00 = feedbackSuggestionPreviewState;
        this.A02 = function2;
        this.A01 = function0;
        this.A03 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22359AkK.A0n(C0RG.A01));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List listA00 = AbstractC40488JGh.A00();
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A00;
        Function2 function2 = this.A02;
        boolean z = this.A03;
        return AbstractC165607oQ.A0Y(new IQ9(C29X.A02, feedbackSuggestionPreviewState, null, listA00, this.A01, null, function2, z), c41681s6, c2h4A0V, c29xA0d);
    }
}
