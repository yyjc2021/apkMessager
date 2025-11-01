package com.facebook.messaging.reactions.plugins.reactions.messagenux.dataload;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AnonymousClass971;
import p000X.C180548eO;
import p000X.C18P;
import p000X.C1C7;
import p000X.InterfaceC22346Ak7;

/* loaded from: classes5.dex */
public final class MessageNuxDataLoad {
    public final AnonymousClass971 A00;
    public final InterfaceC22346Ak7 A01;

    public MessageNuxDataLoad(FbUserSession fbUserSession, C180548eO c180548eO) {
        C18P.A1I(fbUserSession, c180548eO);
        this.A01 = (InterfaceC22346Ak7) C1C7.A05(fbUserSession, 66588);
        this.A00 = new AnonymousClass971(c180548eO);
    }
}
