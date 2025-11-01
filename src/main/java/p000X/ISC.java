package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes8.dex */
public final class ISC extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    public ISC() {
        super("QuicksilverLoadingTitleBar");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -513663253) {
            C48412N3v c48412N3v = (C48412N3v) C272118f.A01(132789);
            if (c48412N3v.A00() != null) {
                c48412N3v.A06();
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0P();
        anonymousClass273A01.A11(8.0f);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A2V();
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(C01892.fb_ic_app_facebook_circle_filled_24);
        Context context = c41681s6.A0C;
        c2ggA05.A2R(AbstractC41929Jru.A00(context, EnumC41571rt.A07));
        c2ggA05.A0p(28.0f);
        c2ggA05.A0a(28.0f);
        anonymousClass273A01.A2O(c2ggA05);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0R();
        anonymousClass273A012.A1v(AnonymousClass277.LEFT, 0.0f);
        anonymousClass273A012.A13(0.0f);
        anonymousClass273A012.A2P(new C24961BoE(fbUserSession, SY2.ADS, c41681s6.A0E(ISC.class, "QuicksilverLoadingTitleBar", -513663253), context.getString(2132023017)));
        anonymousClass273A01.A2O(anonymousClass273A012);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
