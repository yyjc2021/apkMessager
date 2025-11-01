package p000X;

import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;

/* renamed from: X.IqW */
/* loaded from: classes8.dex */
public final class C39529IqW extends J10 {
    public final String A00;
    public final String A01;
    public final boolean A02;
    public final SuggestionsPromptMetadata A03;

    public C39529IqW(SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2, boolean z) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = str2;
        this.A03 = suggestionsPromptMetadata;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39529IqW) {
                C39529IqW c39529IqW = (C39529IqW) obj;
                if (!C24750yX.areEqual(this.A01, c39529IqW.A01) || !C24750yX.areEqual(this.A00, c39529IqW.A00) || !C24750yX.areEqual(this.A03, c39529IqW.A03) || this.A02 != c39529IqW.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC93734aB.A03(this.A01) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A02(this.A03)) * 31, this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Prompt(prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", displayPrompt=");
        sbA0k.append(this.A00);
        sbA0k.append(", suggestionsPromptMetadata=");
        sbA0k.append(this.A03);
        sbA0k.append(", isStartingWithMemuOnboarding=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
