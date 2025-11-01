package p000X;

import java.time.DateTimeException;
import java.time.ZoneOffset;

/* loaded from: classes10.dex */
public final class RZC implements InterfaceC55981Rth, InterfaceC55773Rp8 {
    public Boolean A00 = null;
    public Integer A03 = null;
    public Integer A01 = null;
    public Integer A02 = null;

    public final C53737Qa3 A00() {
        int i = C18O.A1Y(this.A00, true) ? -1 : 1;
        Integer num = this.A03;
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() * i) : null;
        Integer num2 = this.A01;
        Integer numValueOf2 = num2 != null ? Integer.valueOf(num2.intValue() * i) : null;
        Integer num3 = this.A02;
        Integer numValueOf3 = num3 != null ? Integer.valueOf(num3.intValue() * i) : null;
        try {
            if (numValueOf != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds = ZoneOffset.ofHoursMinutesSeconds(numValueOf.intValue(), numValueOf2 != null ? numValueOf2.intValue() : 0, numValueOf3 != null ? numValueOf3.intValue() : 0);
                C24750yX.A0C(zoneOffsetOfHoursMinutesSeconds);
                return new C53737Qa3(zoneOffsetOfHoursMinutesSeconds);
            }
            if (numValueOf2 == null) {
                ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(numValueOf3 != null ? numValueOf3.intValue() : 0);
                C24750yX.A0C(zoneOffsetOfTotalSeconds);
                return new C53737Qa3(zoneOffsetOfTotalSeconds);
            }
            int iIntValue = numValueOf2.intValue();
            ZoneOffset zoneOffsetOfHoursMinutesSeconds2 = ZoneOffset.ofHoursMinutesSeconds(iIntValue / 60, iIntValue % 60, numValueOf3 != null ? numValueOf3.intValue() : 0);
            C24750yX.A0C(zoneOffsetOfHoursMinutesSeconds2);
            return new C53737Qa3(zoneOffsetOfHoursMinutesSeconds2);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // p000X.InterfaceC55773Rp8
    public /* bridge */ /* synthetic */ Object AIY() {
        Boolean bool = this.A00;
        Integer num = this.A03;
        Integer num2 = this.A01;
        Integer num3 = this.A02;
        RZC rzc = new RZC();
        rzc.A00 = bool;
        rzc.A03 = num;
        rzc.A01 = num2;
        rzc.A02 = num3;
        return rzc;
    }

    @Override // p000X.InterfaceC55981Rth
    public Integer B0e() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55981Rth
    public Integer BCU() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55981Rth
    public Integer BKQ() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55981Rth
    public Boolean BZa() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55981Rth
    public void D1Q(Integer num) {
        this.A01 = num;
    }

    @Override // p000X.InterfaceC55981Rth
    public void D1k(Boolean bool) {
        this.A00 = bool;
    }

    @Override // p000X.InterfaceC55981Rth
    public void D4P(Integer num) {
        this.A02 = num;
    }

    @Override // p000X.InterfaceC55981Rth
    public void D5g(Integer num) {
        this.A03 = num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RZC)) {
            return false;
        }
        RZC rzc = (RZC) obj;
        return C24750yX.areEqual(this.A00, rzc.A00) && C24750yX.areEqual(this.A03, rzc.A03) && C24750yX.areEqual(this.A01, rzc.A01) && C24750yX.areEqual(this.A02, rzc.A02);
    }

    public int hashCode() {
        int iA03 = AnonymousClass001.A03(this.A00) + AnonymousClass001.A03(this.A03) + AnonymousClass001.A03(this.A01);
        Integer num = this.A02;
        return iA03 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Boolean bool = this.A00;
        sbA0k.append(bool != null ? bool.booleanValue() ? "-" : "+" : " ");
        Object obj = this.A03;
        if (obj == null) {
            obj = "??";
        }
        sbA0k.append(obj);
        sbA0k.append(':');
        Object obj2 = this.A01;
        if (obj2 == null) {
            obj2 = "??";
        }
        sbA0k.append(obj2);
        sbA0k.append(':');
        Object obj3 = this.A02;
        return AnonymousClass001.A0b(obj3 != null ? obj3 : "??", sbA0k);
    }
}
