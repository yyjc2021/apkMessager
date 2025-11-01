package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;

/* renamed from: X.INp */
/* loaded from: classes8.dex */
public final class C38496INp extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Typeface A04;
    public AbstractC89334Eq A05;
    public FbUserSession A06;
    public C29X A07;
    public JNQ A08;
    public JNR A09;
    public ImmutableList A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L));
        C41681s6 c41681s6 = c479229a.A06;
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        IXP ixp = new IXP();
        ixp.A05 = this.A06;
        ixp.A06 = this.A08;
        ixp.A08 = this.A0A;
        ixp.A07 = this.A09;
        ixp.A03 = this.A03;
        ixp.A04 = this.A04;
        ixp.A00 = this.A00;
        ixp.A01 = this.A01;
        ixp.A02 = this.A02;
        c2SdA05.A2W(ixp);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A01 = ((AbstractC88894Cm) c2SdA05).A02.A05(C01882._name_removed__res_0x7f19000d);
        c2SdA05.A2a(true);
        c2sv.A0W = false;
        c2sv.A02 = 0;
        c2sv.A06 = 0;
        c2sv.A07 = 0;
        c2sv.A00 = 0;
        c2SdA05.A2R(this.A05);
        c2SdA05.A2A("ReactionListItemRecyclerList");
        AbstractC49322Fi.A00(c2SdA05, this.A07);
        return AbstractC22352AkD.A0V(c2SdA05.A2N(), null, c03rArrA1b);
    }
}
