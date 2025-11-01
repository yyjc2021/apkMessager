package com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.secondarydataloadinterface;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC90674Kz;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C97E;

/* loaded from: classes5.dex */
public final class UnhiddenMessagesSecondaryDataLoad {
    public final AbstractC90674Kz A00;
    public final C180548eO A01;
    public final C97E A02;
    public final Context A03;
    public final FbUserSession A04;

    public UnhiddenMessagesSecondaryDataLoad(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C180548eO c180548eO) {
        C18Q.A0J(1, fbUserSession, context, c180548eO, abstractC90674Kz);
        this.A04 = fbUserSession;
        this.A03 = context;
        this.A01 = c180548eO;
        this.A00 = abstractC90674Kz;
        this.A02 = new C97E(this);
    }
}
