package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ISs */
/* loaded from: classes8.dex */
public final class C38626ISs extends AbstractC63432tz {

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
    public JVD A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsPostclickRenderState A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C38626ISs() {
        super("InboxAdsPostclickComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
        C24750yX.A0G(inboxAdsPostclickRenderState, 1);
        c45111yWA00.A03(InboxAdsPostclickRenderState.class, inboxAdsPostclickRenderState);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1351902487:
                C4AQ c4aq = c89744Gn.A00.A01;
                C65K c65k = (C65K) c89744Gn.A03[0];
                C40985JaF c40985JaF = ((C38626ISs) c4aq).A02;
                C24750yX.A0G(c40985JaF, 1);
                c40985JaF.A03(c65k, 0);
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 226368390:
                C40985JaF c40985JaF2 = ((C38626ISs) c89744Gn.A00.A01).A02;
                C24750yX.A0G(c40985JaF2, 1);
                c40985JaF2.A02();
                break;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                C18Q.A0W(view, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
                break;
            case 1252938159:
                C40985JaF c40985JaF3 = ((C38626ISs) c89744Gn.A00.A01).A02;
                C24750yX.A0G(c40985JaF3, 1);
                c40985JaF3.A00();
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
        MigColorScheme migColorScheme = this.A05;
        C40985JaF c40985JaF = this.A02;
        JVD jvd = this.A03;
        boolean zA0U = C24750yX.A0U(c41681s6, fbUserSession);
        AbstractC22363AkO.A1V(inboxAdsData, inboxAdsPostclickRenderState, migColorScheme, c40985JaF, jvd);
        C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6, zA0U ? 1 : 0);
        ISO iso = new ISO();
        IHD ihd = new IHD(iso, c41681s6, zA0U ? 1 : 0, zA0U ? 1 : 0);
        ihd.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        ihd.A02 = bitSetA1D;
        ihd.A01 = iso;
        ihd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iso.A00 = fbUserSession;
        bitSetA1D.set(3);
        iso.A01 = inboxAdsData;
        bitSetA1D.set(2);
        iso.A03 = migColorScheme;
        bitSetA1D.set(1);
        iso.A02 = c40985JaF;
        bitSetA1D.set(zA0U ? 1 : 0);
        ihd.A0L();
        c26uA0g.A2O(ihd);
        ITA ita = new ITA();
        IH9 ih9 = new IH9(ita, c41681s6, zA0U ? 1 : 0, zA0U ? 1 : 0);
        ih9.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession", "renderState"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
        ih9.A02 = bitSetA1D2;
        ih9.A01 = ita;
        ih9.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ita.A00 = fbUserSession;
        bitSetA1D2.set(3);
        ita.A01 = inboxAdsData;
        bitSetA1D2.set(2);
        ita.A04 = inboxAdsPostclickRenderState;
        bitSetA1D2.set(4);
        ita.A05 = migColorScheme;
        bitSetA1D2.set(1);
        ita.A02 = c40985JaF;
        bitSetA1D2.set(zA0U ? 1 : 0);
        ita.A03 = jvd;
        ih9.A0K();
        c26uA0g.A2O(ih9);
        ISV isv = new ISV();
        IHC ihc = new IHC(isv, c41681s6, zA0U ? 1 : 0, zA0U ? 1 : 0);
        ihc.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession", "renderState"};
        BitSet bitSetA1D3 = AbstractC93734aB.A1D(5);
        ihc.A02 = bitSetA1D3;
        ihc.A01 = isv;
        ihc.A00 = c41681s6;
        bitSetA1D3.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        isv.A00 = fbUserSession;
        bitSetA1D3.set(3);
        isv.A01 = inboxAdsData;
        bitSetA1D3.set(2);
        isv.A04 = inboxAdsPostclickRenderState;
        bitSetA1D3.set(4);
        isv.A05 = migColorScheme;
        bitSetA1D3.set(1);
        isv.A02 = c40985JaF;
        bitSetA1D3.set(zA0U ? 1 : 0);
        isv.A03 = jvd;
        ihc.A0L();
        c26uA0g.A2O(ihc);
        AbstractC22353AkE.A1G(c26uA0g, migColorScheme);
        c26uA0g.A2A("inbox_ad_postclick");
        AbstractC36436HSr.A1P(c26uA0g, c41681s6, C38626ISs.class, "InboxAdsPostclickComponent", new Object[]{C65K.A0P});
        AbstractC36436HSr.A1O(c26uA0g, c41681s6, C38626ISs.class, "InboxAdsPostclickComponent");
        c26uA0g.A0K();
        return c26uA0g.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A01, this.A00, this.A04, this.A03};
    }
}
