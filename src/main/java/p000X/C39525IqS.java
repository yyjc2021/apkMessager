package p000X;

import com.meta.metaai.imagine.service.model.ImagineSuggestion;

/* renamed from: X.IqS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39525IqS extends J10 {
    public int A00;
    public ImagineSuggestion A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39525IqS) {
                C39525IqS c39525IqS = (C39525IqS) obj;
                if (!C24750yX.areEqual(this.A01, c39525IqS.A01) || this.A00 != c39525IqS.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A01) + this.A00) * 31) + AbstractC56782gY.A00();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Suggestion(suggestion=");
        AbstractC36440HSv.A1F(sbA0k, this.A01);
        sbA0k.append(this.A00);
        sbA0k.append(", isStartingWithMemuOnboarding=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }
}
