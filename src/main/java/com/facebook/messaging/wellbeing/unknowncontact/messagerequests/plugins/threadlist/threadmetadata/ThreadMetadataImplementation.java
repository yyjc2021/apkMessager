package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.threadmetadata;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C24750yX;
import p000X.C61812rB;

/* loaded from: classes2.dex */
public final class ThreadMetadataImplementation {
    public final FbUserSession A00;
    public final C0K4 A01;

    public ThreadMetadataImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AnonymousClass016.A01(new C61812rB(this, 45));
    }
}
