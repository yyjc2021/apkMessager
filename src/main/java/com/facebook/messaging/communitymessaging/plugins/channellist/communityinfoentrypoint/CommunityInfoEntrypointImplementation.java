package com.facebook.messaging.communitymessaging.plugins.channellist.communityinfoentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.AbstractC10740Re;
import p000X.AbstractC22354AkF;
import p000X.C18P;
import p000X.C273418w;
import p000X.C33901cz;

/* loaded from: classes7.dex */
public final class CommunityInfoEntrypointImplementation {
    public final Context A00;
    public final AbstractC10740Re A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final ParcelableSecondaryData A04;
    public final C33901cz A05;

    public CommunityInfoEntrypointImplementation(Context context, AbstractC10740Re abstractC10740Re, FbUserSession fbUserSession, ParcelableSecondaryData parcelableSecondaryData, C33901cz c33901cz) {
        C18P.A1J(context, c33901cz);
        this.A00 = context;
        this.A04 = parcelableSecondaryData;
        this.A05 = c33901cz;
        this.A01 = abstractC10740Re;
        this.A03 = AbstractC22354AkF.A0S();
        this.A02 = fbUserSession;
    }
}
