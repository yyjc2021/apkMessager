package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32021Exh extends AbstractC63432tz {
    public static final BTN A0E = new BTN(16, (Object) null, false);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC174368Cd A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BTN A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34175GAv A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C32021Exh() {
        super("LobbyCallControls");
        this.A02 = A0E;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA0G;
        C1GB c1gbA0G2;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A0B;
        boolean z2 = this.A0D;
        EnumC174368Cd enumC174368Cd = this.A01;
        BTN btn = this.A02;
        C34175GAv c34175GAv = this.A03;
        S2B s2b = this.A04;
        S2B s2b2 = this.A05;
        S2B s2b3 = this.A06;
        boolean z3 = this.A0A;
        boolean z4 = this.A09;
        String str = this.A08;
        MigColorScheme migColorScheme = this.A07;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC22361AkM.A0z(5, btn, s2b, s2b2);
        C24750yX.A0G(migColorScheme, 14);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C31923Evp c31923Evp = null;
        if (z4) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0s(14.0f);
            c26uA01.A0w(26.0f);
            C31893EvK c31893EvK = new C31893EvK();
            c31893EvK.A00 = fbUserSession;
            c31893EvK.A02 = migColorScheme;
            c31893EvK.A01 = s2b;
            c1gbA0G = AbstractC165617oR.A0G(c26uA01, c31893EvK);
        } else {
            c1gbA0G = null;
        }
        anonymousClass273A01.A2P(c1gbA0G);
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str, 0);
        c2heA0h.A2d();
        c2heA0h.A2U();
        c2heA0h.A2g(zA0Q ? 1 : 0);
        c2heA0h.A2O(Layout.Alignment.ALIGN_NORMAL);
        ECF.A1R(c2heA0h, EnumC45451zD.A05, AnonymousClass277.ALL);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c2heA0h.A21(anonymousClass277, EnumC45451zD.A04.sizeRes);
        c2heA0h.A1B(zA0Q ? 1 : 0);
        c2heA0h.A2p(migColorScheme);
        anonymousClass273A01.A2O(c2heA0h);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2S(EnumC49622Gn.FLEX_END);
        anonymousClass273A012.A0K();
        anonymousClass273A012.A0L();
        anonymousClass273A012.A1s(anonymousClass277, 14.0f);
        if (z2) {
            c31923Evp = new C31923Evp();
            c31923Evp.A00 = fbUserSession;
            c31923Evp.A04 = z;
            c31923Evp.A01 = enumC174368Cd;
            c31923Evp.A03 = c34175GAv;
            c31923Evp.A02 = btn;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        anonymousClass273A012.A2P(c31923Evp);
        anonymousClass273A01.A2O(anonymousClass273A012);
        if (s2b3 != null) {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A1s(anonymousClass277, 14.0f);
            c26uA012.A0w(8.0f);
            c26uA012.A0t(8.0f);
            C31884EvB c31884EvB = new C31884EvB();
            c31884EvB.A01 = migColorScheme;
            c31884EvB.A00 = s2b3;
            c1gbA0G2 = AbstractC165617oR.A0G(c26uA012, c31884EvB);
        } else {
            c1gbA0G2 = null;
        }
        anonymousClass273A01.A2P(c1gbA0G2);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A1s(anonymousClass277, 14.0f);
        c26uA013.A0w(8.0f);
        c26uA013.A0t(16.0f);
        C31906EvX c31906EvX = new C31906EvX();
        c31906EvX.A00 = fbUserSession;
        c31906EvX.A02 = migColorScheme;
        c31906EvX.A03 = z3;
        c31906EvX.A01 = s2b2;
        anonymousClass273A01.A2P(AbstractC165617oR.A0G(c26uA013, c31906EvX));
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A01, this.A07, this.A00, this.A08, Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A05, this.A06, Boolean.valueOf(this.A0D), this.A03};
    }
}
