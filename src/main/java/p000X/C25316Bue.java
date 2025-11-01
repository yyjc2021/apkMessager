package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bue, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25316Bue extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A03;

    public C25316Bue() {
        super("ProfileNullStateComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351896231) {
            ((C25316Bue) c89744Gn.A00.A01).A01.C13("close_button");
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2HE c2heA0o;
        FbUserSession fbUserSession = this.A00;
        User user = this.A03;
        MigColorScheme migColorScheme = this.A02;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
        anonymousClass273A01.A0q(100.0f);
        anonymousClass273A01.A0P();
        anonymousClass273A01.A11(12.0f);
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
        c195349JhA05.A2L("");
        c195349JhA05.A01.A04 = false;
        c195349JhA05.A2P(migColorScheme);
        AbstractC165607oQ.A1M(c195349JhA05);
        AbstractC22354AkF.A1H(c195349JhA05, c41681s6, C25316Bue.class, "ProfileNullStateComponent", -1351896231);
        anonymousClass273A01.A2P(c195349JhA05.A2N());
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0q(100.0f);
        c26uA01.A0b(100.0f);
        c26uA01.A0K();
        c26uA01.A2U();
        c26uA01.A1Q(AbstractC50172Iv.A05(AbstractC165627oS.A04(c41681s6.A0C), migColorScheme.AeB()));
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2V();
        anonymousClass273A012.A0q(100.0f);
        C53362Zm c53362ZmA06 = C53352Zl.A06(c41681s6);
        c53362ZmA06.A2P(fbUserSession);
        c53362ZmA06.A2R(ImmutableList.m411of((Object) user.A0n));
        c53362ZmA06.A01.A05 = AbstractC53282Ze.A00;
        c53362ZmA06.A2Q(migColorScheme);
        anonymousClass273A012.A2P(c53362ZmA06.A2N());
        c26uA01.A2O(anonymousClass273A012);
        Name name = user.A0a;
        if (AbstractC29281Ij.A0A(name.displayName)) {
            c2heA0o = null;
        } else {
            c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            AbstractC22356AkH.A1P(c2heA0o, name.displayName);
            c2heA0o.A2U();
            c2heA0o.A0I();
            c2heA0o.A0q(100.0f);
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2Q();
            c2heA0o.A1t(AnonymousClass277.ALL, 8.0f);
        }
        c26uA01.A2O(c2heA0o);
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o2.A2h(2132020907);
        c2heA0o2.A2p(migColorScheme);
        c2heA0o2.A2b();
        c2heA0o2.A2V();
        c2heA0o2.A0I();
        c2heA0o2.A0q(100.0f);
        c2heA0o2.A2Q();
        c2heA0o2.A1t(AnonymousClass277.ALL, 8.0f);
        c26uA01.A2O(c2heA0o2);
        C51762Ra c51762RaA05 = C2RZ.A05(c41681s6);
        c51762RaA05.A2P(0);
        c51762RaA05.A0q(100.0f);
        c51762RaA05.A0a(16.0f);
        c26uA01.A2O(c51762RaA05);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00, this.A03};
    }
}
