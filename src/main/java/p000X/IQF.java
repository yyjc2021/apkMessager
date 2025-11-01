package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQF extends C1H4 {
    public final EnumC40080Izu A00;
    public final C40928JYi A01;
    public final JGJ A02;
    public final CharSequence A03;
    public final Integer A04;
    public final Integer A05;
    public final Integer A06;
    public final Function0 A07;
    public final boolean A08;

    public IQF(EnumC40080Izu enumC40080Izu, C40928JYi c40928JYi, JGJ jgj, CharSequence charSequence, Integer num, Integer num2, Integer num3, Function0 function0, boolean z) {
        AbstractC93764aE.A0k(2, num, num2, num3);
        this.A03 = charSequence;
        this.A04 = num;
        this.A05 = num2;
        this.A06 = num3;
        this.A00 = enumC40080Izu;
        this.A02 = jgj;
        this.A08 = z;
        this.A07 = function0;
        this.A01 = c40928JYi;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        JGJ jgj = this.A02;
        boolean z = jgj instanceof C39389IoF;
        CharSequence charSequence = z ? ((C39389IoF) jgj).A00 : this.A03;
        CharSequence charSequence2 = this.A03;
        Integer num = this.A04;
        Integer num2 = this.A05;
        Integer num3 = this.A06;
        EnumC40080Izu enumC40080Izu = this.A00;
        C40928JYi c40928JYi = this.A01;
        C18Q.A0W(num, num2, num3);
        C24750yX.A0G(enumC40080Izu, 5);
        KKV kkv = new KKV();
        kkv.A02 = num;
        kkv.A03 = num2;
        kkv.A04 = num3;
        kkv.A00 = enumC40080Izu;
        kkv.A01 = c40928JYi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new IR0(C29X.A02, kkv, charSequence2, charSequence, this.A07, this.A08, z);
    }
}
