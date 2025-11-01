package com.facebook.messaging.threadlist.plugins.core.threadmetadata.timestamp;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2Uw;
import p000X.C61922rM;
import p000X.EnumC35341fo;

/* loaded from: classes2.dex */
public final class TimestampImplementation {
    public final C0K4 A00;

    public TimestampImplementation(Context context, FbUserSession fbUserSession, EnumC35341fo enumC35341fo) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(enumC35341fo, 3);
        this.A00 = AnonymousClass016.A01(new C61922rM(2, context, fbUserSession, enumC35341fo));
    }

    public final C2Uw A00() {
        C2Uw c2Uw = (C2Uw) this.A00.getValue();
        if (c2Uw != null) {
            return c2Uw;
        }
        C24750yX.A0K(c2Uw, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>");
        throw C0RU.createAndThrow();
    }
}
