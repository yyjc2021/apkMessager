package com.facebook.messaging.translation.plugins.dataloader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC1926596o;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.C1280261g;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.InterfaceC22003Ae0;

/* loaded from: classes5.dex */
public final class MessengerTranslationToggleSecondaryToggleDataLoader {
    public final ThreadKey A00;
    public final C180548eO A01;
    public final InterfaceC22003Ae0 A02;
    public final Context A03;
    public final FbUserSession A04;

    public MessengerTranslationToggleSecondaryToggleDataLoader(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0J(1, context, threadKey, c180548eO, fbUserSession);
        this.A03 = context;
        this.A00 = threadKey;
        this.A01 = c180548eO;
        this.A04 = fbUserSession;
        this.A02 = new InterfaceC22003Ae0() { // from class: X.97M
            @Override // p000X.InterfaceC22003Ae0
            public void Cbf(C183648ka c183648ka) {
                C24750yX.A0G(c183648ka, 0);
                this.A00.A01.A01(C183648ka.class, c183648ka);
            }
        };
    }

    public static final AbstractC1926596o A00(MessengerTranslationToggleSecondaryToggleDataLoader messengerTranslationToggleSecondaryToggleDataLoader) {
        if (((C1280261g) AbstractC272018e.A05(68561)).A01()) {
            return (AbstractC1926596o) AbstractC29061Hl.A06(messengerTranslationToggleSecondaryToggleDataLoader.A04, 69324);
        }
        return null;
    }
}
