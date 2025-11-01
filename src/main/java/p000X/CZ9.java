package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* loaded from: classes6.dex */
public final class CZ9 {
    public String A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZ9) {
                CZ9 cz9 = (CZ9) obj;
                if (!C24750yX.areEqual(this.A00, cz9.A00) || !C24750yX.areEqual(this.A01, cz9.A01) || !C24750yX.areEqual(this.A02, cz9.A02) || !C24750yX.areEqual(this.A03, cz9.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00))) + AnonymousClass001.A00(this.A03)) * 31 * 31 * 31;
        int iA00 = AbstractC56782gY.A00();
        return ((iA04 + iA00) * 31 * 31 * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiCustomizationMode(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", name=");
        sbA0k.append(this.A01);
        sbA0k.append(", startPrompt=");
        sbA0k.append(this.A02);
        sbA0k.append(", icebreakerPromptList=");
        sbA0k.append(this.A03);
        sbA0k.append(", botId=");
        sbA0k.append((String) null);
        sbA0k.append(", type=");
        sbA0k.append(StrictModeDI.empty);
        sbA0k.append(AbstractC36434HSp.A00(66));
        sbA0k.append(false);
        sbA0k.append(", subtitle=");
        sbA0k.append((String) null);
        sbA0k.append(AbstractC36434HSp.A00(28));
        sbA0k.append((String) null);
        sbA0k.append(AbstractC36434HSp.A00(160));
        sbA0k.append(false);
        return C18P.A0o(sbA0k);
    }
}
