package p000X;

import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;

/* renamed from: X.JZm */
/* loaded from: classes8.dex */
public final class C40957JZm {
    public final int A00;
    public final EnumC40013Iyc A01;
    public final SuggestionsPromptMetadata A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C40957JZm(EnumC40013Iyc enumC40013Iyc, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(str, 1);
        this.A04 = str;
        this.A03 = str2;
        this.A01 = enumC40013Iyc;
        this.A07 = z;
        this.A08 = z2;
        this.A06 = z3;
        this.A00 = i;
        this.A02 = suggestionsPromptMetadata;
        this.A05 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40957JZm) {
                C40957JZm c40957JZm = (C40957JZm) obj;
                if (!C24750yX.areEqual(this.A04, c40957JZm.A04) || !C24750yX.areEqual(this.A03, c40957JZm.A03) || this.A01 != c40957JZm.A01 || this.A07 != c40957JZm.A07 || this.A08 != c40957JZm.A08 || this.A06 != c40957JZm.A06 || this.A00 != c40957JZm.A00 || !C24750yX.areEqual(this.A02, c40957JZm.A02) || this.A05 != c40957JZm.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, (AbstractC93734aB.A03(this.A04) + C18P.A05(this.A03)) * 31), this.A07), this.A08), this.A06) + this.A00) * 31) + AbstractC93734aB.A02(this.A02)) * 31, this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineGenerationRequest(prompt=");
        sbA0k.append(this.A04);
        sbA0k.append(", displayPrompt=");
        sbA0k.append(this.A03);
        sbA0k.append(", imagineType=");
        sbA0k.append(this.A01);
        sbA0k.append(", isSuggestionPrompt=");
        sbA0k.append(this.A07);
        sbA0k.append(", needsPromptSummarization=");
        sbA0k.append(this.A08);
        sbA0k.append(", isRegeneratingImage=");
        sbA0k.append(this.A06);
        sbA0k.append(", requestIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", suggestionsPromptMetadata=");
        sbA0k.append(this.A02);
        sbA0k.append(", isInitialRequest=");
        return AbstractC36440HSv.A0i(sbA0k, this.A05);
    }
}
