package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.KOe */
/* loaded from: classes8.dex */
public final class C42856KOe implements InterfaceC44494Kxb {
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public String A03;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "planner_step_snippet";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42856KOe) {
                C42856KOe c42856KOe = (C42856KOe) obj;
                if (!C24750yX.areEqual(this.A03, c42856KOe.A03) || !C24750yX.areEqual(this.A00, c42856KOe.A00) || !C24750yX.areEqual(this.A02, c42856KOe.A02) || this.A01 != c42856KOe.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = ((((C18P.A05(this.A03) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A02)) * 31;
        Integer num = this.A01;
        return iA05 + C18Q.A03(num, JHP.A00(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiPlannerStepSnippetSectionContent(header=");
        sbA0k.append(this.A03);
        sbA0k.append(", currentStep=");
        sbA0k.append(this.A00);
        sbA0k.append(", totalSteps=");
        sbA0k.append(this.A02);
        sbA0k.append(", status=");
        Integer num = this.A01;
        return AbstractC22360AkL.A0t(num != null ? JHP.A00(num) : StrictModeDI.empty, sbA0k);
    }
}
