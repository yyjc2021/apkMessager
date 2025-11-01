package com.facebook.messaging.tray.plugins.processor.contacttypefilter;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class ContactTypeFilterProcessor {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public ContactTypeFilterProcessor(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = C273518x.A00(68262);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67406);
    }
}
