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

/* loaded from: classes8.dex */
public final class IXX extends AbstractC874845h {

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

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public IXX() {
        super("InboxAdsContentSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1823397085) {
            C4AQ c4aq = c89744Gn.A00.A01;
            Object obj2 = c89744Gn.A03[0];
            float f = ((C2KK) obj).A00;
            IXX ixx = (IXX) c4aq;
            boolean z = ixx.A06;
            JVD jvd = ixx.A03;
            if (f >= 100.0f && jvd != null) {
                AbstractC36438HSt.A1R(jvd, obj2, z ? 1 : 0);
                jvd.A00(obj2.toString());
                return null;
            }
        } else {
            if (i == -1351902487) {
                C4AQ c4aq2 = c89744Gn.A00.A01;
                ((IXX) c4aq2).A02.A03((C65K) c89744Gn.A03[0], 0);
                return null;
            }
            if (i == 466811311) {
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                c27632Cyy.A01.A0Z(view, accessibilityNodeInfoCompat);
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        IH3 ih3A05;
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
        MigColorScheme migColorScheme = this.A05;
        boolean z = this.A06;
        C40985JaF c40985JaF = this.A02;
        JVD jvd = this.A03;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        ISP isp = new ISP();
        IHE ihe = new IHE(isp, c44101wk, 0, 0);
        ihe.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        ihe.A02 = bitSetA1D;
        ihe.A01 = isp;
        ihe.A00 = c44101wk;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        isp.A00 = fbUserSession;
        bitSetA1D.set(3);
        isp.A01 = inboxAdsData;
        bitSetA1D.set(2);
        isp.A03 = migColorScheme;
        bitSetA1D.set(1);
        isp.A02 = c40985JaF;
        bitSetA1D.set(0);
        c51502PvA00.A04(ihe);
        c45131yYA0W.A00(c51502PvA00);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        IH8 ih8A05 = IVG.A05(c44101wk);
        IVG ivg = ih8A05.A01;
        ivg.A00 = fbUserSession;
        BitSet bitSet = ih8A05.A02;
        bitSet.set(3);
        ivg.A01 = inboxAdsData;
        bitSet.set(2);
        ivg.A04 = inboxAdsPostclickRenderState;
        bitSet.set(4);
        ivg.A06 = z;
        ivg.A02 = c40985JaF;
        bitSet.set(0);
        ivg.A03 = jvd;
        ivg.A05 = migColorScheme;
        bitSet.set(1);
        ih8A05.A2A("inbox_ad_postclick_content");
        ih8A05.A1a(AbstractC90174Ip.A0F(c44101wk, IXX.class, "InboxAdsContentSection", new Object[]{C65K.A0P}, -1351902487));
        ih8A05.A1h(AbstractC90174Ip.A0D(c44101wk, IXX.class, "InboxAdsContentSection", 466811311));
        c51502PvA002.A04(ih8A05);
        c45131yYA0W.A00(c51502PvA002);
        C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
        if (inboxAdsPostclickRenderState.A01 != 3) {
            ih3A05 = null;
        } else {
            ih3A05 = IU9.A05(c44101wk);
            IU9 iu9 = ih3A05.A01;
            iu9.A01 = inboxAdsData;
            BitSet bitSet2 = ih3A05.A02;
            bitSet2.set(2);
            C2SW c2sw = new C2SW();
            c2sw.A01 = 0;
            c2sw.A02 = Integer.MAX_VALUE;
            iu9.A00 = c2sw.ACS();
            bitSet2.set(3);
            iu9.A04 = migColorScheme;
            bitSet2.set(1);
            ih3A05.A1k(AbstractC90174Ip.A0F(c44101wk, IXX.class, "InboxAdsContentSection", new Object[]{C65K.A0H}, -1823397085));
            ih3A05.A01.A02 = c40985JaF;
            ih3A05.A02.set(0);
        }
        c51502PvA003.A04(ih3A05);
        c45131yYA0W.A00(c51502PvA003);
        C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
        ISZ isz = new ISZ();
        C38322IGx c38322IGx = new C38322IGx(isz, c44101wk, 0, 0);
        c38322IGx.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession", "renderState"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
        c38322IGx.A02 = bitSetA1D2;
        c38322IGx.A01 = isz;
        c38322IGx.A00 = c44101wk;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        isz.A00 = fbUserSession;
        bitSetA1D2.set(3);
        isz.A01 = inboxAdsData;
        bitSetA1D2.set(2);
        isz.A05 = migColorScheme;
        bitSetA1D2.set(1);
        isz.A04 = inboxAdsPostclickRenderState;
        bitSetA1D2.set(4);
        isz.A06 = z;
        isz.A02 = c40985JaF;
        bitSetA1D2.set(0);
        isz.A03 = jvd;
        AbstractC22353AkE.A1G(c38322IGx, migColorScheme);
        AbstractC36438HSt.A1O(c38322IGx);
        c38322IGx.A1h(AbstractC90174Ip.A0D(c44101wk, IXX.class, "InboxAdsContentSection", 466811311));
        c51502PvA004.A04(c38322IGx);
        c45131yYA0W.A00(c51502PvA004);
        return c45131yYA0W.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L66;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXX ixx = (IXX) abstractC874845h;
                C40985JaF c40985JaF = this.A02;
                C40985JaF c40985JaF2 = ixx.A02;
                if (c40985JaF == null) {
                    if (c40985JaF2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A05;
                MigColorScheme migColorScheme2 = ixx.A05;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                InboxAdsData inboxAdsData = this.A01;
                InboxAdsData inboxAdsData2 = ixx.A01;
                if (inboxAdsData != null) {
                    if (!inboxAdsData.equals(inboxAdsData2)) {
                        return false;
                    }
                } else if (inboxAdsData2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ixx.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
                InboxAdsPostclickRenderState inboxAdsPostclickRenderState2 = ixx.A04;
                if (inboxAdsPostclickRenderState != null) {
                    if (!inboxAdsPostclickRenderState.equals(inboxAdsPostclickRenderState2)) {
                        return false;
                    }
                } else if (inboxAdsPostclickRenderState2 != null) {
                    return false;
                }
                JVD jvd = this.A03;
                JVD jvd2 = ixx.A03;
                if (jvd != null) {
                    if (!jvd.equals(jvd2)) {
                        return false;
                    }
                } else if (jvd2 != null) {
                    return false;
                }
                if (this.A06 != ixx.A06) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
