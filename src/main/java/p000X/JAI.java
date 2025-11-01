package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class JAI {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAI) {
                JAI jai = (JAI) obj;
                if (!C24750yX.areEqual(this.A02, jai.A02) || !C24750yX.areEqual(this.A03, jai.A03) || this.A00 != jai.A00 || !C24750yX.areEqual(this.A01, jai.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02));
        Integer num = this.A00;
        return (AbstractC36440HSv.A0A(num, AbstractC57729Su7.A00(num), iA04) + C18P.A05(this.A01)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIPromptSheetPrompt(id=");
        sbA0k.append(this.A02);
        sbA0k.append(", text=");
        sbA0k.append(this.A03);
        sbA0k.append(", action=");
        Integer num = this.A00;
        sbA0k.append(num != null ? AbstractC57729Su7.A00(num) : StrictModeDI.empty);
        sbA0k.append(", emojiText=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC22351AkC.A00(19));
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
