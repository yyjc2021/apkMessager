package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.7Ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154837Ku extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass578 A01;

    public C154837Ku() {
        super("MigTextListItemLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass578 anonymousClass578 = this.A01;
        C24750yX.A0H(c41681s6, 0, anonymousClass578);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A28("android.view.View");
        anonymousClass273A00.A10(anonymousClass578.A01);
        anonymousClass273A00.A0y(anonymousClass578.A02);
        anonymousClass273A00.A0x(anonymousClass578.A00);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2q(anonymousClass578.A07);
        c2heA05.A2o(anonymousClass578.A05);
        c2heA05.A2n(anonymousClass578.A04);
        c2heA05.A2s(anonymousClass578.A08);
        c2heA05.A2p(anonymousClass578.A06);
        c2heA05.A2l(null);
        c2heA05.A0T();
        c2heA05.A01.A0E = AbstractC109225Ar.A00(C41681s6.A00(c41681s6));
        anonymousClass273A00.A2O(c2heA05);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
