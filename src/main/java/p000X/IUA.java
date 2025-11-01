package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IUA extends AbstractC63432tz {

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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public IUA() {
        super("InboxAdsVerticalScrollingContentHeaderComponent");
    }

    public static C2IJ A05(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C62O c62o = new C62O();
        c62o.setColor(migColorScheme.AjU());
        Context context = c41681s6.A0C;
        c62o.setCornerRadius(AbstractC36435HSq.A02(context, 4.0f));
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        c2ijA05.A2T(2132026176);
        c2ijA05.A17(2132026176);
        c2ijA05.A2U(C2I4.A02.A00(context));
        c2ijA05.A2Q(11.0f);
        c2ijA05.A00.A0L = migColorScheme.BOd();
        c2ijA05.A2R(1);
        c2ijA05.A1Q(c62o);
        c2ijA05.A10(4.0f);
        c2ijA05.A11(1.0f);
        c2ijA05.A2A("inbox_ad_postclick_ad_label");
        AbstractC36436HSr.A1P(c2ijA05, c41681s6, IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent", new Object[]{C65K.A0M});
        c2ijA05.A2H(true);
        AbstractC36436HSr.A1O(c2ijA05, c41681s6, IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent");
        c2ijA05.A0G();
        c2ijA05.A0L();
        c2ijA05.A0Y(1.0f);
        return c2ijA05;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1823397085:
                C4AQ c4aq = c89744Gn.A00.A01;
                Object obj2 = c89744Gn.A03[0];
                float f = ((C2KK) obj).A00;
                IUA iua = (IUA) c4aq;
                boolean z = iua.A05;
                JVD jvd = iua.A03;
                if (f >= 100.0f && jvd != null) {
                    AbstractC36438HSt.A1R(jvd, obj2, z ? 1 : 0);
                    jvd.A00(obj2.toString());
                    return null;
                }
                return null;
            case -1351902487:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                ((IUA) c4aq2).A02.A03((C65K) c89744Gn.A03[0], 0);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                c27632Cyy.A01.A0Z(view, accessibilityNodeInfoCompat);
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2IJ c2ij;
        C2IJ c2ijA05;
        C2HE c2heA0i;
        InboxAdsData inboxAdsData = this.A01;
        MigColorScheme migColorScheme = this.A04;
        C45761zk c45761zk = (C45761zk) AbstractC22354AkF.A0u();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
        c57392hgA05.A2A("inbox_ad_postclick_page_profile_picture");
        c57392hgA05.A2P(inboxAdsData.A02());
        c57392hgA05.A2Q(c53292Zf);
        c57392hgA05.A01.A06 = inboxAdsData.A0A.booleanValue() ? EnumC53342Zk.A03 : EnumC53342Zk.A0G;
        c57392hgA05.A2R(migColorScheme);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        String str = inboxAdsData.A0I;
        c57392hgA05.A2L(AbstractC93744aC.A0l(resourcesA09, str, 2132026177));
        c57392hgA05.A2A("inbox_ad_postclick_profile");
        C65K c65k = C65K.A0K;
        AbstractC36436HSr.A1P(c57392hgA05, c41681s6, IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent", new Object[]{c65k});
        c57392hgA05.A1k(c41681s6.A0G(IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent", new Object[]{c65k}, -1823397085));
        c57392hgA05.A2H(true);
        AbstractC36436HSr.A1O(c57392hgA05, c41681s6, IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent");
        c57392hgA05.A0r(8.0f);
        c26uA01.A2O(c57392hgA05);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, str, false);
        c2heA0i2.A2L(str);
        c2heA0i2.A2g(1);
        c2heA0i2.A2o(AbstractC53112Ym.A01);
        c2heA0i2.A2U();
        c2heA0i2.A2p(migColorScheme);
        c2heA0i2.A2A("inbox_ad_postclick_page_name");
        C65K c65k2 = C65K.A0Q;
        AbstractC36438HSt.A1P(c41681s6, c2heA0i2, IUA.class, c65k2, "InboxAdsVerticalScrollingContentHeaderComponent");
        c2heA0i2.A1k(c41681s6.A0G(IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent", new Object[]{c65k2}, -1823397085));
        c2heA0i2.A2H(true);
        AbstractC36436HSr.A1O(c2heA0i2, c41681s6, IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent");
        c2heA0i2.A0Z(1.0f);
        c2heA0i2.A0Y(1.0f);
        anonymousClass273A01.A2O(c2heA0i2);
        ImmutableList immutableListA08 = inboxAdsData.A08();
        EnumC121795oN enumC121795oN = EnumC121795oN.A08;
        if (immutableListA08.contains(enumC121795oN)) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(c45761zk.A0A(EnumC34131dQ.A0x, migColorScheme.BMz()));
            c49312FhA05.A0a(22.0f);
            c49312FhA05.A0p(22.0f);
            c49312FhA05.A0w(2.0f);
            c49312FhA05.A0L();
            c49312FhA05.A2A("inbox_ad_postclick_verified_badge");
            c2ij = c49312FhA05;
        } else {
            C2IJ c2ijA052 = A05(c41681s6, migColorScheme);
            c2ijA052.A0w(4.0f);
            c2ij = c2ijA052;
        }
        anonymousClass273A01.A2O(c2ij);
        anonymousClass273A01.A0u(32.0f);
        anonymousClass273A01.A2V();
        c26uA01.A2O(anonymousClass273A01);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        if (immutableListA08.contains(enumC121795oN)) {
            c2ijA05 = A05(c41681s6, migColorScheme);
            c2ijA05.A0s(5.0f);
            c2ijA05.A0t(6.0f);
        } else {
            c2ijA05 = null;
        }
        anonymousClass273A012.A2O(c2ijA05);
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
            c2heA0i.A0s(5.0f);
            c2heA0i.A2A("inbox_ad_postclick_social_context");
            C65K c65k3 = C65K.A0L;
            AbstractC36438HSt.A1P(c41681s6, c2heA0i, IUA.class, c65k3, "InboxAdsVerticalScrollingContentHeaderComponent");
            c2heA0i.A1k(c41681s6.A0G(IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent", new Object[]{c65k3}, -1823397085));
            c2heA0i.A2H(true);
            AbstractC36436HSr.A1O(c2heA0i, c41681s6, IUA.class, "InboxAdsVerticalScrollingContentHeaderComponent");
        }
        anonymousClass273A012.A2O(c2heA0i);
        anonymousClass273A012.A0u(20.0f);
        c26uA01.A2O(anonymousClass273A012);
        c26uA01.A0Y(1.0f);
        c26uA01.A0Z(1.0f);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        c26uA01.A2U();
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A01, this.A00, this.A03, Boolean.valueOf(this.A05)};
    }
}
