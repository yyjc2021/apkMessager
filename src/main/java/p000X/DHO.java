package p000X;

import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes6.dex */
public final class DHO implements InterfaceC60101U7x {

    /* renamed from: $t */
    public final int f1214$t;
    public final Object A00;

    public DHO(HTZ htz, int i) {
        this.f1214$t = i;
        this.A00 = htz;
    }

    @Override // p000X.InterfaceC60101U7x
    public /* bridge */ /* synthetic */ void CwG(C36443HSz c36443HSz, Object obj) {
        String strValueOf;
        switch (this.f1214$t) {
            case 0:
                c36443HSz.A02(this.A00);
                c36443HSz.A03(((C27033Cnj) obj).A00);
                return;
            case 1:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                boolean zA0Q = C24750yX.A0Q(0, c36443HSz, c27484Cvt);
                c36443HSz.A04(this.A00, 0);
                c36443HSz.A04(c27484Cvt.A00(), zA0Q ? 1 : 0);
                return;
            case 2:
                C27031Cnh c27031Cnh = (C27031Cnh) obj;
                boolean zA0Q2 = C24750yX.A0Q(0, c36443HSz, c27031Cnh);
                Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                calendar.setTime(c27031Cnh.A00);
                c36443HSz.A04(this.A00, 0);
                c36443HSz.A04(String.valueOf(calendar.get(5)), zA0Q2 ? 1 : 0);
                c36443HSz.A04(String.valueOf(calendar.get(2) + 1), 2);
                strValueOf = String.valueOf(calendar.get(zA0Q2 ? 1 : 0));
                break;
            default:
                C27250CrO c27250CrO = (C27250CrO) obj;
                boolean zA0Q3 = C24750yX.A0Q(0, c36443HSz, c27250CrO);
                c36443HSz.A04(this.A00, 0);
                c36443HSz.A04(c27250CrO.A02, zA0Q3 ? 1 : 0);
                c36443HSz.A04(c27250CrO.A00, 2);
                strValueOf = c27250CrO.A01;
                break;
        }
        c36443HSz.A04(strValueOf, 3);
    }
}
