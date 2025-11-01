package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IPY extends C1H4 {
    public final C29X A00;
    public final EnumC40029Iyt A01;
    public final CharSequence A02;
    public final Function0 A03;
    public final boolean A04;

    public IPY(C29X c29x, EnumC40029Iyt enumC40029Iyt, CharSequence charSequence, Function0 function0, boolean z) {
        C18O.A1N(charSequence, 1, function0);
        this.A02 = charSequence;
        this.A00 = c29x;
        this.A04 = z;
        this.A01 = enumC40029Iyt;
        this.A03 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A02;
        Integer num = C0RG.A01;
        Integer num2 = C0RG.A00;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0W;
        boolean z = this.A04;
        Function0 function0 = this.A03;
        C29X c29x = this.A00;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0C, 0, AbstractC42038JuL.A05(c479229a, this.A01));
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61682qxA0s);
        Integer numA0n = AbstractC36436HSr.A0n();
        return new C38563IQe(null, c29xA0d, null, null, null, enumC40024Iyo, enumC40028Iys, charSequence, num, num2, num2, numA0n, numA0n, function0, z);
    }
}
