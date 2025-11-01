package p000X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import redex.C$StoreFenceHelper;

/* renamed from: X.JYu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40940JYu {
    public FeedbackSuggestionPreviewState A00 = null;
    public String A01 = "WriteWithAIFeedbackBottomSheet";

    public C40940JYu() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40940JYu) {
                C40940JYu c40940JYu = (C40940JYu) obj;
                if (!C24750yX.areEqual(this.A00, c40940JYu.A00) || !C24750yX.areEqual(this.A01, c40940JYu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A00(this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UIState(suggestionPreviewState=");
        sbA0k.append(this.A00);
        sbA0k.append(", screenName=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
