package p000X;

/* renamed from: X.KOd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42855KOd implements InterfaceC44494Kxb {
    public int A00;
    public C42860KOi A01;
    public boolean A02;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "truncated_markdown";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42855KOd) {
                C42855KOd c42855KOd = (C42855KOd) obj;
                if (!C24750yX.areEqual(this.A01, c42855KOd.A01) || this.A00 != c42855KOd.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TruncatedGenAiMarkdownSectionContent(genAiMarkdownSectionContent=");
        sbA0k.append(this.A01);
        sbA0k.append(", maxChars=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
