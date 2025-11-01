package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPR extends C1H4 {
    public EnumC65342xb A00;
    public AbstractC40098J0m A01;
    public CharSequence A02;
    public Integer A03;
    public Integer A04;

    @NeverInline
    public IPR(EnumC65342xb enumC65342xb, CharSequence charSequence, Integer num, Integer num2) {
        C18Q.A0W(charSequence, num, num2);
        C39408IoY c39408IoY = C39408IoY.A00;
        this.A02 = charSequence;
        this.A04 = num;
        this.A03 = num2;
        this.A00 = enumC65342xb;
        this.A01 = c39408IoY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A02;
        Integer num = this.A04;
        Integer num2 = this.A03;
        C18P.A1I(num, num2);
        C42753KKa c42753KKa = new C42753KKa();
        c42753KKa.A01 = num;
        c42753KKa.A00 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new IQW(null, C29X.A02, this.A00, null, EnumC36706Hbu.TOP, c42753KKa, this.A01, charSequence, null, null, 0, 0, false);
    }
}
