package com.facebook.messaging.threadlist.plugins.core.threadmetadata.seenheads;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2Ur;
import p000X.C61862rG;

/* loaded from: classes2.dex */
public final class SeenHeadsProviderImplementation {
    public final C0K4 A00;

    public SeenHeadsProviderImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = AnonymousClass016.A01(new C61862rG(16, context, fbUserSession));
    }

    public final C2Ur A00() {
        C2Ur c2Ur = (C2Ur) this.A00.getValue();
        if (c2Ur != null) {
            return c2Ur;
        }
        C24750yX.A0K(c2Ur, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>");
        throw C0RU.createAndThrow();
    }
}
