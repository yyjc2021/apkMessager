package com.facebook.messaging.communitymessaging.plugins.memberrequest.memberrequestlistitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.AbstractC22357AkI;
import p000X.C0X0;
import p000X.C22724AqU;
import p000X.C273418w;
import p000X.C28565Dct;

/* loaded from: classes6.dex */
public final class MemberRequestListItemImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public CommunityExtraData A06;
    public C28565Dct A07;
    public MigColorScheme A08;
    public ParcelableSecondaryData A09;

    public static final void A00(MemberRequestListItemImplementation memberRequestListItemImplementation, String str, String str2) {
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(memberRequestListItemImplementation.A03);
        CommunityExtraData communityExtraData = memberRequestListItemImplementation.A06;
        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(communityExtraData.A00), communityExtraData.A07, null, null, str, "member_requests", str2, "messenger", null, null));
    }
}
