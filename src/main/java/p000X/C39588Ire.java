package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ire, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39588Ire extends AbstractC40140J2e {
    public Integer A00;
    public String A01;
    public String A02;
    public Function0 A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39588Ire) {
                C39588Ire c39588Ire = (C39588Ire) obj;
                if (!C24750yX.areEqual(this.A01, c39588Ire.A01) || !C24750yX.areEqual(this.A02, c39588Ire.A02) || this.A00 != c39588Ire.A00 || !C24750yX.areEqual(this.A03, c39588Ire.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AbstractC93734aB.A03(this.A01) + C18P.A05(this.A02)) * 31;
        Integer num = this.A00;
        return C18N.A07(this.A03, AbstractC36440HSv.A0A(num, AbstractC57729Su7.A00(num), iA03));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Prompt(label=");
        AbstractC36440HSv.A1I(sbA0k, this.A01);
        sbA0k.append(this.A02);
        sbA0k.append(", action=");
        Integer num = this.A00;
        sbA0k.append(num != null ? AbstractC57729Su7.A00(num) : StrictModeDI.empty);
        sbA0k.append(", dismissBottomSheet=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
