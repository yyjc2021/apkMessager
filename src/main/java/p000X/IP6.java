package p000X;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IP6 extends C1H4 {
    public final JA9 A00;
    public final Function0 A01;
    public final Function0 A02;
    public final Integer A03;

    public IP6(JA9 ja9, Integer num, Function0 function0, Function0 function02) {
        AbstractC93764aE.A0k(2, num, function0, function02);
        this.A00 = ja9;
        this.A03 = num;
        this.A01 = function0;
        this.A02 = function02;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        JA9 ja9 = this.A00;
        String str = ja9.A00;
        Uri uriA0F = AbstractC93734aB.A0F(ja9.A01);
        Integer num = C0RG.A00;
        Integer num2 = this.A03;
        C24750yX.A0J(num, num2);
        KKL kkl = new KKL();
        kkl.A00 = uriA0F;
        kkl.A02 = num;
        kkl.A01 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC40077Izr enumC40077Izr = EnumC40077Izr.A09;
        EnumC40080Izu enumC40080Izu = EnumC40080Izu.FILLED;
        EnumC40078Izs enumC40078Izs = EnumC40078Izs.SIZE_16;
        S2E s2e = S2E.A2n;
        C42762KKj c42762KKj = new C42762KKj();
        c42762KKj.A00 = enumC40077Izr;
        c42762KKj.A02 = enumC40080Izu;
        c42762KKj.A01 = enumC40078Izs;
        c42762KKj.A03 = s2e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HUP hupA00 = HUP.A00(c479229a, this, 33);
        IN1 in1 = new IN1();
        in1.A03 = str;
        in1.A04 = null;
        in1.A02 = kkl;
        in1.A01 = c42762KKj;
        in1.A05 = hupA00;
        in1.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return in1;
    }
}
