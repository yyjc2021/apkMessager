package p000X;

import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMC extends C1H4 {
    public FKJ A00;
    public String A01;
    public String A02;
    public Function3 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IFZ ifz;
        SY2 sy2;
        C24750yX.A0G(c479229a, 0);
        EnumC39951IxY enumC39951IxY = EnumC39951IxY.A02;
        I0a i0a = I0a.A00;
        String str = this.A01;
        FKJ fkj = this.A00;
        if (fkj == null) {
            ifz = null;
        } else {
            int iOrdinal = fkj.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    sy2 = SY2.A96;
                }
                ifz = null;
            } else {
                sy2 = SY2.ABz;
            }
            ifz = new IFZ();
            ifz.A00 = sy2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return new C38537IPe(ifz, i0a, enumC39951IxY, null, new JWS(str, new C43769Kkr(this, 10)), str);
    }
}
