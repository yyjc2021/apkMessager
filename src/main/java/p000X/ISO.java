package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class ISO extends AbstractC63432tz {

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

    public ISO() {
        super("InboxAdsHeaderComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1351902487:
                C4AQ c4aq = c89744Gn.A00.A01;
                C65K c65k = (C65K) c89744Gn.A03[0];
                C40985JaF c40985JaF = ((ISO) c4aq).A02;
                C24750yX.A0G(c65k, 2);
                if (c40985JaF != null) {
                    c40985JaF.A03(c65k, 0);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 226368390:
                C40985JaF c40985JaF2 = ((ISO) c89744Gn.A00.A01).A02;
                C24750yX.A0G(c40985JaF2, 1);
                c40985JaF2.A02();
                return null;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                C18Q.A0W(view, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
                return null;
            case 1252938159:
                C40985JaF c40985JaF3 = ((ISO) c89744Gn.A00.A01).A02;
                C24750yX.A0G(c40985JaF3, 1);
                c40985JaF3.A00();
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, inboxAdsData, migColorScheme);
        if (!((C65G) AbstractC272018e.A05(101264)).A01(fbUserSession, inboxAdsData)) {
            C93994ad c93994adA05 = C93974ab.A05(c41681s6);
            c93994adA05.A2P(fbUserSession);
            c93994adA05.A01.A0G = false;
            c93994adA05.A2R(migColorScheme);
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZ = new C141436jZ(AbstractC165607oQ.A09(c41681s6).getString(2132026180));
            c141436jZ.A06 = migColorScheme;
            c141436jZ.A00 = ((C45761zk) C272118f.A01(16710)).A04(EnumC34131dQ.A2o);
            c141436jZ.A08 = "inbox_ad_postclick_settings";
            c141436jZ.A04 = new KEB(c41681s6, 2);
            c93994adA05.A2U(new C114015Wm(c141436jZ));
            c93994adA05.A2T(new KEF(c41681s6, 0));
            c93994adA05.A2W(false);
            c93994adA05.A2A("inbox_ad_postclick_header");
            AbstractC36436HSr.A1P(c93994adA05, c41681s6, ISO.class, "InboxAdsHeaderComponent", new Object[]{C65K.A0A});
            AbstractC36436HSr.A1O(c93994adA05, c41681s6, ISO.class, "InboxAdsHeaderComponent");
            return c93994adA05.A2N();
        }
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        C79083lw c79083lwA05 = C79073lv.A05(c41681s6);
        c79083lwA05.A2T(migColorScheme);
        c79083lwA05.A2R(c45761zk.A04(EnumC34131dQ.A0h));
        c79083lwA05.A2P(C5CC.A00(C0RG.A0N));
        c79083lwA05.A01.A05 = EnumC84673wg.A0B;
        c79083lwA05.A2M(true);
        c79083lwA05.A2E(true);
        AbstractC22354AkF.A1H(c79083lwA05, c41681s6, ISO.class, "InboxAdsHeaderComponent", 1252938159);
        c79083lwA05.A2U("");
        c79083lwA05.A0R();
        c79083lwA05.A1v(AnonymousClass277.LEFT, 16.0f);
        c79083lwA05.A0Y(0.0f);
        c79083lwA05.A0Z(0.0f);
        anonymousClass273A0S.A2P(c79083lwA05.A2O());
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2h(2132021225);
        c2heA05.A2g(1);
        c2heA05.A2o(AbstractC53112Ym.A01);
        c2heA05.A2U();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        c2heA05.A0Y(1.0f);
        c2heA05.A0Z(1.0f);
        anonymousClass273A0S.A2P(c2heA05.A2N());
        anonymousClass273A0S.A2A("inbox_ad_postclick_header");
        anonymousClass273A0S.A0Z(0.0f);
        anonymousClass273A0S.A0a(56.0f);
        anonymousClass273A0S.A2U();
        AbstractC36436HSr.A1P(anonymousClass273A0S, c41681s6, ISO.class, "InboxAdsHeaderComponent", new Object[]{C65K.A0A});
        AbstractC36436HSr.A1O(anonymousClass273A0S, c41681s6, ISO.class, "InboxAdsHeaderComponent");
        return anonymousClass273A0S.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A00};
    }
}
