package com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.secondarydata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC29061Hl;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93764aE;
import p000X.C180548eO;
import p000X.C22807As1;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C97T;

/* loaded from: classes5.dex */
public final class MMCTMComposerDefaultOptInSecondaryDataLoader {
    public C97T A00;
    public final Context A01;
    public final AbstractC90674Kz A02;
    public final C273418w A03;
    public final C22807As1 A04;
    public final C180548eO A05;

    public MMCTMComposerDefaultOptInSecondaryDataLoader(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C180548eO c180548eO) {
        AbstractC93764aE.A0k(1, context, c180548eO, abstractC90674Kz);
        C24750yX.A0G(threadKey, 5);
        this.A01 = context;
        this.A05 = c180548eO;
        this.A02 = abstractC90674Kz;
        this.A04 = new C22807As1(fbUserSession, this, threadKey);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82468);
    }
}
