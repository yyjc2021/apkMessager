package com.facebook.messaging.communitymessaging.plugins.ccdeprecation.threadbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.Future;
import p000X.AbstractC165637oT;
import p000X.AbstractC90674Kz;
import p000X.C24750yX;
import p000X.C27112Cp3;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EnumC28021Bz;

/* loaded from: classes9.dex */
public final class MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl {
    public Future A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final AbstractC90674Kz A06;
    public final ThreadKey A07;

    public MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey) {
        AbstractC165637oT.A11(1, context, fbUserSession, abstractC90674Kz);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A07 = threadKey;
        this.A06 = abstractC90674Kz;
        this.A04 = C273518x.A00(82551);
        this.A05 = C273518x.A00(69486);
        this.A03 = C273318u.A00(69485);
    }

    public static final boolean A00(MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl) {
        AbstractC90674Kz abstractC90674Kz = messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A06;
        C24750yX.A0G(abstractC90674Kz, 1);
        C27112Cp3 c27112Cp3 = (C27112Cp3) abstractC90674Kz.A00(83161);
        return (C24750yX.areEqual(c27112Cp3.A00, messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A07) ? c27112Cp3.A01 : null) == EnumC28021Bz.A0c;
    }
}
