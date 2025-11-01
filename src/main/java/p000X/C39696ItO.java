package p000X;

/* renamed from: X.ItO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39696ItO extends CQG {
    public C2OO A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39696ItO) {
                C39696ItO c39696ItO = (C39696ItO) obj;
                if (!C24750yX.areEqual(this.A02, c39696ItO.A02) || !C24750yX.areEqual(this.A01, c39696ItO.A01) || this.A00 != c39696ItO.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OnTextPromptSelected(promptText=");
        AbstractC36440HSv.A1K(sbA0k, this.A02);
        sbA0k.append(this.A01);
        sbA0k.append(", promptAction=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
