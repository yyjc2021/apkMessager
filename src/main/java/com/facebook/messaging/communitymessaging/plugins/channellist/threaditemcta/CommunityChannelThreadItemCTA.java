package com.facebook.messaging.communitymessaging.plugins.channellist.threaditemcta;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22362AkN;
import p000X.C0X0;
import p000X.C18O;
import p000X.C22724AqU;
import p000X.C273418w;
import p000X.C29B;
import p000X.GCU;
import p000X.InterfaceC88804Cb;

/* loaded from: classes6.dex */
public final class CommunityChannelThreadItemCTA {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public GCU A06;
    public InterfaceC88804Cb A07;
    public C29B A08;

    public static final void A00(CommunityChannelThreadItemCTA communityChannelThreadItemCTA, String str, String str2, String str3, long j) {
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(communityChannelThreadItemCTA.A05);
        ThreadSummary threadSummary = communityChannelThreadItemCTA.A08.A01;
        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), String.valueOf(j), C18O.A0g(threadSummary.A0i), null, str, str2, str3, "channel_list", null, null));
    }
}
