package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes7.dex */
public final class EKT extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33828FwT A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    public EKT() {
        super("StoryViewerOverlayTapOverrideComponent");
    }

    public static final C26u A05(K4Z k4z, SY2 sy2, C41681s6 c41681s6) {
        Drawable drawableA03 = k4z.A03(C41681s6.A00(c41681s6), sy2);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0p(32.0f);
        c26uA00.A0a(32.0f);
        c26uA00.A1s(AnonymousClass277.ALL, 8.0f);
        c26uA00.A25(C2GD.RELATIVE);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2T(drawableA03);
        c2ggA05.A0p(32.0f);
        c2ggA05.A0a(32.0f);
        c2ggA05.A0R();
        c2ggA05.A13(1.0f);
        c2ggA05.A2R(C01872._name_removed__res_0x7f180046);
        c26uA00.A2O(c2ggA05);
        C2GG c2ggA052 = C2GF.A05(c41681s6);
        c2ggA052.A2T(drawableA03);
        c2ggA052.A0p(32.0f);
        c2ggA052.A0a(32.0f);
        c2ggA052.A2R(C01872._name_removed__res_0x7f180025);
        c26uA00.A2O(c2ggA052);
        return c26uA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1601594140) {
            C33828FwT c33828FwT = ((EKT) c89744Gn.A00.A01).A01;
            C24750yX.A0G(c33828FwT, 1);
            MontageViewerFragment.A0h(c33828FwT.A00, true);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 133653003) {
            C33828FwT c33828FwT2 = ((EKT) c89744Gn.A00.A01).A01;
            C24750yX.A0G(c33828FwT2, 1);
            MontageViewerFragment.A0h(c33828FwT2.A00, false);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C26u c26uA05;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        C18O.A1K(c41681s6, 0, fbUserSession);
        C271818c c271818cA00 = C271818c.A00(115091);
        C26u c26uA052 = null;
        if (z) {
            c26uA05 = A05((K4Z) c271818cA00.get(), SY2.A5O, c41681s6);
            c26uA052 = A05((K4Z) c271818cA00.get(), SY2.A5Q, c41681s6);
        } else {
            c26uA05 = null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0R();
        anonymousClass273A01.A0q(100.0f);
        anonymousClass273A01.A0b(100.0f);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0b(100.0f);
        c26uA01.A1K(C01882._name_removed__res_0x7f190002);
        c26uA01.A17(2132033890);
        c26uA01.A28("android.widget.Button");
        AbstractC22354AkF.A1H(c26uA01, c41681s6, EKT.class, "StoryViewerOverlayTapOverrideComponent", -1601594140);
        c26uA01.A2V();
        c26uA01.A2O(c26uA05);
        anonymousClass273A01.A2O(c26uA01);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0b(100.0f);
        c26uA012.A1K(C01882._name_removed__res_0x7f190002);
        c26uA012.A17(2132033889);
        c26uA012.A28("android.widget.Button");
        AbstractC22354AkF.A1H(c26uA012, c41681s6, EKT.class, "StoryViewerOverlayTapOverrideComponent", 133653003);
        c26uA012.A2V();
        c26uA012.A2O(c26uA052);
        anonymousClass273A01.A2O(c26uA012);
        if (AbstractC49292Ff.A00(C41681s6.A00(c41681s6)) && C18N.A1X(C1CO.A08(), 36323337286275211L)) {
            anonymousClass273A01.A1p(C2H0.LTR);
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, false, this.A01, Boolean.valueOf(this.A02)};
    }
}
