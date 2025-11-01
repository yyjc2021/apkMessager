package com.facebook.messaging.notify.plugins.mute.threadmetadataprovider;

import android.content.Context;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C52472Um;

/* loaded from: classes2.dex */
public final class MuteThreadMetadataProviderImplementation {
    public final C273418w A00;
    public final Context A01;

    public MuteThreadMetadataProviderImplementation(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A00 = C273318u.A01(context, 67052);
    }

    public final C52472Um A00() {
        C52472Um c52472Um = (C52472Um) this.A00.A00.get();
        if (c52472Um != null) {
            return c52472Um;
        }
        C24750yX.A0K(c52472Um, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>");
        throw C0RU.createAndThrow();
    }
}
