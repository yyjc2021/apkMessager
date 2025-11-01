package com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.secondarydataload;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.InterfaceC22003Ae0;

/* loaded from: classes5.dex */
public final class MessagingInThreadTranslationsToggleSecondaryDataLoad {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final C180548eO A02;
    public final InterfaceC22003Ae0 A03;
    public final Context A04;

    public MessagingInThreadTranslationsToggleSecondaryDataLoad(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0W(context, threadKey, c180548eO);
        this.A04 = context;
        this.A01 = threadKey;
        this.A02 = c180548eO;
        this.A00 = fbUserSession;
        this.A03 = new InterfaceC22003Ae0() { // from class: X.97N
            @Override // p000X.InterfaceC22003Ae0
            public void Cbf(C183648ka c183648ka) {
                C24750yX.A0G(c183648ka, 0);
                this.A00.A02.A01(C183648ka.class, c183648ka);
            }
        };
    }
}
