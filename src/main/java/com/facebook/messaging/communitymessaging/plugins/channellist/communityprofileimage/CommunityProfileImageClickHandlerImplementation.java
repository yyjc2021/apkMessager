package com.facebook.messaging.communitymessaging.plugins.channellist.communityprofileimage;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.AbstractC22354AkF;
import p000X.AbstractC29061Hl;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class CommunityProfileImageClickHandlerImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC875145m A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final ParcelableSecondaryData A07;

    public CommunityProfileImageClickHandlerImplementation(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData) {
        C18Q.A0W(context, parcelableSecondaryData, interfaceC875145m);
        C24750yX.A0G(fbUserSession, 5);
        this.A00 = context;
        this.A07 = parcelableSecondaryData;
        this.A02 = interfaceC875145m;
        this.A06 = threadKey;
        this.A01 = fbUserSession;
        this.A05 = C273318u.A00(477);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 67855);
        this.A03 = AbstractC22354AkF.A0S();
    }
}
