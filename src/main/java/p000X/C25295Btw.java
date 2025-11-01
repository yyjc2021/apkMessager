package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Btw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25295Btw extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C124755u4 A01;

    public C25295Btw() {
        super("InstantGameArcadeGlimmerCardComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        C124755u4 c124755u4 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        if (c124755u4 != null) {
            C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
            c38393IJqA05.A2P(c124755u4);
            c1gbA2N = c38393IJqA05.A2N();
            C24750yX.A0C(c1gbA2N);
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A0s(8.0f);
            anonymousClass273A01.A0u(8.0f);
            BZJ bzjA05 = C25379Bvf.A05(c41681s6);
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 0);
            Integer num2 = C0RG.A01;
            C24750yX.A0G(num2, 0);
            bzjA05.A2Q(new D50(num2, num, 0, 200));
            EnumC25909CJh enumC25909CJh = EnumC25909CJh.A04;
            bzjA05.A2R(enumC25909CJh);
            bzjA05.A2P(8.0f);
            bzjA05.A0a(40.0f);
            bzjA05.A0p(40.0f);
            anonymousClass273A01.A2P(bzjA05.A2N());
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A2S(EnumC49622Gn.SPACE_AROUND);
            c26uA01.A0s(8.0f);
            c26uA01.A2R(C28u.FLEX_START);
            c26uA01.A1s(AnonymousClass277.LEFT, 8.0f);
            BZJ bzjA052 = C25379Bvf.A05(c41681s6);
            bzjA052.A2Q(new D50(num2, num, 1, MapboxConstants.ANIMATION_DURATION));
            bzjA052.A2R(enumC25909CJh);
            bzjA052.A2P(12.0f);
            bzjA052.A0a(10.0f);
            bzjA052.A0p(70.0f);
            c26uA01.A2P(bzjA052.A2N());
            BZJ bzjA053 = C25379Bvf.A05(c41681s6);
            bzjA053.A2Q(new D50(num2, num, 1, 200));
            bzjA053.A2R(enumC25909CJh);
            bzjA053.A2P(12.0f);
            bzjA053.A0a(10.0f);
            bzjA053.A0p(251.0f);
            c26uA01.A2P(bzjA053.A2N());
            AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
            c1gbA2N = anonymousClass273A01.A00;
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A1G(c124755u4 == null ? C01882._name_removed__res_0x7f190032 : 0);
        c26uA012.A0Y(1.0f);
        c26uA012.A0v(6.0f);
        c26uA012.A0O();
        c26uA012.A16(C01872._name_removed__res_0x7f180032);
        c26uA012.A2P(c1gbA2N);
        c22594AoDA05.A2X(c26uA012);
        c22594AoDA05.A2Q(1.0f);
        c22594AoDA05.A2R(12.0f);
        c22594AoDA05.A2T(C01872._name_removed__res_0x7f18002d);
        c22594AoDA05.A2P();
        anonymousClass273A012.A2O(c22594AoDA05);
        return anonymousClass273A012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
