package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQG extends C1H4 {
    public final EnumC40077Izr A00;
    public final EnumC40077Izr A01;
    public final EnumC40078Izs A02;
    public final EnumC40080Izu A03;
    public final C29X A04;
    public final Integer A05;
    public final String A06;
    public final Function0 A07;
    public final boolean A08;

    public IQG(EnumC40077Izr enumC40077Izr, EnumC40077Izr enumC40077Izr2, EnumC40078Izs enumC40078Izs, EnumC40080Izu enumC40080Izu, C29X c29x, Integer num, String str, Function0 function0, boolean z) {
        C18Q.A0W(enumC40077Izr, enumC40080Izu, num);
        C24750yX.A0G(str, 7);
        this.A00 = enumC40077Izr;
        this.A03 = enumC40080Izu;
        this.A05 = num;
        this.A02 = enumC40078Izs;
        this.A01 = enumC40077Izr2;
        this.A08 = z;
        this.A06 = str;
        this.A07 = function0;
        this.A04 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA01;
        C29X c29x;
        C29X c29xA00;
        S2E s2e;
        C29X c29x2 = this.A04;
        long jA05 = AbstractC165617oR.A05();
        if (c29x2 != null) {
            c29xA01 = C29X.A02;
            c29x = c29xA01;
            c29xA00 = C80U.A00(null, C0RG.A1G, jA05);
        } else {
            c29x2 = new C29X(null, null);
            c29xA01 = C29X.A02;
            c29x = c29xA01;
            c29xA00 = C80U.A00(null, C0RG.A1G, jA05);
        }
        C29X c29xA002 = c29x2.A00(c29xA00);
        boolean z = this.A08;
        C29X c29xA003 = c29xA002.A00(AbstractC22362AkN.A0g(null, C0RG.A0F, z));
        String str = this.A06;
        if (str != null) {
            c29xA01 = C61692qy.A01(null, C0RG.A0N, str, 0);
        }
        C29X c29xA004 = c29xA003.A00(c29xA01);
        Integer num = C0RG.A01;
        C29X c29xA005 = c29xA004.A00(C61692qy.A01(null, num, "android.widget.Button", 0));
        C29X c29xA006 = new C29X(null, null).A00(AbstractC120875mq.A00(c29x, z ? 1.0f : 0.3f));
        Function0 function0 = this.A07;
        if (function0 == null || !z) {
            c29xA006 = c29xA005.A00(c29xA006);
        }
        EnumC40077Izr enumC40077Izr = this.A00;
        EnumC40080Izu enumC40080Izu = this.A03;
        EnumC40078Izs enumC40078Izs = this.A02;
        int iIntValue = this.A05.intValue();
        if (iIntValue == 0) {
            s2e = S2E.A2C;
        } else if (iIntValue == 1) {
            s2e = S2E.A2n;
        } else if (iIntValue == 2) {
            s2e = S2E.A1n;
        } else if (iIntValue == 3) {
            s2e = S2E.A15;
        } else {
            if (iIntValue != 4) {
                throw C18N.A16();
            }
            s2e = S2E.A2E;
        }
        C38541IPi c38541IPi = new C38541IPi(enumC40077Izr, this.A01, enumC40078Izs, enumC40080Izu, s2e, c29xA006);
        if (function0 == null || !z) {
            return c38541IPi;
        }
        Integer num2 = C0RG.A00;
        Integer num3 = C0RG.A0N;
        AbstractC93764aE.A0k(2, num2, num3, num);
        IN2 in2 = new IN2();
        in2.A00 = c38541IPi;
        in2.A03 = num2;
        in2.A04 = num3;
        in2.A02 = num;
        in2.A05 = function0;
        in2.A01 = c29xA005;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return in2;
    }
}
