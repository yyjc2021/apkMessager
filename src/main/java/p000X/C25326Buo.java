package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Buo */
/* loaded from: classes6.dex */
public final class C25326Buo extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26914Cld A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25326Buo() {
        super("MSGRSupportInboxRequestAnotherReviewReasonRowComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -952092468) {
            C4AQ c4aq = c89744Gn.A00.A01;
            String str = (String) c89744Gn.A03[1];
            C25705C6c c25705C6c = ((C25326Buo) c4aq).A01.A00;
            c25705C6c.A02 = str;
            c25705C6c.A1d();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A03;
        String str2 = this.A04;
        boolean z = this.A05;
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A0K();
        anonymousClass273A0S.A2E(true);
        anonymousClass273A0S.A0T();
        anonymousClass273A0S.A2S(EnumC49622Gn.SPACE_BETWEEN);
        anonymousClass273A0S.A1a(c41681s6.A0G(C25326Buo.class, "MSGRSupportInboxRequestAnotherReviewReasonRowComponent", new Object[]{str, str2}, -952092468));
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, str, 0);
        c2heA0f.A2U();
        c2heA0f.A2c();
        c2heA0f.A2p(migColorScheme);
        c2heA0f.A1t(AnonymousClass277.END, 12.0f);
        c2heA0f.A0G();
        c2heA0f.A2s(true);
        AbstractC22355AkG.A1O(anonymousClass273A0S, c2heA0f);
        BZV bzvA05 = C25398Bvy.A05(c41681s6);
        bzvA05.A2P(fbUserSession);
        bzvA05.A2Q(migColorScheme);
        bzvA05.A0H();
        bzvA05.A01.A05 = z;
        bzvA05.A2E(true);
        bzvA05.A1a(c41681s6.A0G(C25326Buo.class, "MSGRSupportInboxRequestAnotherReviewReasonRowComponent", new Object[]{str, str2}, -952092468));
        bzvA05.A0H();
        return AbstractC22352AkD.A0S(bzvA05.A2N(), anonymousClass273A0S);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, Boolean.valueOf(this.A05), this.A01, this.A04};
    }
}
