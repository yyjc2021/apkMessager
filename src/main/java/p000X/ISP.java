package p000X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class ISP extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40985JaF A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public ISP() {
        super("InboxAdsSmallHeaderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1351902487:
                C4AQ c4aq = c89744Gn.A00.A01;
                ((ISP) c4aq).A02.A03((C65K) c89744Gn.A03[0], 0);
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 226368390:
                ((ISP) c89744Gn.A00.A01).A02.A02();
                break;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                c27632Cyy.A01.A0Z(view, accessibilityNodeInfoCompat);
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2HE c2heA0i;
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        MigColorScheme migColorScheme = this.A03;
        C45761zk c45761zk = (C45761zk) AbstractC22354AkF.A0u();
        if (!((C65G) AbstractC272018e.A05(101264)).A01(fbUserSession, inboxAdsData)) {
            return null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C2N6.A06(AbstractC53282Ze.A06);
        C53292Zf c53292Zf = new C53292Zf(3.0f, 3.0f, 6.0f, 35.0f, 0.5f, 9, 36, 12, 16, 24);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
        c57392hgA05.A2A("inbox_ad_postclick_page_profile_picture");
        c57392hgA05.A2P(inboxAdsData.A02());
        c57392hgA05.A2Q(c53292Zf);
        c57392hgA05.A2R(migColorScheme);
        c57392hgA05.A01.A06 = inboxAdsData.A0A.booleanValue() ? EnumC53342Zk.A03 : EnumC53342Zk.A0G;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        String str = inboxAdsData.A0I;
        c57392hgA05.A2L(AbstractC93744aC.A0l(resourcesA09, str, 2132026177));
        c57392hgA05.A2A("inbox_ad_postclick_profile");
        AbstractC36436HSr.A1P(c57392hgA05, c41681s6, ISP.class, "InboxAdsSmallHeaderComponent", new Object[]{C65K.A0K});
        c57392hgA05.A2H(true);
        AbstractC36436HSr.A1O(c57392hgA05, c41681s6, ISP.class, "InboxAdsSmallHeaderComponent");
        c57392hgA05.A0L();
        c57392hgA05.A0t(8.0f);
        anonymousClass273A012.A2O(c57392hgA05);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, str, false);
        c2heA0i2.A2L(str);
        c2heA0i2.A2g(1);
        c2heA0i2.A2o(AbstractC53112Ym.A01);
        c2heA0i2.A2U();
        c2heA0i2.A2p(migColorScheme);
        c2heA0i2.A2A("inbox_ad_postclick_page_name");
        AbstractC36438HSt.A1P(c41681s6, c2heA0i2, ISP.class, C65K.A0Q, "InboxAdsSmallHeaderComponent");
        c2heA0i2.A2H(true);
        AbstractC36436HSr.A1O(c2heA0i2, c41681s6, ISP.class, "InboxAdsSmallHeaderComponent");
        c2heA0i2.A0Z(1.0f);
        anonymousClass273A013.A2O(c2heA0i2);
        c26uA01.A2O(anonymousClass273A013);
        String str2 = inboxAdsData.A0H;
        if (TextUtils.isEmpty(str2)) {
            c2heA0i = null;
        } else {
            c2heA0i = AbstractC22359AkK.A0i(c41681s6, str2, false);
            c2heA0i.A2L(str2);
            c2heA0i.A2o(AbstractC53112Ym.A00);
            c2heA0i.A2V();
            c2heA0i.A2g(1);
            c2heA0i.A2p(migColorScheme);
            c2heA0i.A2A("inbox_ad_postclick_social_context");
            AbstractC36438HSt.A1P(c41681s6, c2heA0i, ISP.class, C65K.A0L, "InboxAdsSmallHeaderComponent");
            c2heA0i.A2H(true);
            AbstractC36436HSr.A1O(c2heA0i, c41681s6, ISP.class, "InboxAdsSmallHeaderComponent");
        }
        c26uA01.A2O(c2heA0i);
        c26uA01.A0Y(1.0f);
        c26uA01.A0Z(1.0f);
        anonymousClass273A012.A2O(c26uA01);
        anonymousClass273A012.A0Y(1.0f);
        anonymousClass273A012.A0Z(1.0f);
        anonymousClass273A012.A0P();
        anonymousClass273A012.A2U();
        anonymousClass273A01.A2P(anonymousClass273A012.A00);
        C79083lw c79083lwA05 = C79073lv.A05(c41681s6);
        c79083lwA05.A2T(migColorScheme);
        c79083lwA05.A2R(c45761zk.A04(EnumC34131dQ.A2l));
        c79083lwA05.A2U("");
        c79083lwA05.A2P(C5CC.A00(C0RG.A0N));
        c79083lwA05.A2M(true);
        c79083lwA05.A2E(true);
        AbstractC22354AkF.A1H(c79083lwA05, c41681s6, ISP.class, "InboxAdsSmallHeaderComponent", 226368390);
        c79083lwA05.A0Y(0.0f);
        c79083lwA05.A0Z(0.0f);
        anonymousClass273A01.A2P(c79083lwA05.A2O());
        AbstractC22353AkE.A1G(anonymousClass273A01, migColorScheme);
        anonymousClass273A01.A0Z(0.0f);
        anonymousClass273A01.A1t(AnonymousClass277.RIGHT, 16.0f);
        anonymousClass273A01.A11(8.0f);
        anonymousClass273A01.A0a(56.0f);
        anonymousClass273A01.A2U();
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A00};
    }
}
