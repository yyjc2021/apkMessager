package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsQuickReply;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ISZ extends AbstractC63432tz {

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

    public ISZ() {
        super("AdsIceBreakerComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1823397085:
                C4AQ c4aq = c89744Gn.A00.A01;
                String str = (String) c89744Gn.A03[0];
                float f = ((C2KK) obj).A00;
                ISZ isz = (ISZ) c4aq;
                boolean z = isz.A06;
                JVD jvd = isz.A03;
                if (f >= 100.0f && jvd != null) {
                    if (!z) {
                        jvd.A00.A05.add(str);
                    }
                    jvd.A00(str);
                    return null;
                }
                return null;
            case -1683554065:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                Object[] objArr = c89744Gn.A03;
                InboxAdsQuickReply inboxAdsQuickReply = (InboxAdsQuickReply) objArr[0];
                int iA0N = AbstractC36437HSs.A0N(objArr, 1);
                C40985JaF c40985JaF = ((ISZ) c4aq2).A02;
                String str2 = inboxAdsQuickReply.A01;
                String strConcat = C65K.A0E.toString().concat(String.valueOf(iA0N));
                J6C j6c = c40985JaF.A02;
                C36831iR c36831iR = (C36831iR) j6c.A03.get();
                FbUserSession fbUserSession = c40985JaF.A00;
                c36831iR.A03(fbUserSession, j6c.A06, C65D.A02, strConcat, 0);
                C41895JrG c41895JrG = (C41895JrG) j6c.A02.get();
                InboxAdsData inboxAdsData = j6c.A06;
                String str3 = inboxAdsData.A0E;
                String str4 = inboxAdsData.A06().A17;
                ((C32898FeI) c41895JrG.A01.get()).A00(fbUserSession, str3, str4, str2, inboxAdsData.A0F, 0, true);
                ((C1289265n) c41895JrG.A03.get()).A06(C41895JrG.A01(c41895JrG, str4), "inbox_ctm_ads_cta_bypass_landing_page");
                JVC jvc = j6c.A07;
                if (jvc != null) {
                    jvc.A00();
                    return null;
                }
                return null;
            case -1351902487:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                String str5 = (String) c89744Gn.A03[0];
                C40985JaF c40985JaF2 = ((ISZ) c4aq3).A02;
                C65K c65k = C65K.A0U;
                if (str5 == c65k.toString()) {
                    c40985JaF2.A03(c65k, 0);
                    return null;
                }
                c40985JaF2.A04(str5);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C114035Wo c114035Wo;
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        MigColorScheme migColorScheme = this.A05;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A04;
        C40985JaF c40985JaF = this.A02;
        boolean z = this.A06;
        JVD jvd = this.A03;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2W();
        c2heA05.A2V();
        c2heA05.A2h(2132021221);
        String string = C65K.A0F.toString();
        c2heA05.A1k(c41681s6.A0G(ISZ.class, "AdsIceBreakerComponent", new Object[]{string}, -1823397085));
        AbstractC36438HSt.A1P(c41681s6, c2heA05, ISZ.class, string, "AdsIceBreakerComponent");
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c2heA05.A0P();
        c2heA05.A0y(25.0f);
        c2heA05.A0x(0.0f);
        c2heA05.A0Y(0.0f);
        c2heA05.A0Z(0.0f);
        C2H9 c2h9A2N = c2heA05.A2N();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        IT9 it9 = new IT9();
        IH6 ih6 = new IH6(it9, c41681s6, 0, 0);
        ih6.A03 = new String[]{"clickListener", "colorScheme", "data", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        ih6.A02 = bitSetA1D;
        ih6.A01 = it9;
        ih6.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        it9.A00 = fbUserSession;
        bitSetA1D.set(3);
        it9.A01 = inboxAdsData;
        bitSetA1D.set(2);
        it9.A04 = migColorScheme;
        bitSetA1D.set(1);
        it9.A05 = z;
        it9.A02 = c40985JaF;
        bitSetA1D.set(0);
        it9.A03 = jvd;
        AbstractC22353AkE.A1G(ih6, migColorScheme);
        ih6.A0Y(0.0f);
        ih6.A0Z(0.0f);
        c26uA01.A2O(ih6);
        c26uA01.A2P(c2h9A2N);
        ISU isu = new ISU();
        C38323IGy c38323IGy = new C38323IGy(isu, c41681s6, 0, 0);
        String[] strArr = {"clickListener", "colorScheme", "data", "fbUserSession"};
        c38323IGy.A03 = strArr;
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
        c38323IGy.A02 = bitSetA1D2;
        c38323IGy.A01 = isu;
        c38323IGy.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        isu.A00 = fbUserSession;
        bitSetA1D2.set(3);
        isu.A02 = c40985JaF;
        bitSetA1D2.set(0);
        isu.A04 = migColorScheme;
        bitSetA1D2.set(1);
        isu.A01 = inboxAdsData;
        bitSetA1D2.set(2);
        isu.A03 = jvd;
        isu.A05 = z;
        AbstractC88894Cm.A05(bitSetA1D2, strArr, 4);
        c38323IGy.A0D();
        c26uA01.A2P(c38323IGy.A01);
        ImmutableList immutableListA09 = inboxAdsData.A09();
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        for (int i = 0; i < immutableListA09.size(); i++) {
            InboxAdsQuickReply inboxAdsQuickReply = (InboxAdsQuickReply) immutableListA09.get(i);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            c2heA052.A2p(migColorScheme);
            c2heA052.A2c();
            c2heA052.A2U();
            c2heA052.A2R();
            c2heA052.A2q(inboxAdsQuickReply.A01);
            c2heA052.A2v(true);
            c2heA052.A0Y(1.0f);
            c2heA052.A0Z(1.0f);
            if (inboxAdsPostclickRenderState.A06) {
                c2heA052.A0G();
            } else {
                c2heA052.A2g(1);
                c2heA052.A0y(3.0f);
            }
            anonymousClass273A01.A2O(c2heA052);
            if (inboxAdsPostclickRenderState.A05) {
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                c24067BZoA05.A2L("");
                c24067BZoA05.A2P(2132021223);
                c24067BZoA05.A2R(migColorScheme);
                c24067BZoA05.A2M(true);
                c24067BZoA05.A1t(anonymousClass277, 10.0f);
                c24067BZoA05.A0w(7.0f);
                c114035Wo = c24067BZoA05;
            } else {
                C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
                c114035WoA06.A2Q(fbUserSession);
                c114035WoA06.A2L("");
                c114035WoA06.A2P(2132021223);
                c114035WoA06.A2R(migColorScheme);
                c114035WoA06.A2M(true);
                c114035WoA06.A1t(anonymousClass277, 10.0f);
                c114035Wo = c114035WoA06;
            }
            if (inboxAdsPostclickRenderState.A06) {
                c114035Wo.A0G();
            }
            c114035Wo.A1a(c41681s6.A0G(ISZ.class, "AdsIceBreakerComponent", AnonymousClass001.A1a(inboxAdsQuickReply, i), -1683554065));
            anonymousClass273A01.A2O(c114035Wo);
            anonymousClass273A01.A11(12.0f);
            anonymousClass273A01.A1t(anonymousClass277, 16.0f);
            anonymousClass273A01.A0L();
            String strConcat = C65K.A0E.toString().concat(String.valueOf(i));
            anonymousClass273A01.A1k(c41681s6.A0G(ISZ.class, "AdsIceBreakerComponent", new Object[]{strConcat}, -1823397085));
            AbstractC36436HSr.A1P(anonymousClass273A01, c41681s6, ISZ.class, "AdsIceBreakerComponent", new Object[]{strConcat});
            AbstractC165607oQ.A1K(c26uA012, anonymousClass273A01);
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A15(migColorScheme.Aw9());
            anonymousClass273A012.A0a(0.5f);
            anonymousClass273A012.A1s(anonymousClass277, 16.0f);
            anonymousClass273A012.A0M();
            AbstractC165607oQ.A1K(c26uA012, anonymousClass273A012);
        }
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        C2HE c2heA053 = C2H9.A05(c41681s6, 0);
        c2heA053.A2v(false);
        c2heA053.A2p(migColorScheme);
        c2heA053.A2c();
        c2heA053.A2U();
        c2heA053.A2g(1);
        c2heA053.A2h(2132021224);
        c2heA053.A0Y(1.0f);
        c2heA053.A0Z(1.0f);
        anonymousClass273A013.A2O(c2heA053);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(C01892.fb_ic_chevron_right_outline_24);
        c2ggA05.A2P(migColorScheme.AjU());
        c2ggA05.A1t(anonymousClass277, 3.0f);
        c2ggA05.A11(3.0f);
        c2ggA05.A0Y(0.0f);
        c2ggA05.A0Z(0.0f);
        anonymousClass273A013.A2O(c2ggA05);
        String string2 = C65K.A0U.toString();
        anonymousClass273A013.A1k(c41681s6.A0G(ISZ.class, "AdsIceBreakerComponent", new Object[]{string2}, -1823397085));
        AbstractC36436HSr.A1P(anonymousClass273A013, c41681s6, ISZ.class, "AdsIceBreakerComponent", new Object[]{string2});
        anonymousClass273A013.A1t(AnonymousClass277.ALL, 16.0f);
        anonymousClass273A013.A0Z(0.0f);
        c26uA012.A2O(anonymousClass273A013);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        c26uA01.A0Y(0.0f);
        c26uA01.A0Z(0.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A01, this.A00, this.A04, this.A03, Boolean.valueOf(this.A06)};
    }
}
