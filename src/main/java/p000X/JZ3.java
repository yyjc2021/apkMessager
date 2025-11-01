package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class JZ3 {
    public final Integer A00;
    public final String A01;
    public final List A02;

    public JZ3(Integer num, String str, List list) {
        this.A01 = str;
        this.A02 = list;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ3) {
                JZ3 jz3 = (JZ3) obj;
                if (!C24750yX.areEqual(this.A01, jz3.A01) || !C24750yX.areEqual(this.A02, jz3.A02) || this.A00 != jz3.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A02, C18P.A05(this.A01) * 31);
        Integer num = this.A00;
        return iA03 + C18Q.A03(num, JHP.A00(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiPlannerStepSectionContent(header=");
        sbA0k.append(this.A01);
        sbA0k.append(", instructions=");
        sbA0k.append(this.A02);
        sbA0k.append(", status=");
        return AbstractC22360AkL.A0t(JHP.A00(this.A00), sbA0k);
    }
}
