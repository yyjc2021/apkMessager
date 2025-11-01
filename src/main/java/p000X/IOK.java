package p000X;

import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class IOK extends C1H4 {
    public static final CallerContext A01 = CallerContext.A0B("FDSListHeaderWithActionButtonComponentSpec");
    public CharSequence A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C37927I0x c37927I0x = new C37927I0x(AbstractC22352AkD.A0N(c479229a));
        CharSequence charSequence = this.A00;
        C24750yX.A0G(charSequence, 0);
        c37927I0x.A03.A02 = charSequence;
        c37927I0x.A07 = true;
        c37927I0x.A0e(AnonymousClass277.BOTTOM, 8.0f);
        c37927I0x.A0e(AnonymousClass277.START, 12.0f);
        c37927I0x.A01 = EnumC39863Iw8.A03;
        C1GB c1gbA0T = c37927I0x.A0T(A01);
        if (c1gbA0T != null) {
            return c1gbA0T;
        }
        throw AnonymousClass001.A0O();
    }
}
