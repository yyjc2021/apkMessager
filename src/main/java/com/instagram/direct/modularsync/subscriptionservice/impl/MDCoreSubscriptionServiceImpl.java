package com.instagram.direct.modularsync.subscriptionservice.impl;

import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22361AkM;
import p000X.AbstractC42681u7;
import p000X.C24750yX;
import p000X.C27077CoU;
import p000X.C27454CvN;
import p000X.C27545Cx7;
import p000X.C36563HYq;
import p000X.C4D0;
import p000X.OYv;
import p000X.QLO;
import p000X.U6v;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MDCoreSubscriptionServiceImpl {
    public MessengerMsysDbNetworkFetcher A00;
    public QLO A01;
    public U6v A02;
    public OYv A03;
    public C27545Cx7 A04;

    public MDCoreThreadMetadataSubscriptionImpl A00(C27454CvN c27454CvN, String str, String str2, C4D0 c4d0) {
        U6v u6v = this.A02;
        C24750yX.A0I("MDCoreSubscriptionServiceImpl", AbstractC10760Rg.A0a("Subscribed to thread metadata for folder ", str, '.'));
        OYv oYv = this.A03;
        QLO qlo = this.A01;
        C27545Cx7 c27545Cx7 = this.A04;
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = this.A00;
        C24750yX.A0G(oYv, 5);
        AbstractC22361AkM.A0z(6, qlo, c27545Cx7, messengerMsysDbNetworkFetcher);
        MDCoreThreadMetadataSubscriptionImpl mDCoreThreadMetadataSubscriptionImpl = new MDCoreThreadMetadataSubscriptionImpl();
        mDCoreThreadMetadataSubscriptionImpl.A08 = str;
        mDCoreThreadMetadataSubscriptionImpl.A09 = str2;
        mDCoreThreadMetadataSubscriptionImpl.A04 = oYv;
        mDCoreThreadMetadataSubscriptionImpl.A01 = qlo;
        mDCoreThreadMetadataSubscriptionImpl.A05 = c27545Cx7;
        mDCoreThreadMetadataSubscriptionImpl.A00 = messengerMsysDbNetworkFetcher;
        mDCoreThreadMetadataSubscriptionImpl.A02 = c27454CvN;
        mDCoreThreadMetadataSubscriptionImpl.A0A = c4d0;
        mDCoreThreadMetadataSubscriptionImpl.A03 = u6v;
        MDCoreLoadThreadFromNetworkUtil mDCoreLoadThreadFromNetworkUtil = new MDCoreLoadThreadFromNetworkUtil();
        mDCoreLoadThreadFromNetworkUtil.A00 = messengerMsysDbNetworkFetcher;
        mDCoreLoadThreadFromNetworkUtil.A01 = qlo;
        mDCoreLoadThreadFromNetworkUtil.A03 = c27545Cx7;
        mDCoreLoadThreadFromNetworkUtil.A02 = u6v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mDCoreThreadMetadataSubscriptionImpl.A06 = mDCoreLoadThreadFromNetworkUtil;
        C27077CoU c27077CoU = new C27077CoU(mDCoreThreadMetadataSubscriptionImpl);
        mDCoreThreadMetadataSubscriptionImpl.A07 = c27077CoU;
        c27545Cx7.A04.add(c27077CoU);
        mDCoreThreadMetadataSubscriptionImpl.A0B = AbstractC42681u7.A02(null, null, new C36563HYq(mDCoreThreadMetadataSubscriptionImpl, null, 30), c4d0, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mDCoreThreadMetadataSubscriptionImpl;
    }
}
