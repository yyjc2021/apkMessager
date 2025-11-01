package p000X;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class JY5 {
    public final SimpleDateFormat A00 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    public final C1P1 A03 = new C1P1(20);
    public final C1P1 A02 = new C1P1(20);
    public final C1P1 A04 = new C1P1(20);
    public final C1P1 A01 = new C1P1(20);

    public final void A00(BT8 bt8, EnumC39827IvY enumC39827IvY) {
        C24750yX.A0I(enumC39827IvY, bt8);
        C1P1 c1p1 = this.A03;
        String str = this.A00.format(new Date());
        C24750yX.A0C(str);
        c1p1.A04(new BTP(bt8, enumC39827IvY, str));
    }

    public final void A01(BT8 bt8, EnumC39827IvY enumC39827IvY, Integer num) {
        C1P1 c1p1;
        AbstractC93764aE.A13(enumC39827IvY, num, bt8);
        switch (enumC39827IvY.ordinal()) {
            case 3:
                c1p1 = this.A02;
                break;
            case 4:
                c1p1 = this.A04;
                break;
            default:
                c1p1 = this.A01;
                break;
        }
        String str = this.A00.format(new Date());
        C24750yX.A0C(str);
        c1p1.A04(new BTP(bt8, num, str));
    }
}
