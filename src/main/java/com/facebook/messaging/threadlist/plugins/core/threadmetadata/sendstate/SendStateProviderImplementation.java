package com.facebook.messaging.threadlist.plugins.core.threadmetadata.sendstate;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2Ut;
import p000X.C61862rG;

/* loaded from: classes2.dex */
public final class SendStateProviderImplementation {
    public final C0K4 A00;

    public SendStateProviderImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = AnonymousClass016.A01(new C61862rG(17, context, fbUserSession));
    }

    public final C2Ut A00() {
        C2Ut c2Ut = (C2Ut) this.A00.getValue();
        if (c2Ut != null) {
            return c2Ut;
        }
        C24750yX.A0K(c2Ut, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>");
        throw C0RU.createAndThrow();
    }
}
