package p000X;

import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;

/* loaded from: classes8.dex */
public final class KLR implements InterfaceC44165Ks9 {
    public PsiToolQueryPlan A00;
    public C40316J9l A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KLR) {
                KLR klr = (KLR) obj;
                if (!C24750yX.areEqual(this.A01, klr.A01) || !C24750yX.areEqual(this.A00, klr.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LaunchPsiMessages(psiVoiceData=");
        sbA0k.append(this.A01);
        sbA0k.append(", queryPlan=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
