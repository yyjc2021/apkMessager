package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class ISV extends AbstractC63432tz {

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
    public InboxAdsPostclickRenderState A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public ISV() {
        super(AbstractC22351AkC.A00(327));
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1823397085) {
            C4AQ c4aq = c89744Gn.A00.A01;
            Object objA0v = AbstractC22354AkF.A0v(c89744Gn);
            float f = ((C2KK) obj).A00;
            JVD jvd = ((ISV) c4aq).A03;
            C24750yX.A0G(objA0v, 2);
            if (f >= 100.0f && jvd != null) {
                String string = objA0v.toString();
                jvd.A00.A05.add(string);
                jvd.A00(string);
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 466811311) {
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                C18Q.A0W(view, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        if (r6.A08 == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
        MigColorScheme migColorScheme = this.A05;
        C40985JaF c40985JaF = this.A02;
        boolean zA0V = C24750yX.A0V(c41681s6, fbUserSession);
        AbstractC93764aE.A0k(2, inboxAdsData, inboxAdsPostclickRenderState, migColorScheme);
        if (!inboxAdsPostclickRenderState.A07) {
            InboxAdsMediaInfo inboxAdsMediaInfoA00 = AbstractC121995on.A00(inboxAdsData);
            C24750yX.A0C(inboxAdsMediaInfoA00);
            AdCallToAction adCallToAction = inboxAdsMediaInfoA00.A04;
            if (adCallToAction != null) {
                ImmutableList immutableListA01 = inboxAdsMediaInfoA00.A01();
                boolean z = immutableListA01.contains(EnumC121795oN.A06) || immutableListA01.contains(EnumC121795oN.A03);
                String strA00 = adCallToAction.A00();
                String str = (!C65H.A00(inboxAdsMediaInfoA00) && inboxAdsMediaInfoA00.A0J && z) ? adCallToAction.A01 : null;
                KEB keb = new KEB(c40985JaF, zA0V ? 1 : 0);
                C29Y c29y = C29X.A02;
                return new C25098BqR(AbstractC22362AkN.A0T(AbstractC165627oS.A0Y(null, C0RG.A0j, new C22557Anc(c41681s6, 48)), AbstractC165607oQ.A0t(C0RG.A08, "inbox_ad_postclick_cta", 2), zA0V ? 1 : 0), C29V.A0B, keb, EnumC94054aj.A02, migColorScheme, strA00, "", str, null, zA0V);
            }
        }
        return null;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A01, this.A00, this.A04, this.A03};
    }
}
