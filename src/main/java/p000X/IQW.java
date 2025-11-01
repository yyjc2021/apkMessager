package p000X;

import android.text.TextUtils;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQW extends C1H4 {
    public final int A00;
    public final int A01;
    public final TextUtils.TruncateAt A02;
    public final EnumC65342xb A03;
    public final EnumC36706Hbu A04;
    public final AbstractC40098J0m A05;
    public final CharSequence A06;
    public final Integer A07;
    public final C29X A08;
    public final InterfaceC44335Kuv A09;
    public final InterfaceC44798L6c A0A;
    public final CharSequence A0B;
    public final boolean A0C;

    public IQW(TextUtils.TruncateAt truncateAt, C29X c29x, EnumC65342xb enumC65342xb, InterfaceC44335Kuv interfaceC44335Kuv, EnumC36706Hbu enumC36706Hbu, InterfaceC44798L6c interfaceC44798L6c, AbstractC40098J0m abstractC40098J0m, CharSequence charSequence, CharSequence charSequence2, Integer num, int i, int i2, boolean z) {
        C18Q.A0W(charSequence, interfaceC44798L6c, abstractC40098J0m);
        C24750yX.A0G(enumC65342xb, 6);
        this.A0B = charSequence;
        this.A0A = interfaceC44798L6c;
        this.A05 = abstractC40098J0m;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = enumC65342xb;
        this.A04 = enumC36706Hbu;
        this.A06 = charSequence2;
        this.A02 = truncateAt;
        this.A07 = num;
        this.A08 = c29x;
        this.A0C = z;
        this.A09 = interfaceC44335Kuv;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA04 = AbstractC41986JtH.A04(c479229a, this.A0A);
        C36662HbB c36662HbB = (C36662HbB) C2J4.A00(c479229a, new HU8(29, objA04, c479229a, this), new Object[]{objA04, this.A05, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A03, this.A04, this.A06});
        CharSequence charSequence = this.A0B;
        C29X c29x = this.A08;
        boolean z = this.A0C;
        InterfaceC44335Kuv interfaceC44335Kuv = this.A09;
        C24750yX.A0G(charSequence, 1);
        C38592IRj c38592IRj = new C38592IRj();
        c38592IRj.A04 = charSequence;
        c38592IRj.A02 = c36662HbB;
        c38592IRj.A00 = c29x;
        c38592IRj.A03 = interfaceC44335Kuv;
        c38592IRj.A01 = null;
        c38592IRj.A05 = true;
        c38592IRj.A06 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38592IRj;
    }
}
