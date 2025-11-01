package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.IKg */
/* loaded from: classes8.dex */
public final class C38409IKg extends C1H4 {
    public C89744Gn A00;
    public boolean A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(AbstractC41929Jru.A01(C41681s6.A00(AbstractC165617oR.A0I(c479229a))));
        C37929I0z c37929I0z = new C37929I0z(c41681s6A0L);
        Integer numValueOf = Integer.valueOf(C01892.facebook_null_states_null_state_wifi_slash_132__dark);
        C40124J1n c40124J1n = new C40124J1n();
        c40124J1n.A00 = numValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37929I0z.A03 = c40124J1n;
        c37929I0z.A01 = EnumC39944IxR.A03;
        I0P i0p = new I0P(c41681s6A0L);
        i0p.A0q(2132022359);
        i0p.A06 = this.A00;
        ((I1C) i0p).A03 = EnumC39945IxS.A04;
        ((I1C) i0p).A02 = EnumC39935IxI.A02;
        ((I1C) i0p).A04 = EnumC39912Iwv.A02;
        C40123J1m c40123J1m = new C40123J1m();
        c40123J1m.A00 = i0p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37929I0z.A02 = c40123J1m;
        c37929I0z.A08 = c37929I0z.A09.A0C(2132035248);
        if (this.A01) {
            c37929I0z.A00 = EnumC39936IxJ.A04;
        }
        C1GB c1gbA0T = c37929I0z.A0T(CallerContext.A0B("FbShortsEndOfFeedErrorComponent"));
        if (c1gbA0T != null) {
            return c1gbA0T;
        }
        throw AnonymousClass001.A0O();
    }
}
