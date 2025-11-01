package p000X;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes8.dex */
public final class JX7 {
    public final SimpleDateFormat A00 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    public final C1P1 A02 = new C1P1(20);
    public final Set A05 = AbstractC165607oQ.A1B();
    public final C1P1 A03 = new C1P1(20);
    public final Set A06 = AbstractC165607oQ.A1B();
    public final C1P1 A01 = new C1P1(20);
    public final Set A04 = AbstractC165607oQ.A1B();

    public final void A00(EnumC39757IuQ enumC39757IuQ, UUID uuid, int i, int i2) {
        C1P1 c1p1;
        Set set;
        if (i == 0) {
            c1p1 = this.A02;
            set = this.A05;
        } else if (i == 1) {
            c1p1 = this.A03;
            set = this.A06;
        } else {
            if (i != 2) {
                return;
            }
            c1p1 = this.A01;
            set = this.A04;
        }
        String str = this.A00.format(new Date());
        C24750yX.A0C(str);
        c1p1.A04(new IFF(enumC39757IuQ, str, uuid, i2));
        if (enumC39757IuQ.ordinal() != 0) {
            set.remove(uuid);
        } else {
            set.add(uuid);
        }
    }
}
