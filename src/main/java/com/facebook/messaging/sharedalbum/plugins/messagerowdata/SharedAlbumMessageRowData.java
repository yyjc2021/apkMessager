package com.facebook.messaging.sharedalbum.plugins.messagerowdata;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import p000X.C181248fy;
import p000X.C181298g4;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class SharedAlbumMessageRowData {
    public final FbUserSession A00;
    public final Message A01;
    public final C181248fy A02;
    public final C181298g4 A03;

    public SharedAlbumMessageRowData(FbUserSession fbUserSession, Message message, C181248fy c181248fy, C181298g4 c181298g4) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(message, 2);
        C24750yX.A0G(c181248fy, 3);
        C24750yX.A0G(c181298g4, 4);
        this.A00 = fbUserSession;
        this.A01 = message;
        this.A02 = c181248fy;
        this.A03 = c181298g4;
    }
}
