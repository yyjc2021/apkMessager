package com.facebook.zero.messenger.plugins.messenger.threadviewprefsdata;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165637oT;
import p000X.AbstractC93754aD;
import p000X.C180548eO;
import p000X.C18N;
import p000X.C18P;
import p000X.C273418w;
import p000X.C4GU;
import p000X.DUF;

/* loaded from: classes5.dex */
public final class ThreadViewPrefsData {
    public final C273418w A00;
    public final C4GU A01;
    public final FbUserSession A02;
    public final C180548eO A03;

    public ThreadViewPrefsData(FbUserSession fbUserSession, C180548eO c180548eO) {
        C18P.A1I(fbUserSession, c180548eO);
        this.A02 = fbUserSession;
        this.A01 = new DUF(this, 8);
        this.A00 = C18N.A0L();
        this.A03 = c180548eO;
    }

    public static final void A00(ThreadViewPrefsData threadViewPrefsData) {
        threadViewPrefsData.A03.A03(AbstractC93754aD.A0q(C273418w.A0B(threadViewPrefsData.A00), AbstractC165637oT.A0h()), "zero_upgrade_message_id");
    }
}
