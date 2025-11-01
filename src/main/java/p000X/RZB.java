package p000X;

import java.time.DateTimeException;
import java.time.LocalTime;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZB implements InterfaceC56005Ru9, InterfaceC55773Rp8 {
    public Integer A00 = null;
    public Integer A01 = null;
    public SUA A05 = null;
    public Integer A02 = null;
    public Integer A04 = null;
    public Integer A03 = null;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (java.lang.Integer.valueOf(r2) != null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RKK A00() {
        int iIntValue;
        int iIntValue2;
        Integer num = this.A00;
        if (num == null) {
            Integer num2 = this.A01;
            if (num2 != null) {
                int iIntValue3 = num2.intValue();
                SUA sua = this.A05;
                if (sua != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    iIntValue = iIntValue3 + (sua != SUA.A03 ? 0 : 12);
                }
            }
            throw new C52322Pkd("Incomplete time: missing hour");
        }
        iIntValue = num.intValue();
        Integer num3 = this.A01;
        if (num3 != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = num3.intValue())) {
            throw AbstractC50864Ofz.A0p("Inconsistent hour and hour-of-am-pm: hour is ", ", but hour-of-am-pm is ", iIntValue, iIntValue2);
        }
        SUA sua2 = this.A05;
        if (sua2 != null) {
            if (C18O.A1W(sua2, SUA.A03) != (iIntValue >= 12)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Inconsistent hour and the AM/PM marker: hour is ");
                sbA0k.append(iIntValue);
                throw AnonymousClass002.A05(sua2, ", but the AM/PM marker is ", sbA0k);
            }
        }
        Integer num4 = this.A02;
        QVM.A00(num4, "minute");
        int iIntValue4 = num4.intValue();
        int iA03 = C18P.A03(this.A04);
        Integer num5 = this.A03;
        try {
            LocalTime localTimeOf = LocalTime.of(iIntValue, iIntValue4, iA03, num5 != null ? num5.intValue() : 0);
            AbstractC22357AkI.A1P(localTimeOf);
            RKK rkk = new RKK();
            rkk.A00 = localTimeOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return rkk;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // p000X.InterfaceC55773Rp8
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public RZB AIY() {
        Integer num = this.A00;
        Integer num2 = this.A01;
        SUA sua = this.A05;
        Integer num3 = this.A02;
        Integer num4 = this.A04;
        Integer num5 = this.A03;
        RZB rzb = new RZB();
        rzb.A00 = num;
        rzb.A01 = num2;
        rzb.A05 = sua;
        rzb.A02 = num3;
        rzb.A04 = num4;
        rzb.A03 = num5;
        return rzb;
    }

    @Override // p000X.InterfaceC56005Ru9
    public SUA AYl() {
        return this.A05;
    }

    @Override // p000X.InterfaceC56005Ru9
    public RKE Aph() {
        Integer num = this.A03;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        RKE rke = new RKE();
        rke.A01 = iIntValue;
        rke.A00 = 9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rke;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer Arv() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer Arw() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer B0d() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56005Ru9
    public Integer BCI() {
        return this.A04;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Cw9(SUA sua) {
        this.A05 = sua;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void CzJ(RKE rke) {
        this.A03 = rke != null ? Integer.valueOf(rke.A00(9)) : null;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Czp(Integer num) {
        this.A00 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void Czq(Integer num) {
        this.A01 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void D1P(Integer num) {
        this.A02 = num;
    }

    @Override // p000X.InterfaceC56005Ru9
    public void D4O(Integer num) {
        this.A04 = num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RZB)) {
            return false;
        }
        RZB rzb = (RZB) obj;
        return C24750yX.areEqual(this.A00, rzb.A00) && C24750yX.areEqual(this.A01, rzb.A01) && this.A05 == rzb.A05 && C24750yX.areEqual(this.A02, rzb.A02) && C24750yX.areEqual(this.A04, rzb.A04) && C24750yX.areEqual(this.A03, rzb.A03);
    }

    public int hashCode() {
        int iA03 = (C18P.A03(this.A00) * 31) + (C18P.A03(this.A01) * 31) + (AnonymousClass001.A03(this.A05) * 31) + (C18P.A03(this.A02) * 31) + (C18P.A03(this.A04) * 31);
        Integer num = this.A03;
        return iA03 + (num != null ? num.intValue() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String strA0F;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Object obj = this.A00;
        if (obj == null) {
            obj = "??";
        }
        sbA0k.append(obj);
        sbA0k.append(':');
        Object obj2 = this.A02;
        if (obj2 == null) {
            obj2 = "??";
        }
        sbA0k.append(obj2);
        sbA0k.append(':');
        Integer num = this.A04;
        sbA0k.append(num != null ? num : "??");
        sbA0k.append('.');
        Integer num2 = this.A03;
        if (num2 != null) {
            String strValueOf = String.valueOf(num2.intValue());
            strA0F = AbstractC18130li.A0F(strValueOf, 9 - strValueOf.length());
            if (strA0F == null) {
                strA0F = "???";
            }
        }
        return AnonymousClass001.A0e(strA0F, sbA0k);
    }
}
