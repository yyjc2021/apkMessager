package p000X;

import android.graphics.drawable.RippleDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bv5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25343Bv5 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass577 A01;

    public C25343Bv5() {
        super("MigSwipeableListItemLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25536ByC c25536ByC = (C25536ByC) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        AnonymousClass577 anonymousClass577 = this.A01;
        String str = c25536ByC.A00;
        C18Q.A0W(fbUserSession, anonymousClass577, str);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(anonymousClass577.A04);
        while (c4ggA0e.hasNext()) {
            InterfaceC162277iT interfaceC162277iT = (InterfaceC162277iT) c4ggA0e.next();
            C109215Aq c109215AqA05 = C109205Ap.A05(c41681s6);
            c109215AqA05.A2P(fbUserSession);
            c109215AqA05.A2Q(interfaceC162277iT);
            builder.add((Object) c109215AqA05.A2N());
        }
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C4GG c4ggA0e2 = C18N.A0e(anonymousClass577.A05);
        while (c4ggA0e2.hasNext()) {
            InterfaceC162277iT interfaceC162277iT2 = (InterfaceC162277iT) c4ggA0e2.next();
            C109215Aq c109215AqA052 = C109205Ap.A05(c41681s6);
            c109215AqA052.A2P(fbUserSession);
            c109215AqA052.A2Q(interfaceC162277iT2);
            builder2.add((Object) c109215AqA052.A2N());
        }
        RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(0.0f, 0, anonymousClass577.A03.BCk());
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(anonymousClass577.A00);
        C58G c58gA2N = c58hA05.A2N();
        C27176Cq7 c27176Cq7 = new C27176Cq7(anonymousClass577, str);
        int i = C25179Brk.A0A;
        C27506CwL c27506CwL = anonymousClass577.A02;
        ImmutableList immutableListBuild = builder.build();
        ImmutableList immutableListBuild2 = builder2.build();
        C25179Brk c25179Brk = new C25179Brk();
        c25179Brk.A01 = c58gA2N;
        c25179Brk.A00 = rippleDrawableA03;
        c25179Brk.A03 = c27176Cq7;
        c25179Brk.A02 = c27506CwL;
        c25179Brk.A05 = immutableListBuild;
        c25179Brk.A06 = immutableListBuild2;
        c25179Brk.A04 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25179Brk;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25536ByC();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25536ByC) abstractC64162vT).A00 = C18O.A0e();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
