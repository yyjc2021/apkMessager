package com.facebook.messaging.communitymessaging.plugins.channellist.channelcreationprominentmenu;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.AbstractC22354AkF;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class ChannelCreationProminentMenuItemImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC875145m A02;
    public final C273418w A03;
    public final ParcelableSecondaryData A04;

    public ChannelCreationProminentMenuItemImplementation(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ParcelableSecondaryData parcelableSecondaryData) {
        C24750yX.A0G(interfaceC875145m, 2);
        this.A04 = parcelableSecondaryData;
        this.A02 = interfaceC875145m;
        this.A00 = context;
        this.A03 = AbstractC22354AkF.A0S();
        this.A01 = fbUserSession;
    }
}
