package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.ExY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32012ExY extends AbstractC63432tz {
    public static final MigColorScheme A05 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33923FyC A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35445GsN A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E8A A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public C32012ExY() {
        super("BroadcastFlowHeaderComponent");
        this.A04 = A05;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C24137Baw c24137Baw;
        FbUserSession fbUserSession = this.A00;
        E8A e8a = this.A03;
        C35445GsN c35445GsN = this.A02;
        MigColorScheme migColorScheme = this.A04;
        C33923FyC c33923FyC = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, e8a, c35445GsN, migColorScheme);
        C24750yX.A0G(c33923FyC, 5);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A0Y(1.0f);
        c2heA0n.A2q(c35445GsN.A01);
        c2heA0n.A2b();
        c2heA0n.A2V();
        C28u c28u = C28u.CENTER;
        c2heA0n.A1o(c28u);
        c2heA0n.A2g(1);
        AbstractC165617oR.A1H(c2heA0n, EnumC45451zD.A06);
        c2heA0n.A2I(true);
        c2heA0n.A2D(true);
        AbstractC22355AkG.A1O(anonymousClass273A00, c2heA0n);
        String str = c35445GsN.A00;
        if (str != null) {
            if (str.equals("CREATE_GROUP")) {
                C24136Bav c24136Bav = new C24136Bav();
                c24136Bav.A00 = e8a;
                c24136Bav.A01 = migColorScheme;
                c24137Baw = c24136Bav;
            } else {
                if (!str.equals("SEE_MORE")) {
                    throw AnonymousClass001.A0P("Invalid HeaderButtonKey");
                }
                C24137Baw c24137Baw2 = new C24137Baw();
                c24137Baw2.A01 = migColorScheme;
                c24137Baw2.A00 = c33923FyC;
                c24137Baw = c24137Baw2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A00.A2P(c24137Baw);
        }
        anonymousClass273A00.A0W(1.0f);
        anonymousClass273A00.A2S(EnumC49622Gn.SPACE_BETWEEN);
        anonymousClass273A00.A2R(c28u);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, this.A03, this.A02, this.A01};
    }
}
