package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class P13 extends C0JW {
    public AbstractC26054CPx A00;
    public C34415GQg A01;
    public AbstractC26202CYj A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public List A07;
    public Map A08;
    public InterfaceC09800Mt A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P13) {
                P13 p13 = (P13) obj;
                if (this.A04 != p13.A04 || this.A05 != p13.A05 || this.A03 != p13.A03 || !C24750yX.areEqual(this.A06, p13.A06) || !C24750yX.areEqual(this.A00, p13.A00) || !C24750yX.areEqual(this.A07, p13.A07) || !C24750yX.areEqual(this.A09, p13.A09) || !C24750yX.areEqual(this.A02, p13.A02) || !C24750yX.areEqual(this.A01, p13.A01) || !C24750yX.areEqual(this.A08, p13.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A04;
        int iA03 = C18Q.A03(num, Q6Q.A00(num)) * 31;
        Integer num2 = this.A05;
        int iA0A = AbstractC36440HSv.A0A(num2, Q6R.A00(num2), iA03);
        Integer num3 = this.A03;
        int iA032 = AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A06, (iA0A + C18Q.A03(num3, QT0.A01(num3))) * 31)));
        InterfaceC09800Mt interfaceC09800Mt = this.A09;
        return C18N.A07(this.A08, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, (iA032 + (interfaceC09800Mt == null ? 0 : interfaceC09800Mt.hashCode())) * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OxEnrichedEvent(name=");
        Integer num = this.A04;
        sbA0k.append(num != null ? Q6Q.A00(num) : StrictModeDI.empty);
        sbA0k.append(", type=");
        Integer num2 = this.A05;
        sbA0k.append(num2 != null ? Q6R.A00(num2) : StrictModeDI.empty);
        sbA0k.append(C18M.A00(260));
        Integer num3 = this.A03;
        sbA0k.append(num3 != null ? QT0.A01(num3) : StrictModeDI.empty);
        sbA0k.append(", pointName=");
        sbA0k.append(this.A06);
        sbA0k.append(", pointType=");
        sbA0k.append(this.A00);
        sbA0k.append(", funnelType=");
        sbA0k.append(this.A07);
        sbA0k.append(", state=");
        sbA0k.append(this.A09);
        sbA0k.append(", appInfo=");
        sbA0k.append(this.A02);
        sbA0k.append(", utm=");
        sbA0k.append(this.A01);
        sbA0k.append(", extras=");
        return AnonymousClass001.A0a(this.A08, sbA0k);
    }
}
