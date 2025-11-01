package p000X;

import android.text.TextUtils;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVG extends AbstractC63432tz {
    public static final C51982Sb A07;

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

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    static {
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A02 = Integer.MAX_VALUE;
        C2SX c2sx = new C2SX();
        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
        c44261x0A00.A08 = true;
        c2sx.A00 = c44261x0A00.A00();
        c2sw.A07 = c2sx.A00();
        A07 = c2sw.ACS();
    }

    public IVG() {
        super("InboxAdsContentComponent");
    }

    public static IH8 A05(C41681s6 c41681s6) {
        IVG ivg = new IVG();
        IH8 ih8 = new IH8(ivg, c41681s6, 0, 0);
        ih8.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession", "renderState"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        ih8.A02 = bitSetA1D;
        ih8.A01 = ivg;
        ih8.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ih8;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1823397085:
                C4AQ c4aq = c89744Gn.A00.A01;
                Object obj2 = c89744Gn.A03[0];
                float f = ((C2KK) obj).A00;
                IVG ivg = (IVG) c4aq;
                boolean z = ivg.A06;
                JVD jvd = ivg.A03;
                if (f >= 100.0f && jvd != null) {
                    AbstractC36438HSt.A1R(jvd, obj2, z ? 1 : 0);
                    jvd.A00(obj2.toString());
                    return null;
                }
                return null;
            case -1351902487:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                ((IVG) c4aq2).A02.A03((C65K) c89744Gn.A03[0], 0);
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
        IHF ihf;
        IH7 ih7;
        IH2 ih2;
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
        MigColorScheme migColorScheme = this.A05;
        C40985JaF c40985JaF = this.A02;
        boolean z = this.A06;
        JVD jvd = this.A03;
        C65G c65g = (C65G) AbstractC272018e.A05(101264);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (c65g.A01(fbUserSession, inboxAdsData)) {
            C2GO c2goA00 = C2GL.A00(c41681s6);
            c2goA00.A2P(AbstractC22352AkD.A0P());
            ihf = c2goA00;
        } else {
            IUA iua = new IUA();
            IHF ihf2 = new IHF(iua, c41681s6, 0, 0);
            ihf2.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            ihf2.A02 = bitSetA1D;
            ihf2.A01 = iua;
            ihf2.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            iua.A00 = fbUserSession;
            bitSetA1D.set(3);
            iua.A01 = inboxAdsData;
            bitSetA1D.set(2);
            iua.A04 = migColorScheme;
            bitSetA1D.set(1);
            iua.A05 = z;
            iua.A02 = c40985JaF;
            bitSetA1D.set(0);
            iua.A03 = jvd;
            ihf2.A0r(12.0f);
            ihf = ihf2;
        }
        ihf.A0Y(0.0f);
        c26uA01.A2O(ihf);
        if (TextUtils.isEmpty(inboxAdsData.A0G)) {
            ih7 = null;
        } else {
            IT7 it7 = new IT7();
            ih7 = new IH7(it7, c41681s6, 0, 0);
            ih7.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession"};
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
            ih7.A02 = bitSetA1D2;
            ih7.A01 = it7;
            ih7.A00 = c41681s6;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            it7.A00 = fbUserSession;
            bitSetA1D2.set(3);
            it7.A01 = inboxAdsData;
            bitSetA1D2.set(2);
            it7.A03 = migColorScheme;
            bitSetA1D2.set(1);
            ih7.A2A("inbox_ad_postclick_description");
            it7.A02 = c40985JaF;
            bitSetA1D2.set(0);
            ih7.A1k(c41681s6.A0G(IVG.class, "InboxAdsContentComponent", new Object[]{C65K.A0N}, -1823397085));
            ih7.A0O();
            ih7.A0r(12.0f);
            ih7.A0F();
        }
        c26uA01.A2O(ih7);
        InboxAdsMediaInfo inboxAdsMediaInfoA00 = AbstractC121995on.A00(inboxAdsData);
        int i = inboxAdsPostclickRenderState.A01;
        if (i == 1) {
            IS7 is7 = new IS7();
            IH2 ih22 = new IH2(is7, c41681s6, 0, 0);
            ih22.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession", "renderState"};
            BitSet bitSetA1D3 = AbstractC93734aB.A1D(5);
            ih22.A02 = bitSetA1D3;
            ih22.A01 = is7;
            ih22.A00 = c41681s6;
            bitSetA1D3.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            is7.A00 = fbUserSession;
            bitSetA1D3.set(3);
            is7.A01 = inboxAdsData;
            bitSetA1D3.set(2);
            is7.A05 = migColorScheme;
            bitSetA1D3.set(1);
            is7.A02 = c40985JaF;
            bitSetA1D3.set(0);
            is7.A04 = inboxAdsPostclickRenderState;
            bitSetA1D3.set(4);
            is7.A06 = z;
            is7.A03 = jvd;
            ih2 = ih22;
        } else if (i == 2) {
            IH4 ih4A05 = IVI.A05(c41681s6);
            IVI ivi = ih4A05.A01;
            ivi.A01 = inboxAdsMediaInfoA00;
            BitSet bitSet = ih4A05.A02;
            bitSet.set(2);
            ivi.A05 = migColorScheme;
            bitSet.set(1);
            ivi.A03 = c40985JaF;
            bitSet.set(0);
            ih4A05.A0O();
            IVI ivi2 = ih4A05.A01;
            ivi2.A06 = z;
            ivi2.A04 = jvd;
            ih2 = ih4A05;
        } else if (i != 3) {
            if (i != 4) {
                IH1 ih1A07 = C38696IVl.A07(c41681s6);
                C38696IVl c38696IVl = ih1A07.A01;
                c38696IVl.A01 = fbUserSession;
                BitSet bitSet2 = ih1A07.A02;
                bitSet2.set(2);
                c38696IVl.A02 = inboxAdsMediaInfoA00;
                bitSet2.set(3);
                c38696IVl.A07 = migColorScheme;
                bitSet2.set(1);
                c38696IVl.A04 = c40985JaF;
                bitSet2.set(0);
                c38696IVl.A06 = inboxAdsPostclickRenderState;
                bitSet2.set(4);
                ih1A07.A0O();
                C38696IVl c38696IVl2 = ih1A07.A01;
                c38696IVl2.A08 = z;
                c38696IVl2.A05 = jvd;
                ih2 = ih1A07;
            } else {
                C38661IUc c38661IUc = new C38661IUc();
                IH5 ih5 = new IH5(c38661IUc, c41681s6, 0, 0);
                ih5.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession", "renderState"};
                BitSet bitSetA1D4 = AbstractC93734aB.A1D(5);
                ih5.A02 = bitSetA1D4;
                ih5.A01 = c38661IUc;
                ih5.A00 = c41681s6;
                bitSetA1D4.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38661IUc.A00 = fbUserSession;
                bitSetA1D4.set(3);
                c38661IUc.A06 = migColorScheme;
                bitSetA1D4.set(1);
                c38661IUc.A01 = inboxAdsData;
                bitSetA1D4.set(2);
                c38661IUc.A03 = c40985JaF;
                bitSetA1D4.set(0);
                c38661IUc.A05 = inboxAdsPostclickRenderState;
                bitSetA1D4.set(4);
                ih5.A0O();
                C38661IUc c38661IUc2 = ih5.A01;
                c38661IUc2.A07 = z;
                c38661IUc2.A04 = jvd;
                ih2 = ih5;
            }
        } else if (inboxAdsPostclickRenderState.A07) {
            C2GO c2goA002 = C2GL.A00(c41681s6);
            c2goA002.A2P(AbstractC22352AkD.A0P());
            ih2 = c2goA002;
        } else {
            IH3 ih3A05 = IU9.A05(c41681s6);
            IU9 iu9 = ih3A05.A01;
            iu9.A01 = inboxAdsData;
            BitSet bitSet3 = ih3A05.A02;
            bitSet3.set(2);
            iu9.A00 = A07;
            bitSet3.set(3);
            iu9.A04 = migColorScheme;
            bitSet3.set(1);
            iu9.A02 = c40985JaF;
            bitSet3.set(0);
            iu9.A05 = z;
            iu9.A03 = jvd;
            ih2 = ih3A05;
        }
        ih2.A1k(c41681s6.A0G(IVG.class, "InboxAdsContentComponent", new Object[]{C65K.A0H}, -1823397085));
        c26uA01.A2O(ih2);
        AbstractC36436HSr.A1P(c26uA01, c41681s6, IVG.class, "InboxAdsContentComponent", new Object[]{C65K.A0P});
        AbstractC36436HSr.A1O(c26uA01, c41681s6, IVG.class, "InboxAdsContentComponent");
        c26uA01.A2U();
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A01, this.A00, this.A04, this.A03, Boolean.valueOf(this.A06)};
    }
}
