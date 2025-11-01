package p000X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import redex.C$StoreFenceHelper;

/* renamed from: X.IqM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39519IqM extends AbstractC40110J0z {
    public FeedbackSuggestionPreviewState A00 = null;

    public C39519IqM() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39519IqM) && C24750yX.areEqual(this.A00, ((C39519IqM) obj).A00));
    }

    public int hashCode() {
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A00;
        if (feedbackSuggestionPreviewState == null) {
            return 0;
        }
        return feedbackSuggestionPreviewState.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BadOptionsFeedback(suggestionPreviewState=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
