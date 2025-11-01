package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IN5 extends C1H4 {
    public C36894Hf4 A00;
    public InterfaceC44800L6e A01;
    public CharSequence A02;
    public Integer A03;
    public Function0 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC39844Ivp enumC39844Ivp;
        C24750yX.A0G(c479229a, 0);
        InterfaceC44800L6e interfaceC44800L6e = this.A01;
        boolean z = interfaceC44800L6e instanceof KKP;
        InterfaceC44800L6e interfaceC44800L6e2 = interfaceC44800L6e;
        if (z) {
            KKP kkp = (KKP) interfaceC44800L6e;
            interfaceC44800L6e2 = interfaceC44800L6e;
            if (kkp.A01 == null) {
                String strA09 = AbstractC480029j.A09(c479229a, this.A02, 2132033982);
                Integer num = kkp.A00;
                Function0 function0 = kkp.A02;
                KKP kkp2 = new KKP();
                kkp2.A00 = num;
                kkp2.A02 = function0;
                kkp2.A01 = strA09;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44800L6e2 = kkp2;
            }
        }
        boolean z2 = this.A05;
        C50368OOe c50368OOe = !z2 ? null : new C50368OOe(this, 47);
        CharSequence charSequence = this.A02;
        int iIntValue = this.A03.intValue();
        if (iIntValue == 0) {
            enumC39844Ivp = EnumC39844Ivp.A07;
        } else if (iIntValue == 1) {
            enumC39844Ivp = EnumC39844Ivp.A0A;
        } else if (iIntValue == 2) {
            enumC39844Ivp = EnumC39844Ivp.A0C;
        } else {
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            enumC39844Ivp = EnumC39844Ivp.A08;
        }
        C42761KKi c42761KKi = new C42761KKi();
        c42761KKi.A00 = 1;
        c42761KKi.A01 = interfaceC44800L6e2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C36894Hf4 c36894Hf4 = this.A00;
        Function0 function02 = this.A04;
        C29Y c29y = C29X.A02;
        C18O.A1M(c36894Hf4, 2, "");
        IRL irl = new IRL();
        irl.A07 = charSequence;
        irl.A02 = c36894Hf4;
        irl.A04 = c42761KKi;
        irl.A06 = "";
        irl.A05 = enumC39844Ivp;
        irl.A03 = null;
        irl.A00 = null;
        irl.A0C = z2;
        irl.A0B = null;
        irl.A09 = function02;
        irl.A0A = null;
        irl.A08 = c50368OOe;
        irl.A01 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return irl;
    }
}
