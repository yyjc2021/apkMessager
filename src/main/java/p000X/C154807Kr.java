package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.7Kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154807Kr extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1085458a A01;

    public C154807Kr() {
        super("PollVotingTitleSeparatorComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1085458a c1085458a = this.A01;
        C24750yX.A0H(c41681s6, 0, c1085458a);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2o(C29T.A0A);
        c2heA05.A2V();
        c2heA05.A2q(c1085458a.A01);
        c2heA05.A2p(c1085458a.A00);
        AbstractC93744aC.A1E(c2heA05, EnumC45451zD.A03);
        c2heA05.A0w(EnumC45451zD.A07.A00());
        c2heA05.A0K();
        anonymousClass273A00.A2O(c2heA05);
        anonymousClass273A00.A0w(EnumC45451zD.A04.A00());
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
