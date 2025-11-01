package p000X;

import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;

/* loaded from: classes8.dex */
public final class KME implements InterfaceC44170KsE {
    public FeedbackSuggestionPreviewState A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KME) {
                KME kme = (KME) obj;
                if (!C24750yX.areEqual(this.A00, kme.A00) || this.A03 != kme.A03 || !C24750yX.areEqual(this.A01, kme.A01) || !C24750yX.areEqual(this.A02, kme.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AnonymousClass001.A00(this.A00) * 31, this.A03) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NegativeFeedbackClicked(suggestionPreviewState=");
        sbA0k.append(this.A00);
        sbA0k.append(", isEditScreen=");
        sbA0k.append(this.A03);
        sbA0k.append(", requestId=");
        AbstractC36440HSv.A1N(sbA0k, this.A01);
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
