package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.mediaviewer.InboxAdsMediaViewerGalleryFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class J7Z {
    public C0M4 A00;
    public C0M4 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public InterfaceC12750aj A05;

    /* JADX WARN: Code restructure failed: missing block: B:79:0x00e1, code lost:
    
        if (p000X.C65G.A00(r26) != false) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(C0X0 c0x0, FbUserSession fbUserSession, InboxAdsData inboxAdsData, C65D c65d, C65K c65k, C41570Jjm c41570Jjm, int i) {
        C24750yX.A0H(fbUserSession, 0, inboxAdsData);
        C24750yX.A0G(c65k, 5);
        if (c41570Jjm != null) {
            ImmutableList immutableListA07 = inboxAdsData.A07();
            InboxAdsMediaInfo inboxAdsMediaInfo = (InboxAdsMediaInfo) AbstractC93744aC.A0g(immutableListA07, i);
            C24750yX.A0G(inboxAdsMediaInfo, 0);
            ImmutableList immutableListA01 = inboxAdsMediaInfo.A01();
            if ((!immutableListA01.contains(EnumC121795oN.A06) && !immutableListA01.contains(EnumC121795oN.A03)) || ((c65k != C65K.A0H && c65k != C65K.A02) || c65d != C65D.A02)) {
                C273418w.A0G(this.A03);
                if (c65d == C65D.A02) {
                    if (c65k == C65K.A0H) {
                    }
                }
            }
            C36831iR c36831iR = (C36831iR) C273418w.A0D(this.A04);
            String str = inboxAdsData.A0F;
            C24750yX.A0C(str);
            int i2 = ((InboxAdsMediaInfo) immutableListA07.get(i)).A01;
            C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00(c36831iR), C18M.A00(1407));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("client_token", str);
                c62112rgA0A.A69("ad_position", Integer.valueOf(i2));
                c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
                c62112rgA0A.A7f("tap_context", c65d.toString());
                c62112rgA0A.A7f(AbstractC93724aA.A00(50), c65k.toString());
                c62112rgA0A.Beo();
            }
            J6C j6c = c41570Jjm.A00;
            C0X0 c0x02 = j6c.A01;
            if (c0x02 != null && c0x02.A0a("InboxAdsMediaViewerGalleryFragment") == null && C0A8.A01(j6c.A01)) {
                CallerContext callerContext = InboxAdsMediaViewerGalleryFragment.A06;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("inbox_ads_mediainfo_start_index", i);
                bundleA0G.putParcelable("inbox_ads_data", inboxAdsData);
                InboxAdsMediaViewerGalleryFragment inboxAdsMediaViewerGalleryFragment = new InboxAdsMediaViewerGalleryFragment();
                inboxAdsMediaViewerGalleryFragment.setArguments(bundleA0G);
                inboxAdsMediaViewerGalleryFragment.A0x(j6c.A01, "InboxAdsMediaViewerGalleryFragment");
            }
            return false;
        }
        switch (c65k.ordinal()) {
            case 0:
            case 3:
            case 9:
            case 10:
            case 11:
            case 12:
            case 21:
                ImmutableList immutableListA072 = inboxAdsData.A07();
                if (((InboxAdsMediaInfo) immutableListA072.get(i)).A04 != null) {
                    ((C36831iR) C273418w.A0D(this.A04)).A03(fbUserSession, inboxAdsData, c65d, c65k.toString(), i);
                    InboxAdsMediaInfo inboxAdsMediaInfoA00 = AbstractC121995on.A00(inboxAdsData);
                    C24750yX.A0C(inboxAdsMediaInfoA00);
                    if (!C65H.A00(inboxAdsMediaInfoA00)) {
                        C51S c51s = (C51S) this.A01.get();
                        String str2 = inboxAdsData.A06().A17;
                        C24750yX.A0C(str2);
                        ThreadKey threadKeyA02 = c51s.A02(Long.parseLong(str2));
                        AdCallToAction adCallToAction = ((InboxAdsMediaInfo) immutableListA072.get(i)).A04;
                        C24750yX.A0K(adCallToAction, "null cannot be cast to non-null type com.facebook.messaging.business.common.calltoaction.model.CallToAction");
                        GJL gjl = new GJL();
                        gjl.A01 = c0x0;
                        gjl.A06 = threadKeyA02;
                        gjl.A03 = EnumC32459FLb.A0F;
                        ((C34411GQb) this.A05.get()).A03(fbUserSession, new CallToActionContextParams(gjl), adCallToAction);
                        return true;
                    }
                    C65K c65k2 = C65K.A0U;
                    C41895JrG c41895JrG = (C41895JrG) this.A00.get();
                    String str3 = inboxAdsData.A0E;
                    String str4 = inboxAdsData.A06().A17;
                    if (c65k != c65k2) {
                        Boolean bool = inboxAdsData.A0D;
                        C24750yX.A0C(bool);
                        c41895JrG.A04(fbUserSession, str3, str4, inboxAdsData.A0F, i, bool.booleanValue(), true);
                        return true;
                    }
                    ((C32898FeI) c41895JrG.A01.get()).A00(fbUserSession, str3, str4, null, inboxAdsData.A0F, i, true);
                    C1289265n c1289265n = (C1289265n) c41895JrG.A03.get();
                    ThreadKey threadKeyA01 = C41895JrG.A01(c41895JrG, str4);
                    C24750yX.A0G(threadKeyA01, 1);
                    Intent intentA00 = C1289265n.A00(threadKeyA01, null, null, null, c1289265n, "inbox_ctm_ads_cta_bypass_landing_page", false);
                    intentA00.putExtra(AbstractC76793hO.A00(164), true);
                    intentA00.putExtra(AbstractC76793hO.A00(92), true);
                    AbstractC93754aD.A0c(c1289265n.A01).A0B(c1289265n.A00, intentA00);
                    return true;
                }
                break;
        }
        C36831iR c36831iR2 = (C36831iR) C273418w.A0D(this.A04);
        String str5 = inboxAdsData.A0F;
        C24750yX.A0C(str5);
        C36831iR.A02(c36831iR2, c65d, str5, c65k.toString(), ((InboxAdsMediaInfo) inboxAdsData.A07().get(i)).A01);
        return false;
    }
}
