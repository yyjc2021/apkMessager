package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IPr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38550IPr extends C1H4 {
    public final C29X A00;
    public final EnumC40033Iyx A01;
    public final CharSequence A02;
    public final Integer A03;
    public final Function0 A04;
    public final boolean A05;

    public C38550IPr(C29X c29x, EnumC40033Iyx enumC40033Iyx, CharSequence charSequence, Integer num, Function0 function0) {
        boolean zA1Z = AbstractC22357AkI.A1Z(num);
        this.A02 = charSequence;
        this.A03 = num;
        this.A05 = zA1Z;
        this.A04 = function0;
        this.A01 = enumC40033Iyx;
        this.A00 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CharSequence charSequence = this.A02;
        Integer num = this.A03;
        EnumC40033Iyx enumC40033Iyx = this.A01;
        C24750yX.A0G(num, 1);
        KKU kku = new KKU();
        kku.A01 = num;
        kku.A00 = enumC40033Iyx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Function0 function0 = this.A04;
        boolean z = this.A05;
        C29X c29x = this.A00;
        if (c29x == null) {
            c29x = null;
        }
        return new IR0(c29x, kku, charSequence, charSequence, function0, z, false);
    }
}
