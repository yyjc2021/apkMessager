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

/* loaded from: classes8.dex */
public final class ITA extends AbstractC63432tz {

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

    public ITA() {
        super("InboxAdsPostclickVerticalView");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            ((ITA) c4aq).A02.A03((C65K) c89744Gn.A03[0], 0);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 466811311) {
            C27632Cyy c27632Cyy = (C27632Cyy) obj;
            View view = c27632Cyy.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
            c27632Cyy.A01.A0Z(view, accessibilityNodeInfoCompat);
            AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C38705IVu c38705IVu = (C38705IVu) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
        MigColorScheme migColorScheme = this.A05;
        C40985JaF c40985JaF = this.A02;
        JVD jvd = this.A03;
        boolean z = c38705IVu.A00;
        if (inboxAdsPostclickRenderState.A07) {
            C2Sd c2SdA05 = C2SV.A05(new C44101wk(c41681s6));
            AbstractC22352AkD.A1I(c41681s6);
            IXX ixx = new IXX();
            ixx.A00 = fbUserSession;
            ixx.A01 = inboxAdsData;
            ixx.A04 = inboxAdsPostclickRenderState;
            ixx.A06 = z;
            ixx.A02 = c40985JaF;
            ixx.A03 = jvd;
            ixx.A05 = migColorScheme;
            C2SV c2sv = c2SdA05.A01;
            c2sv.A0L = ixx;
            c2SdA05.A02.set(0);
            c2SdA05.A2R(new C37555Hso(c41681s6, jvd, z));
            c2sv.A0d = false;
            AbstractC22353AkE.A1G(c2SdA05, migColorScheme);
            c2SdA05.A2a(true);
            return c2SdA05.A2N();
        }
        boolean zA1U = AbstractC93754aD.A1U(inboxAdsPostclickRenderState.A01, 1);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        C22827AsL c22827AsL = c22826AsKA05.A01;
        c22827AsL.A07 = true;
        c22827AsL.A08 = true;
        c22827AsL.A09 = true;
        c22826AsKA05.A2P(3.0f);
        c22827AsL.A06 = false;
        c22827AsL.A05 = zA1U;
        c22826AsKA05.A2S(true);
        c22826AsKA05.A15(migColorScheme.Aw9());
        C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6, 0);
        IH8 ih8A05 = IVG.A05(c41681s6);
        IVG ivg = ih8A05.A01;
        ivg.A00 = fbUserSession;
        BitSet bitSet = ih8A05.A02;
        bitSet.set(3);
        ivg.A01 = inboxAdsData;
        bitSet.set(2);
        ivg.A04 = inboxAdsPostclickRenderState;
        bitSet.set(4);
        ivg.A02 = c40985JaF;
        bitSet.set(0);
        ivg.A05 = migColorScheme;
        bitSet.set(1);
        ivg.A06 = z;
        ivg.A03 = jvd;
        ih8A05.A2A("inbox_ad_postclick_content");
        AbstractC36436HSr.A1P(ih8A05, c41681s6, ITA.class, "InboxAdsPostclickVerticalView", new Object[]{C65K.A0P});
        AbstractC36436HSr.A1O(ih8A05, c41681s6, ITA.class, "InboxAdsPostclickVerticalView");
        ih8A05.A0x(16.0f);
        c26uA0g.A2O(ih8A05);
        c26uA0g.A0K();
        AbstractC22353AkE.A1G(c26uA0g, migColorScheme);
        c22826AsKA05.A2Q(c26uA0g);
        return c22826AsKA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38705IVu();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C38705IVu) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A01, this.A00, this.A04, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
