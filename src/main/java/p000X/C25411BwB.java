package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import com.facebook.payments.p2m.nux.model.P2mNuxValuePropModel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BwB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25411BwB extends AbstractC63432tz {
    public static final int A04 = AbstractC22353AkE.A02() * 2;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public P2mNuxModel A03;

    public C25411BwB() {
        super("P2mNuxComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(ConstantsKt.CAMERA_ID_FRONT));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C22936Au8 c22936Au8A2N;
        C22977Auo c22977AuoA2N;
        FbUserSession fbUserSession = this.A01;
        P2mNuxModel p2mNuxModel = this.A03;
        S2B s2b = this.A02;
        View.OnClickListener onClickListener = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, p2mNuxModel);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A15(migColorSchemeA0d.BOc());
        c26uA01.A2U();
        int i = p2mNuxModel.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A0s(80.0f);
        c49312FhA05.A0r(32.0f);
        c49312FhA05.A2R(i);
        c26uA01.A2P(c49312FhA05.A2N());
        String str = p2mNuxModel.A03;
        C24750yX.A0C(str);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
        c2heA0n.A2v(false);
        c2heA0n.A2p(migColorSchemeA0d);
        AbstractC22356AkH.A1P(c2heA0n, str);
        c2heA0n.A2U();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        float f = A04;
        c2heA0n.A1s(anonymousClass277, f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        AbstractC165617oR.A1F(c2heA0n, enumC45451zD);
        c2heA0n.A2Q();
        AbstractC165607oQ.A1L(c26uA01, c2heA0n);
        String str2 = p2mNuxModel.A02;
        C24750yX.A0C(str2);
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
        c2heA0n2.A2v(false);
        c2heA0n2.A2p(migColorSchemeA0d);
        AbstractC22358AkJ.A1R(c2heA0n2, str2);
        c2heA0n2.A1s(anonymousClass277, f);
        AbstractC165617oR.A1F(c2heA0n2, enumC45451zD);
        c2heA0n2.A2Q();
        AbstractC165607oQ.A1L(c26uA01, c2heA0n2);
        ImmutableList immutableList = p2mNuxModel.A01;
        C24750yX.A0C(immutableList);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A1s(AnonymousClass277.ALL, 24.0f);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            P2mNuxValuePropModel p2mNuxValuePropModel = (P2mNuxValuePropModel) c4ggA0e.next();
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A0r(24.0f);
            anonymousClass273A01.A1s(anonymousClass277, 24.0f);
            C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
            c49312FhA052.A1s(AnonymousClass277.RIGHT, 20.0f);
            AbstractC22353AkE.A1D(p2mNuxValuePropModel.A01, c45761zkA0O, c49312FhA052, p2mNuxValuePropModel.A00);
            AbstractC22354AkF.A1O(anonymousClass273A01, c49312FhA052);
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
            c2heA0n3.A2v(false);
            AbstractC22358AkJ.A1U(c2heA0n3, p2mNuxValuePropModel.A03);
            AbstractC165617oR.A1G(c2heA0n3, EnumC45451zD.A05);
            AbstractC165607oQ.A1L(c26uA013, c2heA0n3);
            C2HE c2heA0n4 = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
            c2heA0n4.A2v(false);
            c2heA0n4.A2q(p2mNuxValuePropModel.A02);
            c2heA0n4.A2b();
            c2heA0n4.A2V();
            AbstractC165607oQ.A1L(c26uA013, c2heA0n4);
            anonymousClass273A01.A2O(c26uA013);
            AbstractC165607oQ.A1K(c26uA012, anonymousClass273A01);
        }
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A0K();
        c26uA014.A2S(EnumC49622Gn.FLEX_END);
        c26uA014.A0T();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        C18O.A13(c26uA014, enumC45451zD2, anonymousClass277);
        String str3 = p2mNuxModel.A04;
        if (str3 != null) {
            C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s6);
            c22935Au7A05.A2Q(migColorSchemeA0d);
            c22935Au7A05.A2L("");
            c22935Au7A05.A2S(str3);
            c22935Au7A05.A01.A01 = s2b;
            c22936Au8A2N = c22935Au7A05.A2N();
        } else {
            c22936Au8A2N = null;
        }
        c26uA014.A2P(c22936Au8A2N);
        String str4 = p2mNuxModel.A05;
        if (str4 != null) {
            C22978Aup c22978AupA05 = C22977Auo.A05(c41681s6);
            c22978AupA05.A2S(str4);
            c22978AupA05.A2L("");
            AbstractC22362AkN.A1N(c22978AupA05, EnumC45451zD.A05, enumC45451zD2);
            AbstractC165617oR.A1J(c22978AupA05, EnumC45451zD.A03, anonymousClass277);
            c22978AupA05.A01.A00 = onClickListener;
            c22978AupA05.A2Q(migColorSchemeA0d);
            c22977AuoA2N = c22978AupA05.A2N();
        } else {
            c22977AuoA2N = null;
        }
        AbstractC22355AkG.A1C(c26uA014, c26uA01, c22977AuoA2N);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A03, this.A02, this.A00};
    }
}
