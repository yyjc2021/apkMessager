package p000X;

import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZ7 implements InterfaceC55980Rtg, InterfaceC55773Rp8 {
    public Integer A03 = null;
    public Integer A02 = null;
    public Integer A00 = null;
    public Integer A01 = null;

    public final RKJ A00() {
        Integer num = this.A03;
        QVM.A00(num, "year");
        int iIntValue = num.intValue();
        Integer num2 = this.A02;
        QVM.A00(num2, "monthNumber");
        int iIntValue2 = num2.intValue();
        Integer num3 = this.A00;
        QVM.A00(num3, "dayOfMonth");
        try {
            LocalDate localDateOf = LocalDate.of(iIntValue, iIntValue2, num3.intValue());
            C24750yX.A0F(localDateOf);
            C24750yX.A0G(localDateOf, 1);
            RKJ rkj = new RKJ();
            rkj.A00 = localDateOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Integer num4 = this.A01;
            if (num4 != null) {
                int iIntValue3 = num4.intValue();
                DayOfWeek dayOfWeek = localDateOf.getDayOfWeek();
                C24750yX.A0C(dayOfWeek);
                if (iIntValue3 != dayOfWeek.ordinal() + 1) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Can not create a LocalDate from the given input: the day of week is ");
                    if (1 > iIntValue3 || iIntValue3 >= 8) {
                        throw AbstractC10760Rg.A03("Expected ISO day-of-week number in 1..7, got ", iIntValue3);
                    }
                    sbA0k.append(QCR.A00.get(iIntValue3 - 1));
                    sbA0k.append(" but the date is ");
                    sbA0k.append(rkj);
                    sbA0k.append(", which is a ");
                    DayOfWeek dayOfWeek2 = rkj.A00.getDayOfWeek();
                    C24750yX.A0C(dayOfWeek2);
                    String strA0b = AnonymousClass001.A0b(dayOfWeek2, sbA0k);
                    C24750yX.A0G(strA0b, 1);
                    throw new C52322Pkd(strA0b);
                }
            }
            return rkj;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // p000X.InterfaceC55773Rp8
    /* renamed from: A01 */
    public RZ7 AIY() {
        Integer num = this.A03;
        Integer num2 = this.A02;
        Integer num3 = this.A00;
        Integer num4 = this.A01;
        RZ7 rz7 = new RZ7();
        rz7.A03 = num;
        rz7.A02 = num2;
        rz7.A00 = num3;
        rz7.A01 = num4;
        return rz7;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer Aik() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer Aub() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer B17() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55980Rtg
    public Integer BPZ() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void CyH(Integer num) {
        this.A00 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D0S(Integer num) {
        this.A01 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D1T(Integer num) {
        this.A02 = num;
    }

    @Override // p000X.InterfaceC55980Rtg
    public void D6w(Integer num) {
        this.A03 = num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RZ7)) {
            return false;
        }
        RZ7 rz7 = (RZ7) obj;
        return C24750yX.areEqual(this.A03, rz7.A03) && C24750yX.areEqual(this.A02, rz7.A02) && C24750yX.areEqual(this.A00, rz7.A00) && C24750yX.areEqual(this.A01, rz7.A01);
    }

    public int hashCode() {
        int iA03 = (AnonymousClass001.A03(this.A03) * 31) + (AnonymousClass001.A03(this.A02) * 31) + (AnonymousClass001.A03(this.A00) * 31);
        Integer num = this.A01;
        return iA03 + ((num != null ? num.hashCode() : 0) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Object obj = this.A03;
        if (obj == null) {
            obj = "??";
        }
        sbA0k.append(obj);
        sbA0k.append('-');
        Object obj2 = this.A02;
        if (obj2 == null) {
            obj2 = "??";
        }
        sbA0k.append(obj2);
        sbA0k.append('-');
        Object obj3 = this.A00;
        if (obj3 == null) {
            obj3 = "??";
        }
        sbA0k.append(obj3);
        sbA0k.append(" (day of week is ");
        Object obj4 = this.A01;
        return AnonymousClass001.A0a(obj4 != null ? obj4 : "??", sbA0k);
    }
}
