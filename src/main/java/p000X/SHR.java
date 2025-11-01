package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class SHR extends C0JW {
    public C195009Hp A00;
    public HTZ A01;
    public HTZ A02;
    public HTZ A03;
    public Integer A04;
    public String A05;
    public List A06;
    public boolean A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SHR) {
                SHR shr = (SHR) obj;
                if (!C24750yX.areEqual(this.A05, shr.A05) || !C24750yX.areEqual(this.A03, shr.A03) || this.A04 != shr.A04 || this.A07 != shr.A07 || this.A08 != shr.A08 || !C24750yX.areEqual(this.A01, shr.A01) || !C24750yX.areEqual(this.A02, shr.A02) || !C24750yX.areEqual(this.A00, shr.A00) || !C24750yX.areEqual(this.A06, shr.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = ((C18P.A05(this.A05) * 31) + AnonymousClass001.A00(this.A03)) * 31;
        int iIntValue = this.A04.intValue();
        return (((((((AbstractC56782gY.A01(AbstractC56782gY.A01((iA05 + (1 != iIntValue ? "CENTER" : "LEFT_ALIGN").hashCode() + iIntValue) * 31, this.A07), this.A08) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A06)) * 31;
    }
}
