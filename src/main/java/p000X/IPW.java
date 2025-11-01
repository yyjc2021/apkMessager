package p000X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPW extends C1H4 {
    public final FeedbackSuggestionPreviewState A00;
    public final Function1 A01;
    public final Function1 A02;
    public final Function1 A03;
    public final boolean A04;

    public IPW(FeedbackSuggestionPreviewState feedbackSuggestionPreviewState, Function1 function1, Function1 function12, Function1 function13, boolean z) {
        this.A00 = feedbackSuggestionPreviewState;
        this.A03 = function1;
        this.A02 = function12;
        this.A01 = function13;
        this.A04 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        KAA kaaA01 = AbstractC41084Jbt.A01(c479229a, "android.permission.WRITE_EXTERNAL_STORAGE", null);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A00;
        Function1 function1 = this.A03;
        Function1 function12 = this.A02;
        C43987Koe c43987KoeA00 = C43987Koe.A00(kaaA01, this, 13);
        boolean z = this.A04;
        C29Y c29y2 = C29X.A02;
        C18O.A1O(function12, 3, c29y2);
        C38548IPp c38548IPp = new C38548IPp();
        c38548IPp.A01 = feedbackSuggestionPreviewState;
        c38548IPp.A04 = function1;
        c38548IPp.A03 = function12;
        c38548IPp.A02 = c43987KoeA00;
        c38548IPp.A00 = c29y2;
        c38548IPp.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(c38548IPp, c41681s6, c2h4A0V, c29xA00);
    }
}
