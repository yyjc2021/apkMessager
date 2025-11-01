package com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.dataload;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC90674Kz;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C97H;

/* loaded from: classes5.dex */
public final class UnhiddenMessagesItemSecondaryDataLoad {
    public final AbstractC90674Kz A00;
    public final C180548eO A01;
    public final C97H A02;
    public final Context A03;
    public final FbUserSession A04;

    public UnhiddenMessagesItemSecondaryDataLoad(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C180548eO c180548eO) {
        C18Q.A0J(1, fbUserSession, context, c180548eO, abstractC90674Kz);
        this.A04 = fbUserSession;
        this.A03 = context;
        this.A01 = c180548eO;
        this.A00 = abstractC90674Kz;
        this.A02 = new C97H(this);
    }
}
