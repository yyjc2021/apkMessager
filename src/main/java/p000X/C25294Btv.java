package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Btv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25294Btv extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C124755u4 A01;

    public C25294Btv() {
        super("InstantGameArcadeActionBarComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass273 anonymousClass273A01;
        C124755u4 c124755u4 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        if (c124755u4 != null) {
            anonymousClass273A01 = AbstractC474926y.A00(c41681s6);
            C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
            c38393IJqA05.A2P(c124755u4);
            c38393IJqA05.A0T();
            c38393IJqA05.A0s(20.0f);
            c38393IJqA05.A0r(12.0f);
            anonymousClass273A01.A2P(c38393IJqA05.A2N());
        } else {
            C272118f.A01(131140);
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2R(C28u.FLEX_START);
            anonymousClass273A01.A2S(EnumC49622Gn.SPACE_AROUND);
            int i = 0;
            do {
                C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
                c26uA0Q.A2V();
                c26uA0Q.A0T();
                BZJ bzjA05 = C25379Bvf.A05(c41681s6);
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                bzjA05.A2Q(new D50(num2, num, i, 200));
                bzjA05.A2R(EnumC25909CJh.A02);
                bzjA05.A0a(48.0f);
                bzjA05.A0p(48.0f);
                bzjA05.A0s(20.0f);
                c26uA0Q.A2P(bzjA05.A2N());
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A0s(5.0f);
                BZJ bzjA052 = C25379Bvf.A05(c41681s6);
                i++;
                bzjA052.A2Q(new D50(num2, num, i, MapboxConstants.ANIMATION_DURATION));
                bzjA052.A2R(EnumC25909CJh.A04);
                bzjA052.A2P(6.5f);
                bzjA052.A0a(13.0f);
                bzjA052.A0p(54.0f);
                bzjA052.A0r(12.0f);
                c26uA0Q.A2P(AbstractC22352AkD.A0S(bzjA052.A2N(), anonymousClass273A012));
                C26T c26t = c26uA0Q.A00;
                C24750yX.A0C(c26t);
                anonymousClass273A01.A2P(c26t);
            } while (i < 3);
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
