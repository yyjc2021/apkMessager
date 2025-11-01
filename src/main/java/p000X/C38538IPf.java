package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.IPf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38538IPf extends C1H4 {
    public final CallerContext A00;
    public final InterfaceC44242KtO A01;
    public final JWT A02;
    public final Integer A03;
    public final Integer A04;
    public final boolean A05;

    public C38538IPf(CallerContext callerContext, InterfaceC44242KtO interfaceC44242KtO, JWT jwt, Integer num, Integer num2) {
        C24750yX.A0G(num, 4);
        AbstractC165637oT.A1O(num2, callerContext);
        this.A02 = jwt;
        this.A03 = num;
        this.A01 = interfaceC44242KtO;
        this.A05 = true;
        this.A04 = num2;
        this.A00 = callerContext;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC39863Iw8 enumC39863Iw8;
        Integer num;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C37927I0x c37927I0x = new C37927I0x(c41681s6A0N);
        c37927I0x.A03 = this.A02.A00();
        int iIntValue = this.A03.intValue();
        if (iIntValue == 0) {
            enumC39863Iw8 = EnumC39863Iw8.A02;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            enumC39863Iw8 = EnumC39863Iw8.A03;
        }
        c37927I0x.A01 = enumC39863Iw8;
        InterfaceC44242KtO interfaceC44242KtO = this.A01;
        if (interfaceC44242KtO != null) {
            c37927I0x.A00 = interfaceC44242KtO.BS8(c41681s6A0N);
        }
        c37927I0x.A05 = Boolean.valueOf(this.A05);
        int iIntValue2 = this.A04.intValue();
        if (iIntValue2 == 0) {
            num = C0RG.A00;
        } else {
            if (iIntValue2 != 1) {
                throw C18N.A16();
            }
            num = C0RG.A01;
        }
        C24750yX.A0G(num, 0);
        c37927I0x.A06 = num;
        c37927I0x.A0c(null);
        return c37927I0x.A0T(this.A00);
    }
}
